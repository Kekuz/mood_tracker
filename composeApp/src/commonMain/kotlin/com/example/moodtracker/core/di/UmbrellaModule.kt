package com.example.moodtracker.core.di

import com.example.moodtracker.features.graphics.di.graphicsModule
import com.example.moodtracker.features.home.di.homeModule
import com.example.moodtracker.features.login.di.loginModule
import com.example.moodtracker.features.main.di.mainModule
import com.example.moodtracker.features.profile.di.profileModule
import org.koin.dsl.module

val umbrellaModule = module {
    includes(
        commonModule,
        localStorageModule,
        networkModule,
        loginModule,
        mainModule,
        homeModule,
        profileModule,
        graphicsModule,
    )
}
