package com.example.moodtracker.features.main.di

import com.example.moodtracker.core.AppDatabase
import com.example.moodtracker.core.SecretConfig
import com.example.moodtracker.features.main.data.EmotionRepositoryImpl
import com.example.moodtracker.features.main.data.WeatherRepositoryImpl
import com.example.moodtracker.features.main.data.local.emotion.EmotionDao
import com.example.moodtracker.features.main.data.local.emotion.EmotionLocalDataSourceImpl
import com.example.moodtracker.features.main.data.local.weather.WeatherDao
import com.example.moodtracker.features.main.data.local.weather.WeatherLocalDataSourceImpl
import com.example.moodtracker.features.main.data.network.weather.WeatherNetworkRepositoryImpl
import com.example.moodtracker.features.main.domain.EmotionLocalDataSource
import com.example.moodtracker.features.main.domain.EmotionRepository
import com.example.moodtracker.features.main.domain.WeatherLocalDataSource
import com.example.moodtracker.features.main.domain.WeatherNetworkRepository
import com.example.moodtracker.features.main.domain.WeatherRepository
import com.example.moodtracker.features.main.presentation.MainViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val mainModule = module {
    viewModelOf(::MainViewModel)
    factory<WeatherDao> { get<AppDatabase>().weatherDao() }
    factory<EmotionDao> { get<AppDatabase>().emotionDao() }

    factory<WeatherNetworkRepository> {
        WeatherNetworkRepositoryImpl(
            get(),
            SecretConfig.WEATHER_API_KEY,
        )
    }

    factory<WeatherLocalDataSource> { WeatherLocalDataSourceImpl(get()) }
    factory<EmotionLocalDataSource> { EmotionLocalDataSourceImpl(get()) }

    factory<EmotionRepository> { EmotionRepositoryImpl(get()) }
    factory<WeatherRepository> { WeatherRepositoryImpl(get(), get()) }
}
