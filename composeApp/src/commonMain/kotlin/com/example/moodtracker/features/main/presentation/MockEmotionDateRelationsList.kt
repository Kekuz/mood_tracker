package com.example.moodtracker.features.main.presentation

import com.example.moodtracker.core.getToday
import com.example.moodtracker.features.main.domain.Emotion
import com.example.moodtracker.features.main.domain.EmotionModel
import kotlinx.datetime.DatePeriod
import kotlinx.datetime.minus

val mockEmotionModels = listOf(
    EmotionModel(
        emotion = Emotion.HAPPINESS,
        fillings = "Веселье было",
        date = getToday().minus(DatePeriod(days = 1))
    ),
    EmotionModel(
        emotion = Emotion.ANGER,
        fillings = "Злой был(",
        date = getToday().minus(DatePeriod(days = 2))
    ),
    EmotionModel(
        emotion = Emotion.ANXIETY,
        fillings = "Тревога",
        date = getToday().minus(DatePeriod(days = 3))
    ),
    EmotionModel(
        emotion = Emotion.NEUTRAL,
        fillings = "Норм",
        date = getToday().minus(DatePeriod(days = 4))
    ),
    EmotionModel(
        emotion = Emotion.SADNESS,
        fillings = "Ужастно грустил",
        date = getToday().minus(DatePeriod(days = 5))
    )
)
