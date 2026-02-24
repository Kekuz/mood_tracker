package com.example.moodtracker.features.main.presentation

import com.example.moodtracker.core.getToday
import com.example.moodtracker.features.main.domain.Emotion
import kotlinx.datetime.DatePeriod
import kotlinx.datetime.minus

val mockEmotionDateRelationsMap = mapOf(
    getToday().minus(DatePeriod(days = 1)) to Emotion.HAPPINESS,
    getToday().minus(DatePeriod(days = 2)) to Emotion.ANGER,
    getToday().minus(DatePeriod(days = 3)) to Emotion.ANXIETY,
    getToday().minus(DatePeriod(days = 4)) to Emotion.NEUTRAL,
    getToday().minus(DatePeriod(days = 5)) to Emotion.SADNESS,
)
