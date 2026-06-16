package com.example.moodtracker.features.login.di

import com.example.moodtracker.features.login.data.UserRepositoryImpl
import com.example.moodtracker.features.login.data.datastore.AuthLocalDataSource
import com.example.moodtracker.features.login.data.datastore.AuthLocalDataSourceImpl
import com.example.moodtracker.features.login.domain.UserRepository
import com.example.moodtracker.features.login.presentation.LoginViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val loginModule = module {
    viewModelOf(::LoginViewModel)
    factory<AuthLocalDataSource> {
        AuthLocalDataSourceImpl(
            dataStore = get(),
            scope = get(),
            applicationDataViper = get()
        )
    }

    factory<UserRepository> {
        UserRepositoryImpl(dataSource = get())
    }
}
