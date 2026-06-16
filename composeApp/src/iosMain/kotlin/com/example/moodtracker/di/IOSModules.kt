package com.example.moodtracker.di

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import com.example.moodtracker.core.AppDatabase
import com.example.moodtracker.core.createDataStorePath
import com.example.moodtracker.core.datastore.MoodTrackerDataStoreFactory
import com.example.moodtracker.core.getDatabaseBuilder
import com.example.moodtracker.core.getRoomDatabase
import org.koin.core.module.Module
import org.koin.dsl.module

fun iosPlatformModule(): Module = module {
    single<AppDatabase> {
        val builder = getDatabaseBuilder()
        getRoomDatabase(builder)
    }
    single<DataStore<Preferences>> {
        MoodTrackerDataStoreFactory.createDataStore { storeFileName ->
            createDataStorePath(
                storeFileName = storeFileName
            )
        }
    }
}
