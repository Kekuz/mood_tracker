package com.example.moodtracker.features.graphics.domain

import com.example.moodtracker.features.main.domain.emotion.Emotion

data class EmotionWithPercentModel(
    val emotion: Emotion,
    val percent: Double? = null,
)
