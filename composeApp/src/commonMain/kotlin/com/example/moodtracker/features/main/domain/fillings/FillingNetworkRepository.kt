package com.example.moodtracker.features.main.domain.fillings

interface FillingNetworkRepository {
    suspend fun getAdviceFromAi(feelings: String): String?
}