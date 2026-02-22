package com.example.moodtracker.features.login.data.datastore

import androidx.datastore.preferences.core.Preferences
import com.example.moodtracker.features.login.domain.UserProfileModel

interface AuthLocalDataSource {
    suspend fun <T> saveData(data: T, key: Preferences.Key<T>)

    suspend fun getData(key: Preferences.Key<String>): String?

    suspend fun saveUserProfile(user: UserProfileModel)

    suspend fun clearAllData()

    suspend fun getUserProfileModel(): UserProfileModel?
}
