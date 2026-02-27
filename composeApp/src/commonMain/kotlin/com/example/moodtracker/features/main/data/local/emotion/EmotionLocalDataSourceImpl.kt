package com.example.moodtracker.features.main.data.local.emotion

import co.touchlab.kermit.Logger
import com.example.moodtracker.features.main.domain.EmotionLocalDataSource
import com.example.moodtracker.features.main.domain.EmotionModel
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.datetime.LocalDate

class EmotionLocalDataSourceImpl(
    private val dao: EmotionDao,
): EmotionLocalDataSource {
    override suspend fun upsertEmotion(model: EmotionModel) {
        val oldEmotion = dao.getEmotion(model.date.toString()).first()
        if (oldEmotion != null) {
            dao.saveEmotion(model.toEmotionModel().copy(id = oldEmotion.id))
            Logger.d { "Emotion was updated for ${model.date}" }
        } else {
            dao.saveEmotion(model.toEmotionModel())
            Logger.d { "Emotion for ${model.date} is saved" }
        }
    }

    override fun getEmotion(date: LocalDate) =
        dao.getEmotion(date.toString()).map { it?.toEmotionModel() }
}
