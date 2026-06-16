package com.example.moodtracker.features.main.domain.fillings

import kotlinx.coroutines.flow.Flow
import kotlinx.datetime.LocalDate

interface FillingLocalDataSource {
    suspend fun upsertFilling(model: FillingModel)
    fun getFilling(date: LocalDate): Flow<FillingModel?>
    suspend fun saveAiAdviceForDate(advice: String, date: LocalDate)
}
