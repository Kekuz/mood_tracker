package com.example.moodtracker.features.graphics.domain

import kotlinx.coroutines.flow.Flow
import kotlinx.datetime.LocalDate

interface GraphicsRepository {
    fun getEmotionForWeatherMapFlow():  Flow<Map<String, AverageEmotionForWeatherGraphicInfo>>
    fun emotionRatio(): Flow<List<EmotionCountModel>>
    fun getLineChartDayPointList(dateFrom: LocalDate): Flow<List<LineChartDayPoint>>
}
