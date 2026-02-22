package com.example.moodtracker.features.login.data.datastore

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import com.example.moodtracker.features.login.domain.UserProfileModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.withContext

class AuthLocalDataSourceImpl(
    private val dataStore: DataStore<Preferences>
) : AuthLocalDataSource {
    override suspend fun <T> saveData(data: T, key: Preferences.Key<T>) {
        withContext(Dispatchers.IO) {
            dataStore.edit { authPreferences ->
                authPreferences[key] = data
            }
        }
    }

    override suspend fun getData(key: Preferences.Key<String>): String? {
        return withContext(Dispatchers.IO) {
            dataStore.data.first()[key]
        }
    }

    override suspend fun saveUserProfile(user: UserProfileModel) {
        withContext(Dispatchers.IO) {
            dataStore.edit { authPreferences ->
                authPreferences[UserDataKeys.ID] = user.id
                user.name?.let { authPreferences[UserDataKeys.NAME] = it }
                user.birthDate?.let { authPreferences[UserDataKeys.BIRTH_DATE] = it }
                user.city?.let { authPreferences[UserDataKeys.CITY] = it }
            }
        }
    }

    override suspend fun clearAllData() {
        withContext(Dispatchers.IO) {
            dataStore.edit { authPreferences ->
                authPreferences.clear()
            }
        }
    }

    override suspend fun getUserProfileModel(): UserProfileModel? {
        return withContext(Dispatchers.IO) {
            with(dataStore.data.first()) {
                val id = this[UserDataKeys.ID] ?: return@with null
                UserProfileModel(
                    id = id,
                    name = this[UserDataKeys.NAME],
                    city = this[UserDataKeys.CITY],
                    birthDate = this[UserDataKeys.BIRTH_DATE],
                )
            }
        }
    }
}
