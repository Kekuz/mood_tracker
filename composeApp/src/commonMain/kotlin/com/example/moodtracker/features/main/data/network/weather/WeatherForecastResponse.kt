package com.example.moodtracker.features.main.data.network.weather

import com.example.moodtracker.core.getToday
import com.example.moodtracker.features.main.domain.weather.WeatherModel
import kotlinx.serialization.Serializable

@Serializable
data class WeatherForecastResponse(
    val main: MainWeatherDto,
    val visibility: Int?,
    val weather: List<WeatherDto>,
)

fun WeatherForecastResponse.toWeatherModel(): WeatherModel {
    val weather = weather.firstOrNull()

    return WeatherModel(
        weatherFeelsLike = main.feelsLike,
        weatherTemp = main.temp,
        weatherDescription =
            weather?.description?.replaceFirstChar { char ->
                char.uppercase()
            },
        iconName = weather?.icon,
        pressure = main.pressure,
        humidity = main.humidity,
        visibility = visibility,
        weatherTypeId = weather?.id,
        date = getToday()
    )
}
