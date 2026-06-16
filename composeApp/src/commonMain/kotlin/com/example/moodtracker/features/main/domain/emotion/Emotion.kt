package com.example.moodtracker.features.main.domain.emotion

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import moodtracker.composeapp.generated.resources.Res
import moodtracker.composeapp.generated.resources.cold_sweat
import moodtracker.composeapp.generated.resources.cry
import moodtracker.composeapp.generated.resources.rage
import moodtracker.composeapp.generated.resources.slightly_smiling_face
import moodtracker.composeapp.generated.resources.smile
import org.jetbrains.compose.resources.imageResource

enum class Emotion(
    val type: EmotionType,
    val color: Color,
    val fullName: String
) {
    ANGER(
        type = EmotionType.NEGATIVE,
        color = Color(0xFFD32F2F),
        fullName = "Злость"
    ),
    ANXIETY(
        type = EmotionType.NEGATIVE,
        color = Color(0xFF5C6BC0),
        fullName = "Тревога"
    ),
    SADNESS(
        type = EmotionType.NEGATIVE,
        color = Color(0xFF42A5F5),
        fullName = "Грусть"
    ),
    NEUTRAL(
        type = EmotionType.POSITIVE,
        color = Color(0xFFFFB300),
        fullName = "Нейтральное"
    ),
    HAPPINESS(
        type = EmotionType.POSITIVE,
        color = Color(0xFF43A047),
        fullName = "Радость"
    );
}

enum class EmotionType {
    POSITIVE,
    NEGATIVE,
}

@Composable
fun Emotion.getBitmapImage() =
    imageResource(drawable())


fun Emotion.drawable() = when (this) {
    Emotion.HAPPINESS -> Res.drawable.smile
    Emotion.ANXIETY -> Res.drawable.cold_sweat
    Emotion.ANGER -> Res.drawable.rage
    Emotion.SADNESS -> Res.drawable.cry
    Emotion.NEUTRAL -> Res.drawable.slightly_smiling_face
}
