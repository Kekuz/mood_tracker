package com.example.moodtracker.features.main.data.local.emotion

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.moodtracker.features.main.domain.emotion.Emotion
import com.example.moodtracker.features.main.domain.emotion.EmotionModel
import kotlinx.datetime.LocalDate
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@Entity(
    tableName = "emotion"
)
data class EmotionDbModel(
    @PrimaryKey
    val id: String,
    val emotion: Emotion,
    val fillings: String,
    val date: LocalDate,
)

fun EmotionDbModel.toEmotionModel() = EmotionModel(
    emotion = emotion,
    fillings = fillings,
    date = date,
)

fun List<EmotionDbModel>.toEmotionListModel() = map { it.toEmotionModel() }

@OptIn(ExperimentalUuidApi::class)
fun EmotionModel.toEmotionModel() = EmotionDbModel(
    id = Uuid.random().toString(),
    emotion = emotion,
    fillings = fillings,
    date = date,
)

fun List<EmotionModel>.toEmotionModelList() = map { it.toEmotionModel() }
