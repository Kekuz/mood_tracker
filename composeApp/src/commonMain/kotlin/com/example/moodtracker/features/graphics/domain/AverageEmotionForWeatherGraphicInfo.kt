package com.example.moodtracker.features.graphics.domain

data class AverageEmotionForWeatherGraphicInfo(
    val weatherIcon: String,
    val emotionsWithPercent: List<EmotionWithPercentModel>
)
