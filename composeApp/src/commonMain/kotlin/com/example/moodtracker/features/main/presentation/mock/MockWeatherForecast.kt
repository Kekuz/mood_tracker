package com.example.moodtracker.features.main.presentation.mock

import com.example.moodtracker.core.getToday
import com.example.moodtracker.features.main.domain.weather.WeatherModel
import kotlinx.datetime.DatePeriod
import kotlinx.datetime.minus

val mockAllTypesWeatherForecast = listOf(
    // Group 2xx — Thunderstorm
    WeatherModel(
        weatherFeelsLike = 18.2,
        weatherTypeId = 202,
        weatherTemp = 19.0,
        weatherDescription = "Гроза с сильным дождём",
        iconName = "11d",
        pressure = 1004,
        humidity = 92,
        visibility = 6000,
        date = getToday().minus(DatePeriod(days = 1)),
    ),

    // Group 3xx — Drizzle
    WeatherModel(
        weatherFeelsLike = 12.5,
        weatherTypeId = 301,
        weatherTemp = 13.0,
        weatherDescription = "Морось",
        iconName = "09d",
        pressure = 1015,
        humidity = 88,
        visibility = 9000,
        date = getToday().minus(DatePeriod(days = 2)),
    ),

    // Group 5xx — Rain
    WeatherModel(
        weatherFeelsLike = 9.3,
        weatherTypeId = 501,
        weatherTemp = 10.0,
        weatherDescription = "Умеренный дождь",
        iconName = "10d",
        pressure = 1008,
        humidity = 85,
        visibility = 7000,
        date = getToday().minus(DatePeriod(days = 3)),
    ),

    // Group 6xx — Snow
    WeatherModel(
        weatherFeelsLike = -5.4,
        weatherTypeId = 601,
        weatherTemp = -3.0,
        weatherDescription = "Снег",
        iconName = "13d",
        pressure = 1018,
        humidity = 78,
        visibility = 4000,
        date = getToday().minus(DatePeriod(days = 4)),
    ),

    // Group 7xx — Atmosphere (туман)
    WeatherModel(
        weatherFeelsLike = 4.8,
        weatherTypeId = 741,
        weatherTemp = 5.0,
        weatherDescription = "Туман",
        iconName = "50d",
        pressure = 1022,
        humidity = 96,
        visibility = 800,
        date = getToday().minus(DatePeriod(days = 5)),
    ),

    // Group 800 — Clear
    WeatherModel(
        weatherFeelsLike = 23.7,
        weatherTypeId = 800,
        weatherTemp = 24.0,
        weatherDescription = "Ясно",
        iconName = "01d",
        pressure = 1016,
        humidity = 45,
        visibility = 10000,
        date = getToday().minus(DatePeriod(days = 6)),
    ),

    // Group 80x — Clouds
    WeatherModel(
        weatherFeelsLike = 16.4,
        weatherTypeId = 804,
        weatherTemp = 17.0,
        weatherDescription = "Пасмурно",
        iconName = "04d",
        pressure = 1012,
        humidity = 60,
        visibility = 10000,
        date = getToday().minus(DatePeriod(days = 7)),
    )
)

