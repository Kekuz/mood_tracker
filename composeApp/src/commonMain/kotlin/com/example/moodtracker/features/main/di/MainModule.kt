package com.example.moodtracker.features.main.di

import com.example.moodtracker.core.AppDatabase
import com.example.moodtracker.core.SecretConfig
import com.example.moodtracker.features.main.data.EmotionRepositoryImpl
import com.example.moodtracker.features.main.data.FillingRepositoryImpl
import com.example.moodtracker.features.main.data.WeatherRepositoryImpl
import com.example.moodtracker.features.main.data.local.emotion.EmotionDao
import com.example.moodtracker.features.main.data.local.emotion.EmotionLocalDataSourceImpl
import com.example.moodtracker.features.main.data.local.filling.FillingDao
import com.example.moodtracker.features.main.data.local.filling.FillingLocalDataSourceImpl
import com.example.moodtracker.features.main.data.local.weather.WeatherDao
import com.example.moodtracker.features.main.data.local.weather.WeatherLocalDataSourceImpl
import com.example.moodtracker.features.main.data.network.filling.FillingNetworkRepositoryImpl
import com.example.moodtracker.features.main.data.network.weather.WeatherNetworkRepositoryImpl
import com.example.moodtracker.features.main.domain.emotion.EmotionLocalDataSource
import com.example.moodtracker.features.main.domain.emotion.EmotionRepository
import com.example.moodtracker.features.main.domain.fillings.FillingLocalDataSource
import com.example.moodtracker.features.main.domain.fillings.FillingNetworkRepository
import com.example.moodtracker.features.main.domain.fillings.FillingRepository
import com.example.moodtracker.features.main.domain.weather.WeatherLocalDataSource
import com.example.moodtracker.features.main.domain.weather.WeatherNetworkRepository
import com.example.moodtracker.features.main.domain.weather.WeatherRepository
import com.example.moodtracker.features.main.presentation.MainViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val mainModule = module {
    viewModelOf(::MainViewModel)
    factory<WeatherDao> { get<AppDatabase>().weatherDao() }
    factory<EmotionDao> { get<AppDatabase>().emotionDao() }
    factory<FillingDao> { get<AppDatabase>().fillingDao() }

    factory<WeatherNetworkRepository> {
        WeatherNetworkRepositoryImpl(
            get(),
            SecretConfig.WEATHER_API_KEY,
        )
    }
    factory<FillingNetworkRepository> {
        FillingNetworkRepositoryImpl(
            get(),
            SecretConfig.OPEN_ROUTER_API_KEY,
        )
    }

    factory<WeatherLocalDataSource> { WeatherLocalDataSourceImpl(get()) }
    factory<EmotionLocalDataSource> { EmotionLocalDataSourceImpl(get()) }
    factory<FillingLocalDataSource> { FillingLocalDataSourceImpl(get()) }

    factory<EmotionRepository> { EmotionRepositoryImpl(get()) }
    factory<WeatherRepository> { WeatherRepositoryImpl(get(), get()) }
    factory<FillingRepository> { FillingRepositoryImpl(get(), get()) }
}
