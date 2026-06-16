package com.example.moodtracker.features.main.domain.emotion

import com.example.moodtracker.features.graphics.domain.EmotionCountModel
import com.example.moodtracker.features.graphics.domain.EmotionWithWeatherModel
import com.example.moodtracker.features.graphics.domain.LineChartDayPoint
import kotlinx.coroutines.flow.Flow
import kotlinx.datetime.LocalDate

interface EmotionRepository {
    fun getEmotion(date: LocalDate): Flow<EmotionModel?>
    suspend fun upsertEmotion(emotionModel: EmotionModel)
    fun getAllEmotions(): Flow<List<EmotionModel>>
    suspend fun upsertEmotions(list: List<EmotionModel>)
    fun getEmotionWithWeatherFlow(): Flow<List<EmotionWithWeatherModel>>
    fun getEmotionRatioFlow(): Flow<List<EmotionCountModel>>
    fun getLineChartDayPointList(dateFrom: LocalDate): Flow<List<LineChartDayPoint>>
}
