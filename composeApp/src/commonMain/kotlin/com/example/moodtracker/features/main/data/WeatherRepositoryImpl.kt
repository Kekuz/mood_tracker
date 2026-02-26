package com.example.moodtracker.features.main.data

import co.touchlab.kermit.Logger
import com.example.moodtracker.features.main.domain.Measurement
import com.example.moodtracker.features.main.domain.WeatherDataLocalDataSource
import com.example.moodtracker.features.main.domain.WeatherModel
import com.example.moodtracker.features.main.domain.WeatherNetworkRepository
import com.example.moodtracker.features.main.domain.WeatherRepository
import kotlinx.coroutines.flow.Flow

class WeatherRepositoryImpl(
    private val weatherDataLocalDataSource: WeatherDataLocalDataSource,
    private val weatherNetworkRepository: WeatherNetworkRepository,
) : WeatherRepository {
    override suspend fun saveWeatherFromNetwork(
        city: String,
        measurement: Measurement,
    ) {
        try {
            val weatherResult = weatherNetworkRepository.getWeatherForecast(
                city = city,
                measure = measurement,
            )
            weatherDataLocalDataSource.saveWeather(weatherResult)
        } catch (e: Exception) {
            Logger.e(e) { "Network error ${e.message}" }
        }
    }

    override fun getWeather(date: String): Flow<WeatherModel?> =
        weatherDataLocalDataSource.getWeather(date)
}
