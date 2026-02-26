package com.example.moodtracker.core


object ApiConfig {
    val baseUrl = "https://api.openweathermap.org/data/2.5/weather"
    object Timeouts {
        const val CONNECT_TIMEOUT = 15_000L
        const val READ_TIMEOUT = 15_000L
        const val WRITE_TIMEOUT = 15_000L
    }

    object Headers {
        const val CONTENT_TYPE = "Content-Type"
        const val APPLICATION_JSON = "application/json"
        const val AUTHORIZATION = "Authorization"
    }
}
