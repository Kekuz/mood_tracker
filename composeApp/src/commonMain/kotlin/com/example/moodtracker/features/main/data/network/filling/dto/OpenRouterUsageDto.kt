package com.example.moodtracker.features.main.data.network.filling.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
class OpenRouterUsageDto(
    @SerialName("prompt_tokens")
    val promptTokens: Int,
    @SerialName("completion_tokens")
    val completionTokens: Int,
    @SerialName("total_tokens")
    val totalTokens: Int
)
