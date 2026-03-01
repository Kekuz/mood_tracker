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

fun WeatherModel.simplifyWeatherDescription(): WeatherModel {
    val newDescription = when (this.weatherTypeId) {
        200, 201, 202, 210, 211, 212, 221, 230, 231, 232 -> "Гроза"
        300, 301, 302, 310, 311, 312, 313, 314, 321 -> "Морось"
        500, 501, 502, 503, 504, 511, 520, 521, 522, 531 -> "Дождь"
        600, 601, 602, 611, 612, 613, 615, 616, 620, 621, 622 -> "Снег"
        701, 711, 721, 731, 741, 751, 761, 762, 771, 781 -> "Туман"
        800 -> "Ясно"
        801, 802, 803, 804 -> "Облачно"
        else -> null
    }
    return copy(weatherDescription = newDescription)
}
