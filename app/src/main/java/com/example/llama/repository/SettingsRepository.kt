package com.example.llama.repository

import com.example.llama.database.LlamaDao
import com.example.llama.database.SettingsEntity
import com.example.llama.settings.AppDefaults
import com.example.llama.settings.AppSettings
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

class SettingsRepository(
    private val dao: LlamaDao,
) {
    val settings: Flow<AppSettings> = dao.observeSettings().map { entity ->
        entity?.toDomain() ?: AppDefaults.settings
    }

    suspend fun ensureDefaults() {
        if (dao.observeSettings().first() == null) {
            dao.upsertSettings(SettingsEntity())
        }
    }

    suspend fun saveSettings(settings: AppSettings) {
        dao.upsertSettings(settings.toEntity())
    }

    suspend fun updateSettings(update: (AppSettings) -> AppSettings) {
        val next = update(settings.first())
        dao.upsertSettings(next.toEntity())
    }

    private fun SettingsEntity.toDomain() = AppSettings(
        contextSize = contextSize,
        temperature = temperature,
        threads = threads,
        darkMode = darkMode,
        language = language,
        fontScale = fontScale,
        maxTokens = maxTokens,
    )

    private fun AppSettings.toEntity() = SettingsEntity(
        id = 1,
        contextSize = contextSize,
        temperature = temperature,
        threads = threads,
        darkMode = darkMode,
        language = language,
        fontScale = fontScale,
        maxTokens = maxTokens,
        updatedAt = System.currentTimeMillis(),
    )
}
