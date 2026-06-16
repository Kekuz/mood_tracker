package com.example.moodtracker.features.login.data.datastore

sealed interface AuthState {
    object Loading : AuthState
    object Authorized : AuthState
    object Unauthorized : AuthState
}
