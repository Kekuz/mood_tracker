package com.example.moodtracker.features.profile.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "profile")
data class ProfileDbModel(
    @PrimaryKey val id: String,
    val name: String,
    val surname: String,
)
