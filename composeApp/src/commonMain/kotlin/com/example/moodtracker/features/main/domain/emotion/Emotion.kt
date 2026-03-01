package com.example.moodtracker.features.main.domain.emotion

enum class Emotion(val type: EmotionType, val id: Int) {
    ANGER(EmotionType.NEGATIVE, 1),
    ANXIETY(EmotionType.NEGATIVE, 2),
    SADNESS(EmotionType.NEGATIVE, 3),
    NEUTRAL(EmotionType.POSITIVE, 4),
    HAPPINESS(EmotionType.POSITIVE, 5);

    companion object {
        fun Int.fromId(): Emotion? =
            entries.firstOrNull { it.id == this }
    }
}

enum class EmotionType {
    POSITIVE,
    NEGATIVE,
}