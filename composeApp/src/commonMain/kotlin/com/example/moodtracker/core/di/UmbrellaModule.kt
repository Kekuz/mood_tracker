package com.example.moodtracker.core.di

import org.koin.dsl.module

val umbrellaModule = module {
    includes(
        commonModule,
        localStorageModule,
        networkModule
    )
}
