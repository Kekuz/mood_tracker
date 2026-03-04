package com.example.moodtracker.features.main.data

import com.example.moodtracker.features.main.domain.fillings.FillingLocalDataSource
import com.example.moodtracker.features.main.domain.fillings.FillingModel
import com.example.moodtracker.features.main.domain.fillings.FillingRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.datetime.LocalDate

class FillingRepositoryImpl(
    private val localDataSource: FillingLocalDataSource,
) : FillingRepository {
    override fun getFilling(date: LocalDate): Flow<FillingModel?> =
        localDataSource.getFilling(date)


    override suspend fun upsertFilling(filling: FillingModel) {
        localDataSource.upsertFilling(filling)
    }

    override fun saveAiAdviceForDate(date: LocalDate) {
        // TODO получить совет из сети
        val advice = ""/*getFromNetwork*/
        localDataSource.saveAiAdviceForDate(advice, date)
    }
}