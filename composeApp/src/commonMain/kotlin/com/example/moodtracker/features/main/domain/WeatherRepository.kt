package com.example.moodtracker.features.main.domain

import kotlinx.coroutines.flow.Flow

interface WeatherRepository {
    suspend fun saveWeatherFromNetwork(
        city: String,
        measurement: Measurement,
    )

    fun getWeather(date: String): Flow<WeatherModel?>
}
