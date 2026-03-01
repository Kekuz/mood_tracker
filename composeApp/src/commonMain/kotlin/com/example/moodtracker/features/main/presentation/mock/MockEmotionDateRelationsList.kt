package com.example.moodtracker.features.main.presentation.mock

import com.example.moodtracker.core.getToday
import com.example.moodtracker.features.main.domain.emotion.Emotion
import com.example.moodtracker.features.main.domain.emotion.EmotionModel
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
    ),
    EmotionModel(
        emotion = Emotion.HAPPINESS,
        fillings = "Был весел и бодр",
        date = getToday().minus(DatePeriod(days = 6))
    ),
    EmotionModel(
        emotion = Emotion.NEUTRAL,
        fillings = "Просто норм себя чувствовал",
        date = getToday().minus(DatePeriod(days = 7))
    )
)
