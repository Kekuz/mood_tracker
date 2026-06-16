package com.example.moodtracker.features.home.presentation

import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.moodtracker.features.graphics.navigation.graphicsScreen
import com.example.moodtracker.features.main.navigation.MainScreen
import com.example.moodtracker.features.main.navigation.mainScreen
import com.example.moodtracker.features.profile.navigation.profileScreen
import com.example.moodtracker.ui.components.bottomNavBar.BottomNavItems
import com.example.moodtracker.ui.components.bottomNavBar.MoodTrackerNavBar

@Composable
fun HomeScreen(
    fullScreenNavController: NavController,
    uiState: State<HomeUiState>,
) {
    val bottomBarController = rememberNavController()
    Scaffold(
        bottomBar = {
            MoodTrackerNavBar(
                navController = bottomBarController
            )
        },
        contentWindowInsets = WindowInsets.navigationBars
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .padding(paddingValues)
        ) {
            NavHost(
                navController = bottomBarController,
                startDestination = MainScreen,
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
                mainScreen(fullScreenNavController)
                profileScreen(fullScreenNavController)
                graphicsScreen(fullScreenNavController)
            }
        }
    }
}

@Preview()
@Composable
fun Preview() {
    MaterialTheme {
        val navController = rememberNavController()
        HomeScreen(
            fullScreenNavController = navController,
            uiState = mutableStateOf(HomeUiState())
        )
    }
}
