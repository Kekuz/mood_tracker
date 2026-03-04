package com.example.moodtracker.features.main.data.network.filling.dto

import kotlinx.serialization.Serializable

@Serializable
data class OpenRouterMessageDto(
    val role: String,
    val content: String,
)