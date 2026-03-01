package com.example.moodtracker.features.main.presentation.models

import com.example.moodtracker.features.main.domain.weather.WeatherModel
import kotlin.math.roundToInt

data class WeatherUiModel(
    val weatherFeelsLike: String? = null,
    val weatherTemp: String? = null,
    val weatherDescription: String? = null,
    val iconName: String? = null,
    val pressure: String? = null,
    val humidity: String? = null,
    val visibility: String? = null,
)

fun WeatherModel.toWeatherUiModel() = WeatherUiModel(
    weatherFeelsLike = weatherFeelsLike?.roundToInt()?.toString(),
    weatherTemp = weatherTemp?.roundToInt()?.toString(),
    weatherDescription = weatherDescription?.replaceFirstChar { char ->
        char.uppercase()
    },
    iconName = iconName,
    pressure = pressure?.toString(),
    humidity = humidity?.toString(),
    visibility = visibility?.toString(),
)
