package com.example.moodtracker.features.graphics.navigation

import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavOptions
import androidx.navigation.compose.composable
import com.example.moodtracker.features.graphics.presentation.GraphicsScreen
import com.example.moodtracker.features.graphics.presentation.GraphicsViewModel
import kotlinx.serialization.Serializable
import org.koin.compose.viewmodel.koinViewModel

@Serializable
object GraphicsScreen

fun NavController.navigateToGraphicsScreen(navOptions: NavOptions? = null) =
    navigate(GraphicsScreen, navOptions)

fun NavGraphBuilder.graphicsScreen(navController: NavController) {
    composable<GraphicsScreen> {
        val viewModel = koinViewModel<GraphicsViewModel>()
        val uiState = viewModel.uiState.collectAsStateWithLifecycle()

        GraphicsScreen(
            uiState = uiState
        )
    }
}
