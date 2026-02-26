package com.example.moodtracker.features.main.domain

import com.example.moodtracker.features.main.data.network.WeatherForecastResponse
import com.example.moodtracker.features.main.presentation.models.WeatherUiModel

interface WeatherNetworkRepository {
    suspend fun getWeatherForecast(
        city: String,
        measure: Measurement,
    ): WeatherForecastResponse
}
