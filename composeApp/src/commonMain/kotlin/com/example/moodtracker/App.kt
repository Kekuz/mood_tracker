package com.example.moodtracker

import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.moodtracker.features.home.navigation.HomeScreen
import com.example.moodtracker.features.home.navigation.homeScreen
import com.example.moodtracker.features.login.data.datastore.AuthLocalDataSource
import com.example.moodtracker.features.login.data.datastore.AuthState
import com.example.moodtracker.features.login.navigation.LoginScreen
import com.example.moodtracker.features.login.navigation.loginScreen
import com.example.moodtracker.ui.theme.MoodTrackerTheme
import kotlinx.serialization.Serializable
import org.koin.compose.koinInject
import kotlin.uuid.ExperimentalUuidApi

@OptIn(ExperimentalUuidApi::class)
@Composable
fun App() {
    val navController = rememberNavController()

    val authLocalDataSource = koinInject<AuthLocalDataSource>()
    val authState by authLocalDataSource.observeAuthState().collectAsStateWithLifecycle()

    MoodTrackerTheme {
        Surface(
            modifier = Modifier
                .fillMaxSize()
        ) {
            val startDestination = remember(authState) {
                when (authState) {
                    AuthState.Authorized -> HomeScreen
                    AuthState.Unauthorized -> LoginScreen
                    AuthState.Loading -> Loading
                }
            }
            NavHost(
                navController = navController,
                startDestination = startDestination,
                enterTransition = {
                    fadeIn(animationSpec = tween(0))
                },
                exitTransition = {
                    fadeOut(animationSpec = tween(0))
                },
                popEnterTransition = {
                    fadeIn(animationSpec = tween(0))
                },
                popExitTransition = {
                    fadeOut(animationSpec = tween(0))
                },
                sizeTransform = null
            ) {
                // login screen
                loginScreen(navController)

                composable<Loading> {
                    Box(
                        modifier = Modifier.fillMaxSize()
                            .background(MaterialTheme.colorScheme.background)
                    )
                }

                // Main screen with bottom nav graph
                homeScreen(navController)
            }
        }
    }
}

@Serializable
object Loading