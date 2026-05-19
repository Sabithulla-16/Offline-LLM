package com.example.llama.models

data class UiConversation(
    val id: String,
    val title: String,
    val updatedAt: Long,
)

data class UiMessage(
    val id: String,
    val role: String,
    val content: String,
    val webUsed: Boolean,
    val webSources: List<WebSource>,
    val createdAt: Long,
    val isStreaming: Boolean,
)

data class WebSource(
    val title: String,
    val url: String,
    val snippet: String,
)

data class StorageSummary(
    val modelBytes: Long,
    val conversationBytes: Long,
    val cacheBytes: Long,
)

data class InstalledModelInfo(
    val modelId: String,
    val displayName: String,
    val fileName: String,
    val filePath: String,
    val sizeBytes: Long,
    val requiredRamGb: Int,
    val downloadedBytes: Long,
    val isDownloaded: Boolean,
    val isActive: Boolean,
)
