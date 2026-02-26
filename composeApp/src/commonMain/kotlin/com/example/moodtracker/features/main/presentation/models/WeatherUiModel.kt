package com.example.moodtracker.features.main.presentation.models

data class WeatherUiModel(
    val weatherFeelsLike: String? = null,
    val weatherTemp: String? = null,
    val weatherDescription: String? = null,
    val iconName: String? = null,
    val pressure: String? = null,
    val humidity: String? = null,
    val visibility: String? = null,
)
