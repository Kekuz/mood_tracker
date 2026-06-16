package com.example.moodtracker.features.main.data.local.emotion

import co.touchlab.kermit.Logger
import com.example.moodtracker.features.graphics.data.local.toEmotionCountModelList
import com.example.moodtracker.features.graphics.data.local.toEmotionWithWeatherModelList
import com.example.moodtracker.features.graphics.data.local.toLineChartDayPointList
import com.example.moodtracker.features.main.domain.emotion.EmotionLocalDataSource
import com.example.moodtracker.features.main.domain.emotion.EmotionModel
import com.example.moodtracker.features.main.domain.emotion.toEmotionModel
import com.example.moodtracker.features.main.domain.emotion.toEmotionModelList
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.datetime.LocalDate

class EmotionLocalDataSourceImpl(
    private val dao: EmotionDao,
) : EmotionLocalDataSource {
    override suspend fun upsertEmotion(model: EmotionModel) {
        val oldEmotion = dao.getEmotion(model.date).first()
        if (oldEmotion != null) {
            dao.saveEmotion(model.toEmotionModel().copy(id = oldEmotion.id))
            Logger.d { "Emotion was updated for ${model.date}" }
        } else {
            dao.saveEmotion(model.toEmotionModel())
            Logger.d { "Emotion for ${model.date} is saved" }
        }
    }

    override suspend fun upsertEmotions(list: List<EmotionModel>) =
        dao.upsertEmotions(list.toEmotionModelList())

    override fun getEmotion(date: LocalDate) =
        dao.getEmotion(date).map { it?.toEmotionModel() }

    override fun getAllEmotions() =
        dao.getAllEmotions().map { it.toEmotionListModel() }

    override fun getEmotionWithWeatherFlow() =
        dao.getEmotionWithWeatherDbModelsFlow().map { it.toEmotionWithWeatherModelList() }

    override fun getEmotionRatioFlow() =
        dao.getEmotionRatio().map { it.toEmotionCountModelList() }

    override fun getLineChartDayPointList(dateFrom: LocalDate) =
        dao.getEmotionWithWeatherDbModelsFromDateFlow(dateFrom).map { it.toLineChartDayPointList() }
}
