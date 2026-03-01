package com.example.moodtracker.features.main.presentation.components

import androidx.compose.foundation.Image
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.moodtracker.features.main.domain.emotion.Emotion
import com.example.moodtracker.ui.theme.MoodTrackerTheme
import moodtracker.composeapp.generated.resources.Res
import moodtracker.composeapp.generated.resources.cold_sweat
import moodtracker.composeapp.generated.resources.cry
import moodtracker.composeapp.generated.resources.rage
import moodtracker.composeapp.generated.resources.slightly_smiling_face
import moodtracker.composeapp.generated.resources.smile
import org.jetbrains.compose.resources.painterResource

@Composable
fun EmotionImage(
    modifier: Modifier = Modifier,
    emotion: Emotion,
) {
    Image(
        painter = painterResource(emotion.drawable()),
        contentDescription = "emotion emoji",
        modifier = modifier,
    )
}

fun Emotion.drawable() = when (this) {
    Emotion.HAPPINESS -> Res.drawable.smile
    Emotion.ANXIETY -> Res.drawable.cold_sweat
    Emotion.ANGER -> Res.drawable.rage
    Emotion.SADNESS -> Res.drawable.cry
    Emotion.NEUTRAL -> Res.drawable.slightly_smiling_face
}

@Composable
@Preview
private fun Preview() {
    MoodTrackerTheme {
        EmotionImage(
            emotion = Emotion.HAPPINESS,
        )
    }
}
