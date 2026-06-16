package com.example.moodtracker.features.login.navigation

import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavOptions
import androidx.navigation.compose.composable
import com.example.moodtracker.features.home.navigation.navigateToHomeScreen
import com.example.moodtracker.features.login.presentation.LoginScreen
import com.example.moodtracker.features.login.presentation.LoginViewModel
import kotlinx.serialization.Serializable
import org.koin.compose.viewmodel.koinViewModel

@Serializable
object LoginScreen

fun NavController.navigateToLoginScreen(navOptions: NavOptions? = null) =
    navigate(LoginScreen, navOptions)

fun NavGraphBuilder.loginScreen(navController: NavController) {
    composable<LoginScreen> {
        val viewModel = koinViewModel<LoginViewModel>()
        val uiState = viewModel.uiState.collectAsStateWithLifecycle()

        LoginScreen(
            uiState = uiState,
            onLoginClick = {
                viewModel.onLoginClick(navController::navigateToHomeScreen)
            },
            onNameValueChange = viewModel::onNameValueChange,
            onDateValueChange = viewModel::onBirthDateValueChange,
            showDatePickerDialog = viewModel::showDatePickDialog,
            resetState = viewModel::resetState,
            onChangeCityClick = viewModel::onCityChange,
        )
    }
}
