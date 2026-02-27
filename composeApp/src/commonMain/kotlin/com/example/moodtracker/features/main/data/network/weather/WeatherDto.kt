package com.example.moodtracker.features.main.data.network.weather

import kotlinx.serialization.Serializable

@Serializable
data class WeatherDto(
    val id: Int?,
    val main: String?,
    val description: String?,
    val icon: String?,
)
