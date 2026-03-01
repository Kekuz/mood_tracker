package com.example.moodtracker.features.main.domain.weather

import com.example.moodtracker.features.main.data.local.weather.WeatherDbModel
import kotlinx.datetime.LocalDate
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

data class WeatherModel(
    val weatherFeelsLike: Double?,
    val weatherTemp: Double?,
    val weatherTypeId: Int?,
    val weatherDescription: String?,
    val iconName: String?,
    val pressure: Int?,
    val humidity: Int?,
    val visibility: Int?,
    val date: LocalDate,
)

@OptIn(ExperimentalUuidApi::class)
fun WeatherModel.toWeatherDbModel() =
    WeatherDbModel(
        id = Uuid.random().toString(),
        weatherTypeId = weatherTypeId,
        weatherFeelsLike = weatherFeelsLike,
        weatherTemp = weatherTemp,
        weatherDescription = weatherDescription,
        iconName = iconName,
        pressure = pressure,
        humidity = humidity,
        visibility = visibility,
        date = date,
    )
