package com.example.moodtracker.features.main.domain.emotion

enum class Emotion(val type: EmotionType){
    ANGER(EmotionType.NEGATIVE),
    ANXIETY(EmotionType.NEGATIVE),
    SADNESS(EmotionType.NEGATIVE),
    NEUTRAL(EmotionType.POSITIVE),
    HAPPINESS(EmotionType.POSITIVE),
}

enum class EmotionType{
    POSITIVE,
    NEGATIVE,
}