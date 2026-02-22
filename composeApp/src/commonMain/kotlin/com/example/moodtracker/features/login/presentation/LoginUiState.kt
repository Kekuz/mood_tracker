package com.example.moodtracker.features.login.presentation

data class LoginUiState(
    val name: String = "",
    val birthDate: Long? = null,
    val city: String = "",
    val visibleState : VisibleState = VisibleState.Idle,
){
    enum class VisibleState {
        Idle,
        DatePickerDialog,
    }
}
