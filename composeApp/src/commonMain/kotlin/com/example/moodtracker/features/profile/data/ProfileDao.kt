package com.example.moodtracker.features.profile.data

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert

@Dao
interface ProfileDao {
    @Upsert
    suspend fun saveProfile(profileDbModel: ProfileDbModel)

    @Query("select * from profile where id = :id")
    suspend fun getProfile(id: String): ProfileDbModel?
}