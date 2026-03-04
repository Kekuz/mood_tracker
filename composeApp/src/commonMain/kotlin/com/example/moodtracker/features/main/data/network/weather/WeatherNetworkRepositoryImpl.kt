package com.example.moodtracker.features.main.data.network.weather

import com.example.moodtracker.core.ApiConfig
import com.example.moodtracker.features.main.domain.weather.Measurement
import com.example.moodtracker.features.main.domain.weather.WeatherModel
import com.example.moodtracker.features.main.domain.weather.WeatherNetworkRepository
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.http.isSuccess

class WeatherNetworkRepositoryImpl(
    private val client: HttpClient,
    private val apiKey: String,
) : WeatherNetworkRepository {
    override suspend fun getWeatherForecast(
        city: String,
        measure: Measurement,
    ): WeatherModel {
        val response = client.get(ApiConfig.baseWeatherUrl) {
            url {
                parameters.append("q", "$city,ru")
                parameters.append("APPID", apiKey)
                parameters.append("lang", "ru")
                parameters.append("units", measure.value)
            }
        }

        if (!response.status.isSuccess()) {
            throw Exception("HTTP error: ${response.status}")
        }

        return response.body<WeatherForecastResponse>().toWeatherModel()
    }
}
