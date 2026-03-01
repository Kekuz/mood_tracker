package com.example.moodtracker.features.graphics.presentation

data class GraphicsUiState(
    val visibleState: VisibleState = VisibleState.Loading
){
    enum class VisibleState{
        Idle,
        Loading
    }
}