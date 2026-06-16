package com.example.moodtracker.features.main.data.local.emotion

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.moodtracker.features.main.domain.emotion.Emotion
import com.example.moodtracker.features.main.domain.emotion.EmotionModel
import kotlinx.datetime.LocalDate

@Entity(
    tableName = "emotion"
)
data class EmotionDbModel(
    @PrimaryKey
    val id: String,
    val emotion: Emotion,
    val date: LocalDate,
)

fun EmotionDbModel.toEmotionModel() = EmotionModel(
    emotion = emotion,
    date = date,
)

fun List<EmotionDbModel>.toEmotionListModel() = map { it.toEmotionModel() }

