package com.example.moodtracker.features.login.data

import com.example.moodtracker.features.login.data.datastore.AuthLocalDataSource
import com.example.moodtracker.features.login.data.datastore.UserDataKeys
import com.example.moodtracker.features.login.domain.UserProfileModel
import com.example.moodtracker.features.login.domain.UserRepository
import kotlinx.coroutines.flow.Flow

class UserRepositoryImpl(
    private val dataSource: AuthLocalDataSource,
) : UserRepository {
    override suspend fun changeUserBirthDate(birthDate: String) {
        dataSource.saveData(birthDate, UserDataKeys.BIRTH_DATE)
    }

    override suspend fun changeUserName(name: String) {
        dataSource.saveData(name, UserDataKeys.NAME)
    }

    override suspend fun changeUserCity(city: String) {
        dataSource.saveData(city, UserDataKeys.CITY)
    }

    override suspend fun saveUser(user: UserProfileModel) {
        dataSource.saveUserProfile(user)
    }

    override suspend fun getUser(): UserProfileModel? {
        return dataSource.getUserProfileModel()
    }

    override suspend fun getUserFlow(): Flow<UserProfileModel?> {
        return dataSource.getUserProfileModelFlow()
    }

    override suspend fun clearAllData() {
        dataSource.clearAllData()
    }
}