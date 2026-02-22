package com.example.moodtracker

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.moodtracker.features.home.navigation.Home
import com.example.moodtracker.features.home.navigation.homeScreen
import com.example.moodtracker.features.login.navigation.LoginScreen
import com.example.moodtracker.features.login.navigation.loginScreen
import com.example.moodtracker.ui.theme.MoodTrackerTheme
import kotlin.uuid.ExperimentalUuidApi

@OptIn(ExperimentalUuidApi::class)
@Composable
fun App() {
    val navController = rememberNavController()

    MoodTrackerTheme {
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .statusBarsPadding(),
        ) {
            val currentBackStackEntry by navController.currentBackStackEntryAsState()
            val currentRoute = currentBackStackEntry?.destination?.route

            val needNavPadding = currentRoute != Home::class.qualifiedName

            NavHost(
                navController = navController,
                startDestination = LoginScreen,
                modifier = if (needNavPadding) {
                    Modifier.navigationBarsPadding()
                } else {
                    Modifier
                }
            ) {
                // login screen
                loginScreen(navController)

                // Main screen with bottom nav graph
                homeScreen(navController)
            }
        }
    }
}
