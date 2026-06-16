package com.example.moodtracker.features.graphics.presentation.composables

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.moodtracker.features.graphics.domain.EmotionWithPercentModel
import com.example.moodtracker.features.graphics.domain.AverageEmotionForWeatherGraphicInfo
import com.example.moodtracker.features.main.domain.emotion.Emotion
import com.example.moodtracker.features.main.presentation.components.EmotionImage
import com.example.moodtracker.features.main.presentation.components.WeatherIcon
import com.example.moodtracker.ui.components.MoodTrackerCard
import com.example.moodtracker.ui.theme.MoodTrackerTheme
import kotlin.math.roundToInt

@Composable
fun AverageMoodForWeather(
    modifier: Modifier = Modifier,
    averageMoodForWeather: Map<String, AverageEmotionForWeatherGraphicInfo>,
) {
    MoodTrackerCard(
        modifier = modifier
    ) {
        Column(
            modifier = Modifier.padding(
                start = 8.dp,
                end = 16.dp,
                top = 16.dp,
                bottom = 16.dp,
            ),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = "Среднее настроение по типу погоды",
                style = MaterialTheme.typography.titleSmall,
                modifier = Modifier.padding(start = 8.dp, end = 16.dp)
            )

            averageMoodForWeather.forEach { item ->
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    WeatherIcon(
                        iconName = item.value.weatherIcon,
                        modifier = Modifier.height(38.dp).padding(end = 2.dp)
                    )
                    Text(
                        text = "${item.key} -",
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.padding(end = 8.dp)
                    )
                    item.value.emotionsWithPercent.forEach {
                        EmotionImage(
                            emotion = it.emotion,
                            modifier = Modifier.padding(end = 8.dp).size(24.dp)
                        )
                        Text(
                            text = "${it.percent?.roundToInt() ?: "?"}%",
                            style = MaterialTheme.typography.bodyMedium,
                            modifier = Modifier.padding(end = 8.dp)
                        )
                    }

                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun Preview() {
    MoodTrackerTheme {
        AverageMoodForWeather(
            averageMoodForWeather = mapOf(
                "Ясно" to AverageEmotionForWeatherGraphicInfo(
                    "01d",
                    listOf(
                        EmotionWithPercentModel(
                            Emotion.HAPPINESS,
                            90.0,
                        )
                    )
                ),
                "Ясно" to AverageEmotionForWeatherGraphicInfo(
                    "13d",
                    listOf(
                        EmotionWithPercentModel(
                            Emotion.NEUTRAL,
                            60.6,
                        )
                    )
                ),
                "Снег" to AverageEmotionForWeatherGraphicInfo(
                    "10d",
                    listOf(
                        EmotionWithPercentModel(
                            Emotion.SADNESS,
                            90.9,
                        )
                    )
                )
            )
        )
    }
}
