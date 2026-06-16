package com.example.moodtracker.features.main.presentation.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.moodtracker.features.main.domain.emotion.Emotion
import com.example.moodtracker.features.main.domain.weather.TemperatureMeasure
import com.example.moodtracker.ui.components.MoodTrackerCard
import com.example.moodtracker.ui.theme.MoodTrackerTheme
import moodtracker.composeapp.generated.resources.emotion_anger
import moodtracker.composeapp.generated.resources.Res
import moodtracker.composeapp.generated.resources.emotion_anxiety
import moodtracker.composeapp.generated.resources.emotion_happiness
import moodtracker.composeapp.generated.resources.emotion_neutral
import moodtracker.composeapp.generated.resources.emotion_sadness
import moodtracker.composeapp.generated.resources.setting_01d
import moodtracker.composeapp.generated.resources.setting_01n
import moodtracker.composeapp.generated.resources.setting_02_03_04
import moodtracker.composeapp.generated.resources.setting_09
import moodtracker.composeapp.generated.resources.setting_10
import moodtracker.composeapp.generated.resources.setting_11
import moodtracker.composeapp.generated.resources.setting_13
import moodtracker.composeapp.generated.resources.setting_50
import org.jetbrains.compose.resources.painterResource

@Composable
fun WeatherBlockWithCharacter(
    modifier: Modifier = Modifier,
    weatherFeelsLike: String?,
    weatherTemp: String?,
    weatherDescription: String?,
    iconName: String?,
    characterMood: Emotion,
    temperatureMeasure: TemperatureMeasure,
    isLoading: Boolean,
) {
    Row(
        modifier = modifier.height(IntrinsicSize.Min),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        MoodTrackerCard(
            modifier = Modifier.weight(1f).aspectRatio(1f)
        ) {
            if (isLoading){
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color.Transparent),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }else{
                Column(
                    modifier = Modifier.fillMaxSize().padding(all = 16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center,
                ) {
                    weatherFeelsLike?.let {
                        Text(
                            text = "Ощущается как $weatherFeelsLike${temperatureMeasure.symbol}",
                            style = MaterialTheme.typography.bodyMedium,
                            maxLines = 1,
                            overflow = TextOverflow.MiddleEllipsis
                        )
                    }
                    weatherTemp?.let {
                        Text(
                            text = "$weatherTemp${temperatureMeasure.symbol}",
                            style = MaterialTheme.typography.titleLarge,
                            fontSize = 40.sp,
                            maxLines = 1,
                            overflow = TextOverflow.Visible
                        )
                    }
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        weatherDescription?.let {
                            Text(
                                text = weatherDescription,
                                style = MaterialTheme.typography.bodyMedium,
                                maxLines = 2,
                                textAlign = TextAlign.Center,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.weight(1f)
                            )
                        }
                        iconName?.let {
                            WeatherIcon(
                                iconName = iconName,
                                modifier = Modifier.size(64.dp)
                            )
                        }
                    }
                }
            }
        }
        MoodTrackerCard(
            modifier = Modifier.weight(1f).aspectRatio(1f)
        ) {
            Box{
                Image(
                    painter = painterResource(getCharacterEmotion(characterMood)),
                    contentDescription = "character",
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
                val characterSetting = getCharacterSetting(iconName)
                characterSetting?.let {
                    Image(
                        painter = painterResource(characterSetting),
                        contentDescription = "character",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                }
            }
        }
    }
}

private fun getCharacterSetting(iconName: String?) = when (iconName) {
    "01d" -> Res.drawable.setting_01d
    "01n" -> Res.drawable.setting_01n
    "02d", "02n", "03d", "03n", "04d", "04n" -> Res.drawable.setting_02_03_04
    "09d", "09n" -> Res.drawable.setting_09
    "10d", "10n" -> Res.drawable.setting_10
    "11d", "11n" -> Res.drawable.setting_11
    "13d", "13n" -> Res.drawable.setting_13
    "50d", "50n" -> Res.drawable.setting_50
    else -> null
}

private fun getCharacterEmotion(emotion: Emotion?) = when (emotion) {
    Emotion.ANGER -> Res.drawable.emotion_anger
    Emotion.ANXIETY -> Res.drawable.emotion_anxiety
    Emotion.SADNESS -> Res.drawable.emotion_sadness
    Emotion.NEUTRAL -> Res.drawable.emotion_neutral
    Emotion.HAPPINESS -> Res.drawable.emotion_happiness
    else -> Res.drawable.emotion_neutral
}

@Preview(showBackground = true)
@Composable
private fun Preview() {
    MoodTrackerTheme {
        WeatherBlockWithCharacter(
            weatherFeelsLike = "-15",
            weatherTemp = "-10",
            weatherDescription = "Снег",
            iconName = "13d",
            characterMood = Emotion.HAPPINESS,
            temperatureMeasure = TemperatureMeasure.FAHRENHEIT,
            isLoading = false
        )
    }
}
