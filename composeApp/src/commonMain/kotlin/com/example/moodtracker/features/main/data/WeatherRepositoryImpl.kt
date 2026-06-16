package com.example.moodtracker.features.main.data

import co.touchlab.kermit.Logger
import com.example.moodtracker.features.main.domain.weather.Measurement
import com.example.moodtracker.features.main.domain.weather.WeatherLocalDataSource
import com.example.moodtracker.features.main.domain.weather.WeatherModel
import com.example.moodtracker.features.main.domain.weather.WeatherNetworkRepository
import com.example.moodtracker.features.main.domain.weather.WeatherRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.datetime.LocalDate

class WeatherRepositoryImpl(
    private val weatherLocalDataSource: WeatherLocalDataSource,
    private val weatherNetworkRepository: WeatherNetworkRepository,
) : WeatherRepository {
    override suspend fun upsertWeatherFromNetwork(
        city: String,
        measurement: Measurement,
    ) {
        try {
            val weatherResult = weatherNetworkRepository.getWeatherForecast(
                city = city,
                measure = measurement,
            )
            weatherLocalDataSource.upsertWeather(weatherResult)
        } catch (e: Exception) {
            Logger.e(e) { "Network error ${e.message}" }
        }
    }

    override fun getWeather(date: LocalDate): Flow<WeatherModel?> =
        weatherLocalDataSource.getWeather(date)

    override suspend fun upsertWeather(weather: List<WeatherModel>) =
        weatherLocalDataSource.upsertWeather(weather)
}
