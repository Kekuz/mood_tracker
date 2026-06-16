package com.example.moodtracker.features.graphics.data

import com.example.moodtracker.features.graphics.domain.EmotionWithPercentModel
import com.example.moodtracker.features.graphics.domain.AverageEmotionForWeatherGraphicInfo
import com.example.moodtracker.features.graphics.domain.EmotionCountModel
import com.example.moodtracker.features.graphics.domain.GraphicsRepository
import com.example.moodtracker.features.graphics.domain.LineChartDayPoint
import com.example.moodtracker.features.main.domain.emotion.EmotionRepository
import com.example.moodtracker.features.main.domain.weather.simplifyWeatherDescription
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.datetime.LocalDate

class GraphicsRepositoryImpl(
    private val emotionRepository: EmotionRepository,
) : GraphicsRepository {
    override fun getEmotionForWeatherMapFlow(): Flow<Map<String, AverageEmotionForWeatherGraphicInfo>> {
        return emotionRepository
            .getEmotionWithWeatherFlow()
            .map { list ->
                list.mapNotNull { item -> //Проходимся по списку выкидывая null
                    val simplified = item.weather
                        .simplifyWeatherDescription() // Упрощаем погодные условия до 7 базовых

                    val description =
                        simplified.weatherDescription // Проверка описания погоды на null
                            ?: return@mapNotNull null

                    description to item
                }
                    .groupBy( // группируем в map, ключ - описание, значение - отношение эмоций к погоде
                        keySelector = { it.first },
                        valueTransform = { it.second }
                    ).mapValues { (_, items) -> // делаем маппинг значения
                    val total = items.size.toDouble()
                    val weatherIcon = items.first().weather.iconName ?: ""

                    val emotionsWithPercent = // Считаем список эмоций с частотой появления
                        items.groupingBy { it.emotion.emotion }
                            .eachCount()
                            .map { (emotion, count) ->
                                EmotionWithPercentModel(
                                    emotion = emotion,
                                    percent = (count / total) * 100.0
                                )
                            }
                            .sortedByDescending { it.percent } // Фильтруем по частоте
                            .take(TOP_COUNT_EMOTIONS_IN_WEATHER_DESCRIPTION) // Берем топ 3


                    AverageEmotionForWeatherGraphicInfo(
                        weatherIcon = weatherIcon,
                        emotionsWithPercent = emotionsWithPercent
                    )
                }
            }
    }

    override fun emotionRatio(): Flow<List<EmotionCountModel>> =
        emotionRepository.getEmotionRatioFlow()

    override fun getLineChartDayPointList(dateFrom: LocalDate): Flow<List<LineChartDayPoint>> =
        emotionRepository.getLineChartDayPointList(dateFrom)

    companion object {
        private const val TOP_COUNT_EMOTIONS_IN_WEATHER_DESCRIPTION = 3
    }
}
