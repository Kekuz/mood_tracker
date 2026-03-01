package com.example.moodtracker.features.main.presentation.mock

import com.example.moodtracker.core.getToday
import com.example.moodtracker.features.main.domain.emotion.Emotion
import com.example.moodtracker.features.main.domain.emotion.EmotionModel
import kotlinx.datetime.DatePeriod
import kotlinx.datetime.minus

private val days = (1..14).toList().shuffled()

val mockEmotionModels = days.map { dayOffset ->
    EmotionModel(
        emotion = Emotion.entries.random(),
        fillings = "Mock data",
        date = getToday().minus(DatePeriod(days = dayOffset))
    )
}
