package com.example.moodtracker.features.login.data.datastore

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import com.example.moodtracker.core.ApplicationDataViper
import com.example.moodtracker.features.login.domain.UserProfileModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.withContext

class AuthLocalDataSourceImpl(
    private val dataStore: DataStore<Preferences>,
    private val scope: CoroutineScope,
    private val applicationDataViper: ApplicationDataViper,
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
            applicationDataViper.wipeApplicationData()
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

    override fun observeAuthState(): StateFlow<AuthState> = dataStore.data.map {
        if (it[UserDataKeys.ID] == null) {
            return@map AuthState.Unauthorized
        } else {
            return@map AuthState.Authorized
        }
    }.stateIn(
        scope = scope,
        started = SharingStarted.Lazily,
        initialValue = AuthState.Loading
    )

    override suspend fun getUserProfileModelFlow(): Flow<UserProfileModel?> {
        return withContext(Dispatchers.IO) {
            dataStore.data.map { pref ->
                val id = pref[UserDataKeys.ID] ?: return@map null
                return@map UserProfileModel(
                    id = id,
                    name = pref[UserDataKeys.NAME],
                    city = pref[UserDataKeys.CITY],
                    birthDate = pref[UserDataKeys.BIRTH_DATE],
                )
            }
        }
    }
}
