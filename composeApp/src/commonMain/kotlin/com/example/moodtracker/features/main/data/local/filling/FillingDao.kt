package com.example.moodtracker.features.main.data.local.filling

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow
import kotlinx.datetime.LocalDate

@Dao
interface FillingDao {
    @Upsert
    suspend fun saveFilling(model: FillingDbModel)

    @Query("SELECT * FROM filling WHERE date = :date")
    fun getFilling(date: LocalDate): Flow<FillingDbModel?>

    @Query(
        """
        UPDATE filling
            SET aiAdvice = :advice
            WHERE date = :date
    """
    )
    suspend fun saveAiAdviceForDate(advice: String, date: LocalDate)
}
