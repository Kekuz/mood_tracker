package com.example.moodtracker.features.graphics.data.local

import com.example.moodtracker.features.graphics.domain.EmotionCountModel
import com.example.moodtracker.features.main.domain.emotion.Emotion

data class EmotionCountDbModel(
    val emotion: Emotion,
    val count: Int,
)

fun EmotionCountDbModel.toEmotionCountModel() =
    EmotionCountModel(
        emotion = emotion,
        count = count,
    )

fun List<EmotionCountDbModel>.toEmotionCountModelList() = map { it.toEmotionCountModel() }
