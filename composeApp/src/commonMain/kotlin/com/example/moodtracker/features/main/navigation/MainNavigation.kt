package com.example.moodtracker.features.main.navigation

import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavOptions
import androidx.navigation.compose.composable
import com.example.moodtracker.features.main.presentation.MainScreen
import com.example.moodtracker.features.main.presentation.MainViewModel
import kotlinx.serialization.Serializable
import org.koin.compose.viewmodel.koinViewModel

@Serializable
object MainScreen

fun NavController.navigateToMainScreen(navOptions: NavOptions? = null) =
    navigate(MainScreen, navOptions)

fun NavGraphBuilder.mainScreen(navController: NavController) {
    composable<MainScreen> {
        val viewModel = koinViewModel<MainViewModel>()
        val uiState = viewModel.uiState.collectAsStateWithLifecycle()

        MainScreen(
            uiState = uiState,
            onCurrentDateClick = viewModel::onCurrentDateClick,
            onTodayEmotionChooseClick = viewModel::onTodayEmotionChooseClick,
            onFillingValueChange = viewModel::onFillingValueChange,
            onSaveEmotionsClick = viewModel::onSaveEmotionsClick,
            onAiAnswerAnimationEnded = viewModel::onAiAnswerAnimationEnded
        )
    }
}
