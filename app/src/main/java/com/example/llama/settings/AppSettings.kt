package com.example.llama.settings

data class AppSettings(
    val contextSize: Int = 512,
    val temperature: Float = 0.7f,
    val threads: Int = 4,
    val darkMode: Boolean = true,
    val language: String = "English",
    val fontScale: Float = 1.0f,
    val maxTokens: Int = 512,
)

object AppDefaults {
    val settings = AppSettings()
}
