package com.example.ai_integration

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ai_integration.data.api.RetrofitClient
import com.example.ai_integration.repository.AiRepository
import com.example.ai_integration.ui.AiSummaryScreen
import com.example.ai_integration.ui.AiViewModel
import com.example.ai_integration.ui.AiViewModelFactory
import com.example.ai_integration.ui.theme.AI_IntegrationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            // Create dependencies
            val api = RetrofitClient.api
            val repository = AiRepository(api)

            // Create ViewModel using Factory
            val viewModel: AiViewModel = viewModel(
                factory = AiViewModelFactory(repository)
            )

            // UI
            AiSummaryScreen(viewModel)
        }
    }
}

