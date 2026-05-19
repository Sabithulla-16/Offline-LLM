package com.example.llama.repository

import android.content.Context
import com.example.llama.database.DownloadedModelEntity
import com.example.llama.database.LlamaDao
import com.example.llama.models.InstalledModelInfo
import com.example.llama.models.ModelCatalog
import com.example.llama.models.ModelSpec
import com.example.llama.models.StorageSummary
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import java.io.File

class ModelRepository(
    private val context: Context,
    private val dao: LlamaDao,
) {
    val catalog: List<ModelSpec> = ModelCatalog.all

    val installedModels: Flow<List<InstalledModelInfo>> = dao.observeDownloadedModels().map { list ->
        list.map {
            InstalledModelInfo(
                modelId = it.modelId,
                displayName = it.displayName,
                fileName = it.fileName,
                filePath = it.filePath,
                sizeBytes = it.sizeBytes,
                requiredRamGb = it.requiredRamGb,
                downloadedBytes = it.downloadedBytes,
                isDownloaded = it.isDownloaded,
                isActive = it.isActive,
            )
        }
    }

    val activeModelId: Flow<String?> = installedModels.map { list ->
        list.firstOrNull { it.isActive && it.isDownloaded }?.modelId
    }

    suspend fun modelsDir(): File = withContext(Dispatchers.IO) {
        val base = context.getExternalFilesDir(null) ?: context.filesDir
        File(base, MODELS_DIR_NAME).apply {
            if (!exists()) {
                mkdirs()
            }
        }
    }

    suspend fun modelFile(spec: ModelSpec): File {
        return File(modelsDir(), spec.fileName)
    }

    suspend fun getDownloadedModel(modelId: String): InstalledModelInfo? {
        return dao.getDownloadedModel(modelId)?.toDomain()
    }

    suspend fun hasAnyDownloadedModel(): Boolean = withContext(Dispatchers.IO) {
        dao.getDownloadedModelsOnce().any { row ->
            row.isDownloaded && File(row.filePath).exists() && File(row.filePath).length() >= row.sizeBytes
        }
    }

    suspend fun upsertModelFromCatalog(spec: ModelSpec) {
        val file = modelFile(spec)
        val existing = dao.getDownloadedModel(spec.id)
        val downloadedBytes = if (file.exists()) file.length() else (existing?.downloadedBytes ?: 0L)
        val isDownloaded = downloadedBytes >= spec.sizeBytes
        dao.upsertDownloadedModel(
            DownloadedModelEntity(
                modelId = spec.id,
                displayName = spec.displayName,
                fileName = spec.fileName,
                downloadUrl = spec.downloadUrl,
                sizeBytes = spec.sizeBytes,
                requiredRamGb = spec.requiredRamGb,
                filePath = file.absolutePath,
                downloadedBytes = downloadedBytes,
                isDownloaded = isDownloaded,
                isActive = existing?.isActive == true && isDownloaded,
                updatedAt = System.currentTimeMillis(),
            )
        )
    }

    suspend fun markDownloaded(spec: ModelSpec, downloadedBytes: Long) {
        val file = modelFile(spec)
        dao.upsertDownloadedModel(
            DownloadedModelEntity(
                modelId = spec.id,
                displayName = spec.displayName,
                fileName = spec.fileName,
                downloadUrl = spec.downloadUrl,
                sizeBytes = spec.sizeBytes,
                requiredRamGb = spec.requiredRamGb,
                filePath = file.absolutePath,
                downloadedBytes = downloadedBytes,
                isDownloaded = downloadedBytes >= spec.sizeBytes && file.exists(),
                isActive = dao.getDownloadedModel(spec.id)?.isActive == true,
                updatedAt = System.currentTimeMillis(),
            )
        )
    }

    suspend fun markActiveModel(modelId: String) {
        dao.setActiveModel(modelId)
    }

    suspend fun deleteModel(modelId: String) = withContext(Dispatchers.IO) {
        val model = dao.getDownloadedModel(modelId) ?: return@withContext
        runCatching { File(model.filePath).delete() }
        dao.deleteDownloadedModel(modelId)
    }

    suspend fun storageSummary(dbFile: File): StorageSummary = withContext(Dispatchers.IO) {
        val modelsBytes = modelsDir().listFiles()?.sumOf { it.length() } ?: 0L
        val cacheBytes = context.cacheDir.walkBottomUp().filter { it.isFile }.sumOf { it.length() }
        val dbBytes = if (dbFile.exists()) dbFile.length() else 0L
        StorageSummary(
            modelBytes = modelsBytes,
            conversationBytes = dbBytes,
            cacheBytes = cacheBytes,
        )
    }

    suspend fun clearCache() = withContext(Dispatchers.IO) {
        context.cacheDir.deleteRecursively()
        context.cacheDir.mkdirs()
    }

    companion object {
        const val MODELS_DIR_NAME = "models"
    }
}

private fun DownloadedModelEntity.toDomain() = InstalledModelInfo(
    modelId = modelId,
    displayName = displayName,
    fileName = fileName,
    filePath = filePath,
    sizeBytes = sizeBytes,
    requiredRamGb = requiredRamGb,
    downloadedBytes = downloadedBytes,
    isDownloaded = isDownloaded,
    isActive = isActive,
)
