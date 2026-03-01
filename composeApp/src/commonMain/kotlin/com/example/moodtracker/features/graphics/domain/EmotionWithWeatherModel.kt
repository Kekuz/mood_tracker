package com.example.moodtracker.features.graphics.domain

import com.example.moodtracker.features.main.domain.emotion.EmotionModel
import com.example.moodtracker.features.main.domain.weather.WeatherModel

data class EmotionWithWeatherModel(
    val emotion: EmotionModel,
    val weather: WeatherModel
)
