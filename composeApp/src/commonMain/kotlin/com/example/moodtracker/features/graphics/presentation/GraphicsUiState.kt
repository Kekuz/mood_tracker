package com.example.moodtracker.features.graphics.presentation

import com.example.moodtracker.features.graphics.domain.AverageEmotionForWeatherGraphicInfo
import com.example.moodtracker.features.graphics.domain.EmotionCountModel

data class GraphicsUiState(
    val visibleState: VisibleState = VisibleState.Loading,
    val averageMoodForWeather: Map<String, AverageEmotionForWeatherGraphicInfo> = mapOf(),
    val emotionsRatio: List<EmotionCountModel> = listOf(),
    val allEmotionsCount: Int = 0,
) {
    enum class VisibleState {
        Idle,
        Loading
    }
}
