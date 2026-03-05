package com.example.moodtracker.features.graphics.presentation

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.moodtracker.features.graphics.domain.EmotionWithPercentModel
import com.example.moodtracker.features.graphics.domain.AverageEmotionForWeatherGraphicInfo
import com.example.moodtracker.features.graphics.domain.EmotionCountModel
import com.example.moodtracker.features.graphics.domain.LineChartDayPoint
import com.example.moodtracker.features.graphics.presentation.composables.AverageMoodForWeather
import com.example.moodtracker.features.graphics.presentation.composables.EmotionRatioGraphic
import com.example.moodtracker.features.graphics.presentation.composables.lineChart.WeatherTempTrendGraphic
import com.example.moodtracker.features.main.domain.emotion.Emotion
import com.example.moodtracker.ui.components.TopBarBottom
import com.example.moodtracker.ui.theme.MoodTrackerTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GraphicsScreen(
    uiState: State<GraphicsUiState>,
) {
    val scrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior()
    val collapsedFraction = scrollBehavior.state.collapsedFraction
    val shape by animateDpAsState(
        targetValue = 24.dp * (1f - collapsedFraction),
        label = ""
    )
    Scaffold(
        modifier = Modifier
            .nestedScroll(scrollBehavior.nestedScrollConnection),
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = MaterialTheme.colorScheme.primary,
                shape = RoundedCornerShape(
                    bottomStart = shape,
                    bottomEnd = shape
                ),
                tonalElevation = 4.dp
            ) {
                TopAppBar(
                    title = {
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Персональные графики",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onPrimary,
                                modifier = Modifier.padding(start = 8.dp)
                            )
                        }
                    },
                    scrollBehavior = scrollBehavior,
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Color.Transparent,
                        scrolledContainerColor = Color.Transparent
                    )
                )
            }
        },
        contentWindowInsets = WindowInsets()
    ) { innerPadding ->
        if (uiState.value.visibleState == GraphicsUiState.VisibleState.Loading) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Transparent),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
            }
            return@Scaffold
        }

        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .nestedScroll(scrollBehavior.nestedScrollConnection)
                .verticalScroll(rememberScrollState())
        ) {
            if (uiState.value.averageMoodForWeather.isNotEmpty()) {
                AverageMoodForWeather(
                    modifier = Modifier
                        .padding(horizontal = 16.dp)
                        .padding(top = 16.dp)
                        .fillMaxWidth(),
                    averageMoodForWeather = uiState.value.averageMoodForWeather,
                )
            }
            if (uiState.value.emotionsRatio.isNotEmpty()) {
                EmotionRatioGraphic(
                    modifier = Modifier
                        .padding(horizontal = 16.dp)
                        .padding(top = 16.dp)
                        .fillMaxWidth(),
                    emotionsRatio = uiState.value.emotionsRatio,
                    emotionsCount = uiState.value.allEmotionsCount,
                )
            }
            if (uiState.value.lineChartDayPointsList.size > 2) {
                WeatherTempTrendGraphic(
                    data = uiState.value.lineChartDayPointsList,
                    maxValue = uiState.value.lineChartDayPointMaxValue,
                    minValue = uiState.value.lineChartDayPointMinValue,
                    modifier = Modifier.padding(16.dp)
                )
            }
        }
    }
}

@Preview
@Composable
private fun Preview() {
    MoodTrackerTheme {
        GraphicsScreen(
            uiState = mutableStateOf(
                GraphicsUiState(
                    visibleState = GraphicsUiState.VisibleState.Idle,
                    lineChartDayPointsList = listOf(
                        LineChartDayPoint("Пн", 3.2f, Emotion.HAPPINESS),
                        LineChartDayPoint("Вт", 3.8f, Emotion.ANGER),
                        LineChartDayPoint("Ср", 2.9f, Emotion.NEUTRAL),
                        LineChartDayPoint("Чт", 4.1f, Emotion.HAPPINESS),
                        LineChartDayPoint("Пт", 4.3f, Emotion.ANXIETY),
                        LineChartDayPoint("Сб", 4.0f, Emotion.NEUTRAL),
                        LineChartDayPoint("Вс", 3.7f, Emotion.SADNESS),
                    ),
                    lineChartDayPointMaxValue = 5f,
                    lineChartDayPointMinValue = 1f,
                    allEmotionsCount = 15,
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
                    ),
                    emotionsRatio = listOf(
                        EmotionCountModel(
                            emotion = Emotion.HAPPINESS,
                            count = 5
                        ),
                        EmotionCountModel(
                            emotion = Emotion.ANGER,
                            count = 4
                        ),
                        EmotionCountModel(
                            emotion = Emotion.SADNESS,
                            count = 3
                        ),
                        EmotionCountModel(
                            emotion = Emotion.NEUTRAL,
                            count = 2
                        ),
                        EmotionCountModel(
                            emotion = Emotion.ANXIETY,
                            count = 1
                        )
                    )
                )
            )
        )
    }
}
