package com.example.moodtracker.features.graphics.data

import com.example.moodtracker.features.graphics.domain.EmotionWithWeatherIconModel
import com.example.moodtracker.features.graphics.domain.GraphicsRepository
import com.example.moodtracker.features.main.domain.emotion.Emotion.Companion.fromId
import com.example.moodtracker.features.main.domain.emotion.EmotionRepository
import com.example.moodtracker.features.main.domain.weather.simplifyWeatherDescription
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlin.math.roundToInt

class GraphicsRepositoryImpl(
    private val emotionRepository: EmotionRepository,
) : GraphicsRepository {
    override fun getEmotionForWeatherMapFlow(): Flow<Map<String, EmotionWithWeatherIconModel>> {
        return emotionRepository.getEmotionWithWeatherFlow().map { list ->
            val emotionWithSimplifyWeather =
                list.map { it.copy(weather = it.weather.simplifyWeatherDescription()) }

            emotionWithSimplifyWeather.groupBy(
                keySelector = { it.weather.weatherDescription },
                valueTransform = {
                    EmotionWithWeatherIconModel(
                        emotion = it.emotion.emotion,
                        weatherIcon = it.weather.iconName ?: ""
                    )
                }
            ).mapNotNull { (description, items) ->

                if (description == null) return@mapNotNull null

                val averageEmotion = items
                    .map { it.emotion.id }
                    .average()
                    .roundToInt()
                    .fromId()

                if (averageEmotion == null) return@mapNotNull null

                description to EmotionWithWeatherIconModel(
                    emotion = averageEmotion,
                    weatherIcon = items.first().weatherIcon
                )

            }.toMap() // и тут map и там map...
        }
    }
}
