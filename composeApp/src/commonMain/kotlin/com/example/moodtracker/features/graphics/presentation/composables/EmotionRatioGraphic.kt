package com.example.moodtracker.features.graphics.presentation.composables

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.moodtracker.features.graphics.domain.EmotionCountModel
import com.example.moodtracker.features.main.domain.emotion.Emotion
import com.example.moodtracker.ui.components.MoodTrackerCard
import com.example.moodtracker.ui.theme.MoodTrackerTheme
import kotlin.math.roundToInt

@Composable
fun EmotionRatioGraphic(
    modifier: Modifier = Modifier,
    emotionsRatio: List<EmotionCountModel>,
    emotionsCount: Int,
) {
    MoodTrackerCard(
        modifier = modifier
    ) {
        Text(
            text = "Процентное распределение эмоций",
            style = MaterialTheme.typography.titleSmall,
            modifier = Modifier
                .padding(horizontal = 16.dp)
                .padding(bottom = 12.dp, top = 16.dp)
        )
        Row(
            modifier = Modifier
                .padding(horizontal = 16.dp)
                .padding(bottom = 16.dp)
                .clip(RoundedCornerShape(4.dp))
        ) {
            emotionsRatio.forEach { emotionCount ->
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .height(24.dp)
                        .background(emotionCount.emotion.color)
                        .weight(emotionCount.count.toFloat())
                ) {
                    Text(
                        text = "${((emotionCount.count / emotionsCount.toDouble()) * 100.0).roundToInt()}%",
                        style = MaterialTheme.typography.labelMedium,
                        overflow = TextOverflow.Clip,
                        maxLines = 1,
                    )
                }
            }
        }
        FlowRow(

            modifier = Modifier
                .padding(horizontal = 16.dp)
                .padding(bottom = 16.dp)
        ) {
            emotionsRatio.forEach { emotionCount ->
                CircleWithName(
                    color = emotionCount.emotion.color,
                    emotionName = emotionCount.emotion.fullName,
                )
            }
        }
    }
}

@Composable
private fun CircleWithName(
    color: Color,
    emotionName: String,
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
    ){
        Box(
            modifier = Modifier
                .padding(end = 4.dp)
                .size(14.dp)
                .background(
                    color = color,
                    shape = CircleShape
                )
        )
        Text(
            text = emotionName,
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.padding(end = 8.dp)
        )
    }

}

@Composable
@Preview
private fun Preview() {
    MoodTrackerTheme {
        EmotionRatioGraphic(
            emotionsCount = 15,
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
    }
}
