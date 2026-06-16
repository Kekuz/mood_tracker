package com.example.moodtracker.features.login.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.moodtracker.core.DATE_PATTERN
import com.example.moodtracker.core.formatted
import com.example.moodtracker.features.login.domain.UserProfileModel
import com.example.moodtracker.features.login.domain.UserRepository
import com.example.moodtracker.features.login.domain.getMockCitiesForDropDownMenu
import com.example.moodtracker.ui.components.dropDownTextField.MoodTrackerDropDownTextOption
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import kotlin.time.Instant
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

class LoginViewModel(
    private val userRepository: UserRepository,
) : ViewModel() {
    private val _uiState: MutableStateFlow<LoginUiState> = MutableStateFlow(LoginUiState())
    val uiState = _uiState.asStateFlow()

    init {
        _uiState.update {
            it.copy(
                citiesOptions = getMockCitiesForDropDownMenu
            )
        }
    }

    @OptIn(ExperimentalUuidApi::class)
    fun onLoginClick(navigateToHomeScreen: () -> Unit) {
        viewModelScope.launch {
            val state = uiState.value
            _uiState.update {
                it.copy(
                    isNameError = state.name.isBlank(),
                    isCityError = state.city.isBlank(),
                    isBirthDateError = state.birthDate.isNullOrBlank(),
                )
            }

            if (state.name.isNotBlank() &&
                state.city.isNotBlank() &&
                !state.birthDate.isNullOrBlank()
            ) {
                userRepository.saveUser(
                    user = UserProfileModel(
                        id = Uuid.random().toString(),
                        name = uiState.value.name,
                        city = uiState.value.city,
                        birthDate = uiState.value.birthDate
                    )
                )
                navigateToHomeScreen()
            }
        }
    }

    fun onNameValueChange(value: String) {
        _uiState.update {
            it.copy(name = value)
        }
    }

    fun onBirthDateValueChange(value: Long?) {
        _uiState.update {
            it.copy(
                birthDate = value?.let {
                    Instant.fromEpochMilliseconds(value)
                        .toLocalDateTime(TimeZone.currentSystemDefault())
                        .date
                        .formatted(DATE_PATTERN)
                }
            )
        }
    }

    fun onCityChange(value: MoodTrackerDropDownTextOption) {
        _uiState.update {
            it.copy(city = value.title)
        }
    }

    fun showDatePickDialog() {
        _uiState.update {
            it.copy(visibleState = LoginUiState.VisibleState.DatePickerDialog)
        }
    }

    fun resetState() {
        _uiState.update {
            it.copy(visibleState = LoginUiState.VisibleState.Idle)
        }
    }
}
