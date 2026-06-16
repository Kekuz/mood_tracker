package com.example.moodtracker.features.main.data.local.weather

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

@Dao
interface WeatherDao {
    @Upsert
    suspend fun saveWeather(model: WeatherDbModel)

    @Query("SELECT * FROM weather WHERE date = :date")
    fun getWeather(date: String): Flow<WeatherDbModel?>

    @Upsert
    suspend fun upsertWeather(weather: List<WeatherDbModel>)
}
