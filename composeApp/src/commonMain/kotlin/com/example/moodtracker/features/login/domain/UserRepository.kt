package com.example.moodtracker.features.login.domain

import kotlinx.coroutines.flow.Flow

interface UserRepository {
    suspend fun changeUserBirthDate(birthDate: String)
    suspend fun changeUserName(name: String)
    suspend fun changeUserCity(city: String)
    suspend fun saveUser(user: UserProfileModel)
    suspend fun getUser(): UserProfileModel?
    suspend fun getUserFlow(): Flow<UserProfileModel?>
    suspend fun clearAllData()
}