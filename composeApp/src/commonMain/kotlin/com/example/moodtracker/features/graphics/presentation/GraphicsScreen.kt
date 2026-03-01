package com.example.moodtracker.features.graphics.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.moodtracker.features.graphics.domain.EmotionWithPercentModel
import com.example.moodtracker.features.graphics.domain.AverageEmotionForWeatherGraphicInfo
import com.example.moodtracker.features.graphics.presentation.composables.AverageMoodForWeather
import com.example.moodtracker.features.main.domain.emotion.Emotion
import com.example.moodtracker.ui.components.TopBarBottom
import com.example.moodtracker.ui.theme.MoodTrackerTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GraphicsScreen(
    uiState: State<GraphicsUiState>,
) {
    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            Column {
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
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.primary
                    )
                )
                TopBarBottom()
            }
        },
        contentWindowInsets = WindowInsets()
    ) { innerPadding ->
        val scrollState = rememberScrollState()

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
                .verticalScroll(scrollState)
        ) {
            Text(
                text = "Среднее настроение по типу погоды",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(start = 16.dp, bottom = 8.dp, end = 16.dp)
            )
            AverageMoodForWeather(
                modifier = Modifier.padding(horizontal = 16.dp).fillMaxWidth(),
                averageMoodForWeather = uiState.value.averageMoodForWeather,
            )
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
                )
            )
        )
    }
}
