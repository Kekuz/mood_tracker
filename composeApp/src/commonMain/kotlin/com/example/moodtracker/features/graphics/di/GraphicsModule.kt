package com.example.moodtracker.features.graphics.di

import com.example.moodtracker.features.graphics.presentation.GraphicsViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val graphicsModule = module {
    viewModelOf(::GraphicsViewModel)
}
