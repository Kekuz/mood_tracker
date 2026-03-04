package com.example.moodtracker.features.main.data.network.filling.dto

import kotlinx.serialization.Serializable

@Serializable
data class OpenRouterRequestBodyDto(
    val model: String,
    val messages: List<OpenRouterMessageDto>,
)
