package com.example.moodtracker

import android.app.Application
import com.example.moodtracker.core.di.umbrellaModule
import com.example.moodtracker.di.androidPlatformModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class MoodTrackerApp : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@MoodTrackerApp)
            modules(
                umbrellaModule,
                androidPlatformModule(this@MoodTrackerApp)
            )
        }
    }
}
