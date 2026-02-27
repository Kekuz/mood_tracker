package com.example.moodtracker.features.main.domain

import kotlinx.coroutines.flow.Flow
import kotlinx.datetime.LocalDate

interface WeatherRepository {
    suspend fun upsertWeatherFromNetwork(
        city: String,
        measurement: Measurement,
    )

    fun getWeather(date: LocalDate): Flow<WeatherModel?>
}
