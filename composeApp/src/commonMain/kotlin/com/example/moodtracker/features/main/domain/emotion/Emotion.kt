package com.example.moodtracker.features.main.domain.emotion

import androidx.compose.ui.graphics.Color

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