val mockAutumnWeatherForecast = listOf(
    WeatherModel(
        weatherFeelsLike = 12.4,
        weatherTypeId = 800,
        weatherTemp = 11.8,
        weatherDescription = "Ясно",
        iconName = "01d",
        pressure = 1018,
        humidity = 52,
        visibility = 10000,
        date = getToday().minus(DatePeriod(days = 1))
    ),
    WeatherModel(
        weatherFeelsLike = 10.9,
        weatherTypeId = 801,
        weatherTemp = 10.2,
        weatherDescription = "Малооблачно",
        iconName = "02d",
        pressure = 1016,
        humidity = 58,
        visibility = 10000,
        date = getToday().minus(DatePeriod(days = 2))
    ),
    WeatherModel(
        weatherFeelsLike = 9.3,
        weatherTypeId = 803,
        weatherTemp = 8.7,
        weatherDescription = "Облачно",
        iconName = "04d",
        pressure = 1014,
        humidity = 64,
        visibility = 10000,
        date = getToday().minus(DatePeriod(days = 3))
    ),
    WeatherModel(
        weatherFeelsLike = 7.8,
        weatherTypeId = 500,
        weatherTemp = 8.4,
        weatherDescription = "Небольшой дождь",
        iconName = "10d",
        pressure = 1009,
        humidity = 71,
        visibility = 8000,
        date = getToday().minus(DatePeriod(days = 4))
    ),
    WeatherModel(
        weatherFeelsLike = 11.6,
        weatherTypeId = 802,
        weatherTemp = 12.1,
        weatherDescription = "Переменная облачность",
        iconName = "03d",
        pressure = 1012,
        humidity = 68,
        visibility = 10000,
        date = getToday().minus(DatePeriod(days = 5))
    ),
    WeatherModel(
        weatherFeelsLike = 6.9,
        weatherTypeId = 701,
        weatherTemp = 7.3,
        weatherDescription = "Туман",
        iconName = "50d",
        pressure = 1012,
        humidity = 80,
        visibility = 4000,
        date = getToday().minus(DatePeriod(days = 6))
    ),
    WeatherModel(
        weatherFeelsLike = 14.2,
        weatherTypeId = 800,
        weatherTemp = 13.5,
        weatherDescription = "Ясно",
        iconName = "01d",
        pressure = 1019,
        humidity = 50,
        visibility = 10000,
        date = getToday().minus(DatePeriod(days = 7))
    ),
    WeatherModel(
        weatherFeelsLike = 12.0,
        weatherTypeId = 800,
        weatherTemp = 11.4,
        weatherDescription = "Ясно",
        iconName = "01d",
        pressure = 1018,
        humidity = 52,
        visibility = 10000,
        date = getToday().minus(DatePeriod(days = 8))
    ),
    WeatherModel(
        weatherFeelsLike = 10.3,
        weatherTypeId = 801,
        weatherTemp = 9.8,
        weatherDescription = "Малооблачно",
        iconName = "02d",
        pressure = 1016,
        humidity = 58,
        visibility = 10000,
        date = getToday().minus(DatePeriod(days = 9))
    ),
    WeatherModel(
        weatherFeelsLike = 8.7,
        weatherTypeId = 803,
        weatherTemp = 8.1,
        weatherDescription = "Облачно",
        iconName = "04d",
        pressure = 1014,
        humidity = 64,
        visibility = 10000,
        date = getToday().minus(DatePeriod(days = 10))
    ),
    WeatherModel(
        weatherFeelsLike = 7.5,
        weatherTypeId = 500,
        weatherTemp = 8.0,
        weatherDescription = "Небольшой дождь",
        iconName = "10d",
        pressure = 1009,
        humidity = 71,
        visibility = 8000,
        date = getToday().minus(DatePeriod(days = 11))
    ),
    WeatherModel(
        weatherFeelsLike = 11.9,
        weatherTypeId = 802,
        weatherTemp = 12.6,
        weatherDescription = "Переменная облачность",
        iconName = "03d",
        pressure = 1015,
        humidity = 60,
        visibility = 10000,
        date = getToday().minus(DatePeriod(days = 12))
    ),
    WeatherModel(
        weatherFeelsLike = 6.2,
        weatherTypeId = 701,
        weatherTemp = 6.8,
        weatherDescription = "Туман",
        iconName = "50d",
        pressure = 1012,
        humidity = 80,
        visibility = 4000,
        date = getToday().minus(DatePeriod(days = 13))
    ),
    WeatherModel(
        weatherFeelsLike = 13.8,
        weatherTypeId = 800,
        weatherTemp = 13.0,
        weatherDescription = "Ясно",
        iconName = "01d",
        pressure = 1019,
        humidity = 50,
        visibility = 10000,
        date = getToday().minus(DatePeriod(days = 14))
    )
)