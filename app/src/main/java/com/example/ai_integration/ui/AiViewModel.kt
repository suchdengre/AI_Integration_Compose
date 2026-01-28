package com.example.ai_integration.ui

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ai_integration.repository.AiRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AiViewModel (
    private val repository: AiRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow("")
    val uiState: StateFlow<String> = _uiState

    private val _loading = MutableStateFlow(false)
    val loading: StateFlow<Boolean> = _loading

    fun summarize(text: String) {
        if (_loading.value) return

        viewModelScope.launch {
            _loading.value = true
            _uiState.value = "Loading..."
            _uiState.value = repository.summarizeNote(text)
            _loading.value = false
        }
    }

}
