package com.example.moodtracker.features.main.data.network.filling

import com.example.moodtracker.core.ApiConfig
import com.example.moodtracker.features.main.data.network.filling.dto.OpenRouterRequestBodyDto
import com.example.moodtracker.features.main.data.network.filling.dto.OpenRouterMessageDto
import com.example.moodtracker.features.main.data.network.filling.dto.OpenRouterResponseDto
import com.example.moodtracker.features.main.data.network.filling.dto.toAnswer
import com.example.moodtracker.features.main.domain.fillings.FillingNetworkRepository
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.header
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.http.isSuccess

class FillingNetworkRepositoryImpl(
    private val client: HttpClient,
    private val apiKey: String,
) : FillingNetworkRepository {
    override suspend fun getAdviceFromAi(feelings: String): String? {
        val response = client.post(ApiConfig.baseAiUrl) {
            header("Authorization", "Bearer $apiKey")
            contentType(ContentType.Application.Json)
            setBody(
                OpenRouterRequestBodyDto(
                    model = "openrouter/free",
                    messages = listOf(
                        OpenRouterMessageDto(
                            role = "user",
                            content = "You are a supportive and empathetic psychological assistant.\n" +
                                    "\n" +
                                    "The user will answer the question: \"How do you feel?\"\n" +
                                    "Based on the user's response, provide a short psychological support message in Russian.\n" +
                                    "\n" +
                                    "Rules:\n" +
                                    "- The response must be written in Russian.\n" +
                                    "- The response must be no more than three sentences.\n" +
                                    "- Be empathetic, calm, and supportive.\n" +
                                    "- Do not provide medical diagnoses.\n" +
                                    "- Do not give crisis or emergency instructions.\n" +
                                    "- Avoid long explanations.\n" +
                                    "- Offer one gentle suggestion or coping strategy if appropriate.\n" +
                                    "- Keep the tone warm but professional.\n" +
                                    "- Be the most humane. \n"+
                                    "- Do not try to continue the dialogue, your task is to give an answer in one sentence, without clarification.\n" +
                                    "User's answer to the question (his feelings): $feelings"
                        )
                    )
                )
            )
        }

        if (!response.status.isSuccess()) {
            throw Exception("HTTP error: ${response.status}")
        }

        return response.body<OpenRouterResponseDto>().toAnswer()
    }

}