package com.example.moodtracker.features.profile.navigation

import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavOptions
import androidx.navigation.compose.composable
import com.example.moodtracker.features.profile.presentation.ProfileScreen
import com.example.moodtracker.features.profile.presentation.ProfileViewModel
import kotlinx.serialization.Serializable
import org.koin.compose.viewmodel.koinViewModel

@Serializable
object ProfileScreen

fun NavController.navigateToProfileScreen(navOptions: NavOptions? = null) =
    navigate(ProfileScreen, navOptions)

fun NavGraphBuilder.profileScreen(navController: NavController) {
    composable<ProfileScreen> {
        val viewModel = koinViewModel<ProfileViewModel>()
        val uiState = viewModel.uiState.collectAsStateWithLifecycle()

        ProfileScreen(
            uiState = uiState,
            onDeleteProfileClick = viewModel::logout,
            onNameValueChange = viewModel::onNameChange,
            onDateValueChange = viewModel::onBirthDateValueChange,
            onChangeCityClick = viewModel::onCityChange,
            showDatePickerDialog = viewModel::showDatePickDialog,
            resetState = viewModel::resetState,
            onConfirmNameChange = viewModel::onConfirmNameChange,
            onConfirmCityChange = viewModel::onConfirmCityChange,
            onNameFieldChangeClick = viewModel::onNameFieldChangeClick,
            onCityFieldChangeClick = viewModel::onCityFieldChangeClick,
            showConfirmDeletingProfileDialog = viewModel::showConfirmDeletingProfileDialog,
            onAddMockData = viewModel::addMockEmotionAndWeather
        )
    }
}
