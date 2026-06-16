package com.example.moodtracker.features.home.navigation

import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.example.moodtracker.features.home.presentation.HomeScreen
import com.example.moodtracker.features.home.presentation.HomeViewModel
import kotlinx.serialization.Serializable
import org.koin.compose.viewmodel.koinViewModel

@Serializable
object HomeScreen

fun NavGraphBuilder.homeScreen(
    fullScreenNavController: NavController,
) {
    composable<HomeScreen> {
        val viewModel = koinViewModel<HomeViewModel>()
        val uiState = viewModel.uiState.collectAsStateWithLifecycle()
        HomeScreen(
            fullScreenNavController = fullScreenNavController,
            uiState = uiState,
        )
    }
}

fun NavController.navigateToHomeScreen() {
    navigate(HomeScreen) {
        popUpTo(this@navigateToHomeScreen.graph.id) {
            inclusive = true
        }
        launchSingleTop = true
    }
}

fun NavController.navigateToNavItem(route: String) {
    navigate(route) {
        popUpTo(graph.findStartDestination().id) {
            saveState = true
        }
        launchSingleTop = true
        restoreState = true
    }
}
