package com.example.moodtracker.features.main.domain

interface WeatherNetworkRepository {
    suspend fun getWeatherForecast(
        city: String,
        measure: Measurement,
    ): WeatherModel
}
