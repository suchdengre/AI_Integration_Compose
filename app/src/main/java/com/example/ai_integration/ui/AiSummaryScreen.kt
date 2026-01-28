package com.example.ai_integration.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun AiSummaryScreen(viewModel: AiViewModel) {
    val result by viewModel.uiState.collectAsState()

    Column(modifier = Modifier.padding(16.dp)) {
        Button(onClick = {
            viewModel.summarize("This is a long note content...")
        }) {
            Text("Summarize")
        }

        Spacer(Modifier.height(12.dp))

        Text(text = result)
    }
}