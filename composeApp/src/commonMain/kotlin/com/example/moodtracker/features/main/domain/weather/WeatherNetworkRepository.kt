package com.example.moodtracker.features.main.domain.weather

interface WeatherNetworkRepository {
    suspend fun getWeatherForecast(
        city: String,
        measure: Measurement,
    ): WeatherModel
}
