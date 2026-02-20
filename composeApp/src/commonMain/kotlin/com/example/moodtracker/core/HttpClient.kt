package com.example.moodtracker.core

import io.ktor.client.HttpClient

expect fun createPlatformHttpClient(): HttpClient
