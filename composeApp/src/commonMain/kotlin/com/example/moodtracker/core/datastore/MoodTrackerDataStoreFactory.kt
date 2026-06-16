package com.example.moodtracker.core.datastore

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences

object MoodTrackerDataStoreFactory {
    fun createDataStore(
        platformPath: (type: String) -> String,
    ): DataStore<Preferences> {
        return createCommonDataStore(
            producePath = { platformPath(AUTH_DATA_STORE_NAME) }
        )
    }
}
