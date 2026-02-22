package com.example.moodtracker.features.main.presentation

import com.example.moodtracker.features.login.domain.UserProfileModel

data class MainUiState(
    val user: UserProfileModel? = null,
)
