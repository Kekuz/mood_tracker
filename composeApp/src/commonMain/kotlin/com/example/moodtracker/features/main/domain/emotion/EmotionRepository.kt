package com.example.moodtracker.features.main.domain.emotion

import kotlinx.coroutines.flow.Flow
import kotlinx.datetime.LocalDate

interface EmotionRepository {
    fun getEmotion(date: LocalDate): Flow<EmotionModel?>
    suspend fun upsertEmotion(emotionModel: EmotionModel)
    fun getAllEmotions(): Flow<List<EmotionModel>>
    suspend fun upsertEmotions(list: List<EmotionModel>)
}
