package com.example.moodtracker.features.graphics.domain

import com.example.moodtracker.features.main.domain.emotion.Emotion

data class LineChartDayPoint(
    val dayLabel: String,
    val temperature: Float,
    val emotion: Emotion
)
