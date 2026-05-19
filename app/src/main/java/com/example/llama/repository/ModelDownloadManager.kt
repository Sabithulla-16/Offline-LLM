package com.example.llama.repository

import com.example.llama.models.DownloadSnapshot
import com.example.llama.models.DownloadStatus
import com.example.llama.models.ModelSpec
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.Call
import java.io.FileOutputStream
import java.io.IOException
import java.util.concurrent.ConcurrentHashMap

class ModelDownloadManager(
    private val modelRepository: ModelRepository,
    private val client: OkHttpClient = OkHttpClient.Builder().build(),
) {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private val jobs = ConcurrentHashMap<String, kotlinx.coroutines.Job>()
    private val activeCalls = ConcurrentHashMap<String, Call>()
    private val pauseRequests = ConcurrentHashMap<String, Boolean>()

    private val _snapshots = MutableStateFlow<Map<String, DownloadSnapshot>>(emptyMap())
    val snapshots: StateFlow<Map<String, DownloadSnapshot>> = _snapshots.asStateFlow()

    fun startOrResume(spec: ModelSpec) {
        if (jobs[spec.id]?.isActive == true) return
        pauseRequests.remove(spec.id)

        updateSnapshot(
            DownloadSnapshot(
                modelId = spec.id,
                status = DownloadStatus.QUEUED,
                downloadedBytes = snapshots.value[spec.id]?.downloadedBytes ?: 0L,
                totalBytes = spec.sizeBytes,
                speedBytesPerSec = 0L,
            )
        )

        jobs[spec.id] = scope.launch {
            val modelFile = modelRepository.modelFile(spec)
            val localSize = if (modelFile.exists()) modelFile.length() else 0L
            updateSnapshot(
                DownloadSnapshot(
                    modelId = spec.id,
                    status = DownloadStatus.DOWNLOADING,
                    downloadedBytes = localSize,
                    totalBytes = spec.sizeBytes,
                    speedBytesPerSec = 0L,
                )
            )

            val requestBuilder = Request.Builder().url(spec.downloadUrl)
            if (localSize > 0L) {
                requestBuilder.addHeader("Range", "bytes=$localSize-")
            }

            val request = requestBuilder.build()
            var lastTick = System.currentTimeMillis()
            var lastBytes = localSize

            try {
                val call = client.newCall(request)
                activeCalls[spec.id] = call
                call.execute().use { response ->
                    if (!response.isSuccessful) {
                        throw IOException("Download failed: HTTP ${response.code}")
                    }

                    val contentLength = response.body?.contentLength() ?: -1L
                    val append = localSize > 0L && response.code == 206
                    val initialBytes = if (append) localSize else 0L
                    if (!append && modelFile.exists()) {
                        modelFile.delete()
                    }
                    if (!modelFile.exists()) {
                        modelFile.parentFile?.mkdirs()
                        modelFile.createNewFile()
                    }

                    val totalBytes = if (contentLength > 0L) contentLength + initialBytes else spec.sizeBytes

                    response.body?.byteStream()?.use { input ->
                        FileOutputStream(modelFile, append).use { output ->
                            val buffer = ByteArray(DEFAULT_BUFFER_SIZE)
                            var writtenBytes = initialBytes
                            while (true) {
                                val read = input.read(buffer)
                                if (read == -1) break
                                output.write(buffer, 0, read)
                                writtenBytes += read

                                val now = System.currentTimeMillis()
                                if (now - lastTick >= 250L) {
                                    val speed = ((writtenBytes - lastBytes) * 1000L) / (now - lastTick).coerceAtLeast(1L)
                                    lastTick = now
                                    lastBytes = writtenBytes
                                    updateSnapshot(
                                        DownloadSnapshot(
                                            modelId = spec.id,
                                            status = DownloadStatus.DOWNLOADING,
                                            downloadedBytes = writtenBytes,
                                            totalBytes = totalBytes,
                                            speedBytesPerSec = speed.coerceAtLeast(0L),
                                        )
                                    )
                                }
                            }

                            modelRepository.markDownloaded(spec, writtenBytes)
                            updateSnapshot(
                                DownloadSnapshot(
                                    modelId = spec.id,
                                    status = DownloadStatus.COMPLETED,
                                    downloadedBytes = writtenBytes,
                                    totalBytes = totalBytes,
                                    speedBytesPerSec = 0L,
                                )
                            )
                        }
                    } ?: throw IOException("Missing response body")
                }
            } catch (cancel: CancellationException) {
                val latest = snapshots.value[spec.id]
                if (latest != null) {
                    updateSnapshot(latest.copy(status = DownloadStatus.PAUSED, speedBytesPerSec = 0L))
                }
                throw cancel
            } catch (e: IOException) {
                val paused = pauseRequests[spec.id] == true
                if (paused || (e.message?.contains("Canceled", ignoreCase = true) == true)) {
                    val latest = snapshots.value[spec.id]
                    if (latest != null) {
                        updateSnapshot(latest.copy(status = DownloadStatus.PAUSED, speedBytesPerSec = 0L))
                    }
                } else {
                    updateSnapshot(
                        DownloadSnapshot(
                            modelId = spec.id,
                            status = DownloadStatus.FAILED,
                            downloadedBytes = modelFile.takeIf { it.exists() }?.length() ?: 0L,
                            totalBytes = spec.sizeBytes,
                            speedBytesPerSec = 0L,
                            error = e.message ?: "Download failed",
                        )
                    )
                }
            } catch (e: Exception) {
                updateSnapshot(
                    DownloadSnapshot(
                        modelId = spec.id,
                        status = DownloadStatus.FAILED,
                        downloadedBytes = modelFile.takeIf { it.exists() }?.length() ?: 0L,
                        totalBytes = spec.sizeBytes,
                        speedBytesPerSec = 0L,
                        error = e.message ?: "Download failed",
                    )
                )
            } finally {
                activeCalls.remove(spec.id)
                pauseRequests.remove(spec.id)
                jobs.remove(spec.id)
            }
        }
    }

    fun pause(modelId: String) {
        pauseRequests[modelId] = true
        activeCalls[modelId]?.cancel()
        jobs[modelId]?.cancel()
        jobs.remove(modelId)
        val latest = snapshots.value[modelId]
        if (latest != null && (latest.status == DownloadStatus.DOWNLOADING || latest.status == DownloadStatus.QUEUED)) {
            updateSnapshot(latest.copy(status = DownloadStatus.PAUSED, speedBytesPerSec = 0L))
        }
        val spec = modelRepository.catalog.firstOrNull { it.id == modelId } ?: return
        scope.launch {
            val file = modelRepository.modelFile(spec)
            val downloadedBytes = if (file.exists()) file.length() else 0L
            modelRepository.markDownloaded(spec, downloadedBytes)
        }
    }

    private fun updateSnapshot(snapshot: DownloadSnapshot) {
        _snapshots.value = _snapshots.value.toMutableMap().apply {
            put(snapshot.modelId, snapshot)
        }
    }
}
