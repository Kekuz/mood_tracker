package com.example.moodtracker.features

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert

@Dao
interface ProfileDao {
    @Upsert
    suspend fun saveProfile(profileDbModel: ProfileDbModel)

    @Query("select * from profile")
    suspend fun getProfile(): ProfileDbModel?
}