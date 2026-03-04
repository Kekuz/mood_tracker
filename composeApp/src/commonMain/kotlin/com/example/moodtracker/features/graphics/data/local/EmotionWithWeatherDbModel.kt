package com.example.moodtracker.features.graphics.data.local

import androidx.room.Embedded
import androidx.room.Relation
import com.example.moodtracker.core.shortNameRus
import com.example.moodtracker.features.graphics.domain.EmotionWithWeatherModel
import com.example.moodtracker.features.graphics.domain.LineChartDayPoint
import com.example.moodtracker.features.main.data.local.emotion.EmotionDbModel
import com.example.moodtracker.features.main.data.local.emotion.toEmotionModel
import com.example.moodtracker.features.main.data.local.weather.WeatherDbModel
import com.example.moodtracker.features.main.data.local.weather.toWeatherModel

data class EmotionWithWeatherDbModel(
    @Embedded
    val emotion: EmotionDbModel,
    @Relation(
        parentColumn = "date",
        entityColumn = "date"
    )
    val weather: WeatherDbModel?
)

fun EmotionWithWeatherDbModel.toEmotionWithWeatherModel() =
    if (weather != null) {
        EmotionWithWeatherModel(
            emotion = emotion.toEmotionModel(),
            weather = weather.toWeatherModel(),
        )
    } else null


fun List<EmotionWithWeatherDbModel>.toEmotionWithWeatherModelList() =
    mapNotNull { it.toEmotionWithWeatherModel() }

fun EmotionWithWeatherDbModel.toLineChartDayPoint(): LineChartDayPoint? =
    if (weather != null && weather.weatherTemp?.toFloat() != null) {
        LineChartDayPoint(
            emotion = emotion.toEmotionModel().emotion,
            temperature = weather.weatherTemp.toFloat(),
            dayLabel = emotion.date.dayOfWeek.shortNameRus()
        )
    } else null

fun List<EmotionWithWeatherDbModel>.toLineChartDayPointList() =
    mapNotNull { it.toLineChartDayPoint() }
