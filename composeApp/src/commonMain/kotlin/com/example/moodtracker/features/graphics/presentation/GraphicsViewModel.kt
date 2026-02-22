package com.example.moodtracker.features.graphics.presentation

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class GraphicsViewModel : ViewModel() {
    private val _uiState: MutableStateFlow<GraphicsUiState> = MutableStateFlow(GraphicsUiState())
    val uiState = _uiState.asStateFlow()
}
