package com.example.moodtracker.features.graphics.domain

import com.example.moodtracker.features.main.domain.emotion.Emotion

data class EmotionWithWeatherIconModel(
    val emotion: Emotion,
    val weatherIcon: String,
)