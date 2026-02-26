package com.example.moodtracker.features.main.di

import com.example.moodtracker.core.AppDatabase
import com.example.moodtracker.core.SecretConfig
import com.example.moodtracker.features.main.data.WeatherRepositoryImpl
import com.example.moodtracker.features.main.data.local.WeatherDao
import com.example.moodtracker.features.main.data.local.WeatherDataLocalDataSourceImpl
import com.example.moodtracker.features.main.data.network.WeatherNetworkRepositoryImpl
import com.example.moodtracker.features.main.domain.WeatherDataLocalDataSource
import com.example.moodtracker.features.main.domain.WeatherNetworkRepository
import com.example.moodtracker.features.main.domain.WeatherRepository
import com.example.moodtracker.features.main.presentation.MainViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val mainModule = module {
    viewModelOf(::MainViewModel)
    factory<WeatherDao> { get<AppDatabase>().weatherDao() }
    factory<WeatherNetworkRepository> {
        WeatherNetworkRepositoryImpl(
            get(),
            SecretConfig.WEATHER_API_KEY,
        )
    }
    factory<WeatherDataLocalDataSource> { WeatherDataLocalDataSourceImpl(get()) }
    factory<WeatherRepository> { WeatherRepositoryImpl(get(), get()) }
}
