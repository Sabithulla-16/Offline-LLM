package com.example.llama.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "downloaded_models")
data class DownloadedModelEntity(
    @PrimaryKey val modelId: String,
    val displayName: String,
    val fileName: String,
    val downloadUrl: String,
    val sizeBytes: Long,
    val requiredRamGb: Int,
    val filePath: String,
    val downloadedBytes: Long,
    val isDownloaded: Boolean,
    val isActive: Boolean,
    val updatedAt: Long,
)
