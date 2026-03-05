package com.example.moodtracker.features.graphics.presentation.composables.lineChart

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.moodtracker.features.graphics.domain.LineChartDayPoint
import com.example.moodtracker.features.main.domain.emotion.Emotion
import com.example.moodtracker.ui.components.MoodTrackerCard
import com.example.moodtracker.ui.theme.MoodTrackerTheme

@Composable
fun WeatherTempTrendGraphic(
    modifier: Modifier = Modifier,
    data: List<LineChartDayPoint>,
    minValue: Float,
    maxValue: Float,
) {
    MoodTrackerCard(modifier = modifier) {
        Column(
            modifier = Modifier
                .padding(16.dp)
        ) {

            Text(
                text = "График зависимости настроения от температуры",
                style = MaterialTheme.typography.titleSmall,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            TemperatureLineChart(
                data = data,
                minValue = minValue,
                maxValue = maxValue,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 36.dp)
                    .height(180.dp)
                    .padding(horizontal = 16.dp)
                    .padding(start = 24.dp)
            )
            if (data.isNotEmpty()) {
                Text(
                    text = "Тренд: " + when {
                        data.last().temperature > data.first().temperature -> "рост"
                        data.last().temperature < data.first().temperature -> "падение"
                        else -> "стабильность"
                    },
                    style = MaterialTheme.typography.titleSmall,
                )
            }
        }
    }
}

@Composable
@Preview(showBackground = true)
private fun Preview() {
    MoodTrackerTheme {
        WeatherTempTrendGraphic(
            data = listOf(
                LineChartDayPoint("Пн", 3.2f, Emotion.HAPPINESS),
                LineChartDayPoint("Вт", 3.8f, Emotion.ANGER),
                LineChartDayPoint("Ср", 1f, Emotion.NEUTRAL),
                LineChartDayPoint("Чт", 5f, Emotion.HAPPINESS),
                LineChartDayPoint("Пт", 4.3f, Emotion.ANXIETY),
                LineChartDayPoint("Сб", 3.0f, Emotion.NEUTRAL),
                LineChartDayPoint("Вс", 3.7f, Emotion.SADNESS),
            ),
            minValue = 1f,
            maxValue = 5f
        )
    }
}