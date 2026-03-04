package com.example.moodtracker.features.main.data

import co.touchlab.kermit.Logger
import com.example.moodtracker.features.graphics.domain.LineChartDayPoint
import com.example.moodtracker.features.main.domain.emotion.EmotionLocalDataSource
import com.example.moodtracker.features.main.domain.emotion.EmotionModel
import com.example.moodtracker.features.main.domain.emotion.EmotionRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.datetime.LocalDate

class EmotionRepositoryImpl(
    private val localDataSourceImpl: EmotionLocalDataSource
) : EmotionRepository {
    override suspend fun upsertEmotion(
        emotionModel: EmotionModel,
    ) {
        try {
            localDataSourceImpl.upsertEmotion(emotionModel)
        } catch (e: Exception) {
            Logger.e(e) { "Saving error ${e.message}" }
        }
    }

    override fun getEmotion(date: LocalDate): Flow<EmotionModel?> =
        localDataSourceImpl.getEmotion(date)

    override fun getAllEmotions(): Flow<List<EmotionModel>> =
        localDataSourceImpl.getAllEmotions()

    override suspend fun upsertEmotions(list: List<EmotionModel>) =
        localDataSourceImpl.upsertEmotions(list)

    override fun getEmotionWithWeatherFlow() =
        localDataSourceImpl.getEmotionWithWeatherFlow()

    override fun getEmotionRatioFlow() =
        localDataSourceImpl.getEmotionRatioFlow()

    override fun getLineChartDayPointList(dateFrom: LocalDate): Flow<List<LineChartDayPoint>> =
        localDataSourceImpl.getLineChartDayPointList(dateFrom)
}
