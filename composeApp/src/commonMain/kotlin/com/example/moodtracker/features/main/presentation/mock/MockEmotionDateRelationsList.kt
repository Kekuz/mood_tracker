package com.example.moodtracker.features.main.presentation.mock

import com.example.moodtracker.core.getToday
import com.example.moodtracker.features.main.domain.emotion.Emotion
import com.example.moodtracker.features.main.domain.emotion.EmotionModel
import kotlinx.datetime.DatePeriod
import kotlinx.datetime.minus

val mockEmotionModels = (1..14).map { dayOffset ->
    EmotionModel(
        emotion = Emotion.entries.random(),
        date = getToday().minus(DatePeriod(days = dayOffset))
    )
}
