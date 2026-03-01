package com.example.moodtracker.features.graphics.presentation

import com.example.moodtracker.features.graphics.domain.EmotionWithWeatherIconModel

data class GraphicsUiState(
    val visibleState: VisibleState = VisibleState.Loading,
    val averageMoodForWeather: Map<String, EmotionWithWeatherIconModel> = mapOf(),
){
    enum class VisibleState{
        Idle,
        Loading
    }
}