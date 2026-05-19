package com.example.llama

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.getValue
import androidx.compose.runtime.collectAsState
import androidx.lifecycle.ViewModelProvider
import com.example.llama.ui.LlamaApp
import com.example.llama.ui.LlamaViewModel
import com.example.llama.ui.theme.LlamaTheme

class MainActivity : ComponentActivity() {
    private lateinit var viewModel: LlamaViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val container = (application as AiChatApp).container
        viewModel = ViewModelProvider(this, LlamaViewModel.Factory(container))[LlamaViewModel::class.java]

        setContent {
            val settings by viewModel.settings.collectAsState()
            LlamaTheme(darkMode = settings.darkMode) {
                LlamaApp(viewModel = viewModel)
            }
        }
    }

    override fun onStop() {
        super.onStop()
        viewModel.pauseActiveDownloads()
    }
}
