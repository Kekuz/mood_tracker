package com.example.moodtracker.core

import io.ktor.client.HttpClient
import io.ktor.client.engine.okhttp.OkHttp
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logging
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import okhttp3.logging.HttpLoggingInterceptor
import java.time.Duration

actual fun createPlatformHttpClient(): HttpClient {
    return HttpClient(OkHttp) {
        install(ContentNegotiation) {
            json(
                Json {
                    prettyPrint = true
                    isLenient = true
                    ignoreUnknownKeys = true
                }
            )
        }

        install(Logging) {
            level = LogLevel.INFO
        }

        engine {
            config {
                addInterceptor(
                    HttpLoggingInterceptor().apply {
                        level = HttpLoggingInterceptor.Level.BODY
                    }
                )

                connectTimeout(Duration.ofSeconds(ApiConfig.Timeouts.CONNECT_TIMEOUT))
                readTimeout(Duration.ofSeconds(ApiConfig.Timeouts.READ_TIMEOUT))
                writeTimeout(Duration.ofSeconds(ApiConfig.Timeouts.WRITE_TIMEOUT))
            }
        }
    }
}
