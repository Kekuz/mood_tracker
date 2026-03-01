package com.example.moodtracker.features.graphics.presentation

import com.example.moodtracker.features.graphics.domain.AverageEmotionForWeatherGraphicInfo

data class GraphicsUiState(
    val visibleState: VisibleState = VisibleState.Loading,
    val averageMoodForWeather: Map<String, AverageEmotionForWeatherGraphicInfo> = mapOf(),
){
    enum class VisibleState{
        Idle,
        Loading
    }
}
