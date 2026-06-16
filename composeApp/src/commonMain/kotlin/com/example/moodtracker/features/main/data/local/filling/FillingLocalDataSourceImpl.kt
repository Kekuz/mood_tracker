package com.example.moodtracker.features.main.data.local.filling

import com.example.moodtracker.features.main.domain.fillings.FillingLocalDataSource
import com.example.moodtracker.features.main.domain.fillings.FillingModel
import com.example.moodtracker.features.main.domain.fillings.toFillingDbModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.datetime.LocalDate

class FillingLocalDataSourceImpl(
    private val dao: FillingDao,
) : FillingLocalDataSource {
    override suspend fun upsertFilling(model: FillingModel) {
        dao.saveFilling(model.toFillingDbModel())
    }

    override fun getFilling(date: LocalDate): Flow<FillingModel?> =
        dao.getFilling(date).map { it?.toFillingModel() }

    override suspend fun saveAiAdviceForDate(advice: String, date: LocalDate) =
        dao.saveAiAdviceForDate(advice, date)
}
