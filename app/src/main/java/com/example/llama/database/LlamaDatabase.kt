package com.example.llama.database

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [
        ConversationEntity::class,
        MessageEntity::class,
        SettingsEntity::class,
        DownloadedModelEntity::class,
    ],
    version = 3,
    exportSchema = true,
)
abstract class LlamaDatabase : RoomDatabase() {
    abstract fun llamaDao(): LlamaDao

    companion object {
        const val DB_NAME = "llama_ai.db"
    }
}
