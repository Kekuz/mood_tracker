package com.example.moodtracker.features.login.domain

interface UserRepository {
    suspend fun saveUser(user: UserProfileModel)
    suspend fun getUser(): UserProfileModel?
}