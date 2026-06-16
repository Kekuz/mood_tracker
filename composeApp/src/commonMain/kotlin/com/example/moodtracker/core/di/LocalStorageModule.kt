package com.example.moodtracker.core.di

import com.example.moodtracker.core.AppDatabase
import org.koin.dsl.module

val localStorageModule = module {
    single { get<AppDatabase>().profileDao() }
}
