package com.example.moodtracker.features.main.domain.emotion

import com.example.moodtracker.features.main.data.local.emotion.EmotionDbModel
import kotlinx.datetime.LocalDate
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

data class EmotionModel(
    val emotion: Emotion,
    val date: LocalDate,
)

@OptIn(ExperimentalUuidApi::class)
fun EmotionModel.toEmotionModel() = EmotionDbModel(
    id = Uuid.random().toString(),
    emotion = emotion,
    date = date,
)

fun List<EmotionModel>.toEmotionModelList() = map { it.toEmotionModel() }
