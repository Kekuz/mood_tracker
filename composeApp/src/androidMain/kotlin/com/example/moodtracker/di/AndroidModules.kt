package com.example.moodtracker.di

import android.app.Application
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import com.example.moodtracker.core.AppDatabase
import com.example.moodtracker.core.datastore.MoodTrackerDataStoreFactory
import com.example.moodtracker.core.getDatabaseBuilder
import com.example.moodtracker.core.getRoomDatabase
import org.koin.core.module.Module
import org.koin.dsl.module

fun androidPlatformModule(app: Application): Module = module {
    single<AppDatabase> {
        val builder = getDatabaseBuilder(app)
        getRoomDatabase(builder)
    }

    single<DataStore<Preferences>> {
        MoodTrackerDataStoreFactory.createDataStore { type ->
            app.filesDir.resolve(type).absolutePath
        }
    }
}
