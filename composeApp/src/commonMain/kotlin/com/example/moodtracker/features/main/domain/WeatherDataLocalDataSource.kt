package com.example.moodtracker.features.main.domain

import kotlinx.coroutines.flow.Flow

interface WeatherDataLocalDataSource {
    suspend fun saveWeather(model: WeatherModel)

    fun getWeather(date: String): Flow<WeatherModel?>
}
