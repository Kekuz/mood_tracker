package com.example.moodtracker.features.main.domain.emotion

import kotlinx.datetime.LocalDate
import kotlin.String

data class EmotionModel(
    val emotion: Emotion,
    val fillings: String,
    val date: LocalDate,
)
