package com.example.moodtracker.features.graphics.domain

import kotlinx.coroutines.flow.Flow

interface GraphicsRepository {
    fun getEmotionForWeatherMapFlow():  Flow<Map<String, AverageEmotionForWeatherGraphicInfo>>
    fun emotionRatio(): Flow<List<EmotionCountModel>>
}
