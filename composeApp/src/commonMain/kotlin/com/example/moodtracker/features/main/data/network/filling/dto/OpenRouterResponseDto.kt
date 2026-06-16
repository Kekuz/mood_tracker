package com.example.moodtracker.features.main.data.network.filling.dto

import kotlinx.serialization.Serializable

@Serializable
data class OpenRouterResponseDto(
    val id: String,
    val model: String,
    val choices: List<OpenRouterResponseChoice>,
    val usage: OpenRouterUsageDto,
) {
}

fun OpenRouterResponseDto.toAnswer() =
    choices.firstOrNull()?.message?.content
