package com.example.moodtracker.features.graphics.di

import com.example.moodtracker.features.graphics.data.GraphicsRepositoryImpl
import com.example.moodtracker.features.graphics.domain.GraphicsRepository
import com.example.moodtracker.features.graphics.presentation.GraphicsViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val graphicsModule = module {
    viewModelOf(::GraphicsViewModel)
    factory<GraphicsRepository> {
        GraphicsRepositoryImpl(
            get(),
        )
    }
}
