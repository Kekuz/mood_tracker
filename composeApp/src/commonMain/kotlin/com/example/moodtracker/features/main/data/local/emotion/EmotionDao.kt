package com.example.moodtracker.features.main.data.local.emotion

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Upsert
import com.example.moodtracker.features.graphics.data.local.EmotionCountDbModel
import com.example.moodtracker.features.graphics.data.local.EmotionWithWeatherDbModel
import kotlinx.coroutines.flow.Flow
import kotlinx.datetime.LocalDate

@Dao
interface EmotionDao {
    @Upsert
    suspend fun saveEmotion(model: EmotionDbModel)

    @Query("SELECT * FROM emotion WHERE date = :date")
    fun getEmotion(date: LocalDate): Flow<EmotionDbModel?>

    @Query("SELECT * FROM emotion")
    fun getAllEmotions(): Flow<List<EmotionDbModel>>

    @Upsert
    suspend fun upsertEmotions(emotions: List<EmotionDbModel>)

    @Transaction
    @Query("SELECT * FROM emotion")
    fun getEmotionWithWeatherDbModelsFlow(): Flow<List<EmotionWithWeatherDbModel>>

    @Query(
        """
        SELECT e.emotion, COUNT(*) as count 
            FROM emotion e
            GROUP BY e.emotion
            ORDER BY count DESC
        """
    )
    fun getEmotionRatio(): Flow<List<EmotionCountDbModel>>

    @Transaction
    @Query(
        """
        SELECT * FROM emotion e
            WHERE e.date >= :dateFrom
            ORDER BY e.date ASC
        """
    )
    fun getEmotionWithWeatherDbModelsFromDateFlow(dateFrom: LocalDate): Flow<List<EmotionWithWeatherDbModel>>
}
