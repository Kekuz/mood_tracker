package com.example.moodtracker.features.main.presentation

import com.example.moodtracker.core.getToday
import com.example.moodtracker.features.login.domain.UserProfileModel
import com.example.moodtracker.features.main.domain.emotion.Emotion
import com.example.moodtracker.features.main.presentation.models.WeatherUiModel
import kotlinx.datetime.LocalDate

data class MainUiState(
    val user: UserProfileModel? = null,
    val weatherUiModel: WeatherUiModel = WeatherUiModel(),
    val today: LocalDate = getToday(),
    val emotionDateRelations: Map<LocalDate, Emotion> = emptyMap(),
    val visibleState: VisibleState = VisibleState.Loading,
    val fillingsTextFieldValue: String = "",
    val aiAdvice: String? = null,
    val isAiAdviceLoading: Boolean = false,
    val animateAiAdvice: Boolean = false,
    val chosenEmotion: Emotion? = null,
    val isWeatherLoading: Boolean = true,
    val isFillingsTextFieldValueEnabled: Boolean = true,
) {
    enum class VisibleState {
        Idle,
        Loading,
    }
}
