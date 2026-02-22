package com.example.moodtracker.features.login.data

import com.example.moodtracker.features.login.data.datastore.AuthLocalDataSource
import com.example.moodtracker.features.login.domain.UserProfileModel
import com.example.moodtracker.features.login.domain.UserRepository

class UserRepositoryImpl(
    private val dataSource: AuthLocalDataSource,
) : UserRepository {
    override suspend fun saveUser(user: UserProfileModel) {
        dataSource.saveUserProfile(user)
    }

    override suspend fun getUser(): UserProfileModel? {
        return dataSource.getUserProfileModel()
    }
}