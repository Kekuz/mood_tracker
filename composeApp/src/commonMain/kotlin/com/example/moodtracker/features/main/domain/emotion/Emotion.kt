package com.example.moodtracker.features.main.domain.emotion

import androidx.compose.ui.graphics.Color

enum class Emotion(
    val type: EmotionType,
    val color: Color,
    val fullName: String
) {
    ANGER(
        type = EmotionType.NEGATIVE,
        color = Color(0xffe6570f),
        fullName = "Злость"
    ),
    ANXIETY(
        type = EmotionType.NEGATIVE,
        color = Color(0xff366fe2),
        fullName = "Тревога"
    ),
    SADNESS(
        type = EmotionType.NEGATIVE,
        color = Color(0xff40aff4),
        fullName = "Грусть"
    ),
    NEUTRAL(
        type = EmotionType.POSITIVE,
        color = Color(0xffefd330),
        fullName = "Нейтральное"
    ),
    HAPPINESS(
        type = EmotionType.POSITIVE,
        color = Color(0xff1ae300),
        fullName = "Радость"
    );
}

enum class EmotionType {
    POSITIVE,
    NEGATIVE,
}