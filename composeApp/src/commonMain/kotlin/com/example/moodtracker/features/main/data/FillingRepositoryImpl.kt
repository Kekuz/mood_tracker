package com.example.moodtracker.features.main.data

import co.touchlab.kermit.Logger
import com.example.moodtracker.features.main.domain.fillings.FillingLocalDataSource
import com.example.moodtracker.features.main.domain.fillings.FillingModel
import com.example.moodtracker.features.main.domain.fillings.FillingNetworkRepository
import com.example.moodtracker.features.main.domain.fillings.FillingRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import kotlinx.datetime.LocalDate

class FillingRepositoryImpl(
    private val localDataSource: FillingLocalDataSource,
    private val fillingNetworkRepository: FillingNetworkRepository,
) : FillingRepository {
    override fun getFilling(date: LocalDate): Flow<FillingModel?> =
        localDataSource.getFilling(date)


    override suspend fun upsertFilling(filling: FillingModel) {
        localDataSource.upsertFilling(filling)
    }

    override suspend fun getAndSaveAiAdviceForDate(date: LocalDate, feelings: String) {
        withContext(Dispatchers.IO) {
            try {
                val advice = fillingNetworkRepository.getAdviceFromAi(
                    feelings = feelings
                )
                advice?.let {
                    localDataSource.saveAiAdviceForDate(advice, date)
                }
            } catch (e: Exception) {
                Logger.e(e) { "Network error ${e.message}" }
            }
        }
    }
}