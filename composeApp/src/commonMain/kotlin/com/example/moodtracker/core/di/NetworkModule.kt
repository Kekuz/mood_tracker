package com.example.moodtracker.core.di

import com.example.moodtracker.core.createPlatformHttpClient
import io.ktor.client.HttpClient
import org.koin.dsl.module

val networkModule = module {
    single<HttpClient> { createPlatformHttpClient() }
}
