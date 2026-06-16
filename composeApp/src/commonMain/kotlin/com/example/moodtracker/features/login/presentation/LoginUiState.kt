package com.example.moodtracker.features.login.presentation

import com.example.moodtracker.ui.components.dropDownTextField.MoodTrackerDropDownTextOption
import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import kotlin.time.Clock

data class LoginUiState(
    val name: String = "",
    val birthDate: String? = null,
    val city: String = "",
    val citiesOptions: List<MoodTrackerDropDownTextOption> = emptyList(),    val isNameError: Boolean = false,
    val isBirthDateError: Boolean = false,
    val isCityError: Boolean = false,
    val currentDateTime: LocalDateTime =
        Clock.System.now().toLocalDateTime(TimeZone.currentSystemDefault()),
    val visibleState: VisibleState = VisibleState.Idle,
) {
    enum class VisibleState {
        Idle,
        DatePickerDialog,
    }
}
