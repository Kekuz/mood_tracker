package com.example.moodtracker.features.main.data.network

import com.example.moodtracker.features.main.presentation.models.WeatherUiModel
import kotlinx.serialization.Serializable

@Serializable
data class WeatherForecastResponse(
    val main: MainWeatherDto,
    val visibility: Int?,
    val weather: List<WeatherDto>,
)
