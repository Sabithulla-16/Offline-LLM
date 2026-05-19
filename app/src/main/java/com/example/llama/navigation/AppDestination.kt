package com.example.llama.navigation

sealed class AppDestination(val route: String) {
    data object Splash : AppDestination("splash")
    data object Welcome : AppDestination("welcome")
    data object ModelSelection : AppDestination("model_selection")
    data object DownloadConfirm : AppDestination("download_confirm/{modelId}") {
        fun create(modelId: String) = "download_confirm/$modelId"
    }
    data object DownloadProgress : AppDestination("download_progress/{modelId}") {
        fun create(modelId: String) = "download_progress/$modelId"
    }
    data object ModelInstalled : AppDestination("model_installed/{modelId}") {
        fun create(modelId: String) = "model_installed/$modelId"
    }
    data object Initializing : AppDestination("initializing")
    data object Chat : AppDestination("chat")
    data object Conversations : AppDestination("conversations")
    data object Models : AppDestination("models")
    data object ChangeModel : AppDestination("change_model")
    data object Settings : AppDestination("settings")
    data object Storage : AppDestination("storage")
    data object About : AppDestination("about")
}
