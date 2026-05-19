package com.example.llama

import android.app.Application
import androidx.room.Room
import com.arm.aichat.AiChat
import com.example.llama.database.LlamaDatabase
import com.example.llama.llama.LlamaRuntimeManager
import com.example.llama.repository.ChatRepository
import com.example.llama.repository.ModelDownloadManager
import com.example.llama.repository.ModelRepository
import com.example.llama.repository.SettingsRepository
import com.example.llama.repository.WebSearchClient

class AiChatApp : Application() {
    lateinit var container: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
    }
}

class AppContainer(app: Application) {
    val appContext = app.applicationContext

    val database: LlamaDatabase = Room.databaseBuilder(
        appContext,
        LlamaDatabase::class.java,
        LlamaDatabase.DB_NAME,
    ).fallbackToDestructiveMigration(dropAllTables = true).build()

    private val dao = database.llamaDao()

    val chatRepository = ChatRepository(dao)
    val settingsRepository = SettingsRepository(dao)
    val modelRepository = ModelRepository(appContext, dao)
    val downloadManager = ModelDownloadManager(modelRepository)
    val webSearchClient = WebSearchClient(appContext)

    private val inferenceEngine = AiChat.getInferenceEngine(appContext)
    val runtimeManager = LlamaRuntimeManager(inferenceEngine)
}
