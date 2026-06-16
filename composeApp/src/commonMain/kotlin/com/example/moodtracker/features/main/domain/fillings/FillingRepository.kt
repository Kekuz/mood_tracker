package com.example.moodtracker.features.main.domain.fillings

import kotlinx.coroutines.flow.Flow
import kotlinx.datetime.LocalDate

interface FillingRepository {
    fun getFilling(date: LocalDate): Flow<FillingModel?>
    suspend fun upsertFilling(filling: FillingModel)
    suspend fun getAndSaveAiAdviceForDate(date: LocalDate, feelings: String)
}
