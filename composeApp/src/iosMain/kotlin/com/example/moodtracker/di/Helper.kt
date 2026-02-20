package com.example.moodtracker.di

import com.example.moodtracker.core.di.umbrellaModule
import org.koin.core.context.startKoin

fun initKoin() {
    startKoin {
        modules(
            umbrellaModule,
            iosPlatformModule()
        )
    }
}
