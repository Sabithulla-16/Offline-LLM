package com.example.llama.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "settings")
data class SettingsEntity(
    @PrimaryKey val id: Int = 1,
    val contextSize: Int = 512,
    val temperature: Float = 0.7f,
    val threads: Int = 4,
    val darkMode: Boolean = true,
    val language: String = "English",
    val fontScale: Float = 1.0f,
    val maxTokens: Int = 512,
    val updatedAt: Long = System.currentTimeMillis(),
)
