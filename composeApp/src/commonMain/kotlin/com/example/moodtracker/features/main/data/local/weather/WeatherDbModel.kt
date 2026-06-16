package com.example.moodtracker.features.main.data.local.weather

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.moodtracker.features.main.domain.weather.WeatherModel
import kotlinx.datetime.LocalDate

@Entity(
    tableName = "weather"
)
data class WeatherDbModel(
    @PrimaryKey
    val id: String,
    val weatherTypeId: Int?,
    val weatherFeelsLike: Double?,
    val weatherTemp: Double?,
    val weatherDescription: String?,
    val iconName: String?,
    val pressure: Int?,
    val humidity: Int?,
    val visibility: Int?,
    val date: LocalDate
)

fun WeatherDbModel.toWeatherModel() =
    WeatherModel(
        weatherFeelsLike = weatherFeelsLike,
        weatherTypeId = weatherTypeId,
        weatherTemp = weatherTemp,
        weatherDescription = weatherDescription,
        iconName = iconName,
        pressure = pressure,
        humidity = humidity,
        visibility = visibility,
        date = date,
    )
