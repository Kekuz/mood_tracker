package com.example.moodtracker.di

import com.example.moodtracker.core.AppDatabase
import com.example.moodtracker.core.getDatabaseBuilder
import com.example.moodtracker.core.getRoomDatabase
import org.koin.core.module.Module
import org.koin.dsl.module

fun iosPlatformModule(): Module = module {
    single<AppDatabase> {
        val builder = getDatabaseBuilder()
        getRoomDatabase(builder)
    }
}
