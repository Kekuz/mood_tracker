package com.example.moodtracker.features.main.domain.emotion

enum class Emotion(val type: EmotionType, fullName: String) {
    ANGER(EmotionType.NEGATIVE, "Злость"),
    ANXIETY(EmotionType.NEGATIVE, "Тревога"),
    SADNESS(EmotionType.NEGATIVE, "Грусть"),
    NEUTRAL(EmotionType.POSITIVE, "Нейтральное"),
    HAPPINESS(EmotionType.POSITIVE, "Радость");
}

enum class EmotionType {
    POSITIVE,
    NEGATIVE,
}