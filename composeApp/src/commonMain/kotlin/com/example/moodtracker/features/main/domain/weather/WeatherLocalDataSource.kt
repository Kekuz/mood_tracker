package com.example.moodtracker.features.main.domain.weather

import kotlinx.coroutines.flow.Flow
import kotlinx.datetime.LocalDate

interface WeatherLocalDataSource {
    suspend fun upsertWeather(model: WeatherModel)

    fun getWeather(date: LocalDate): Flow<WeatherModel?>
    suspend fun upsertWeather(weather: List<WeatherModel>)
}
