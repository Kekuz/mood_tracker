package com.example.moodtracker.features.login.domain

data class UserProfileModel(
    val id: String,
    val name: String?,
    val city: String?,
    val birthDate: String?,
)
