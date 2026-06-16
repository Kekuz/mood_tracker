package com.example.moodtracker.features.profile.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.moodtracker.core.DATE_PATTERN
import com.example.moodtracker.core.formatted
import com.example.moodtracker.features.login.domain.UserRepository
import com.example.moodtracker.features.login.domain.getMockCitiesForDropDownMenu
import com.example.moodtracker.features.main.domain.emotion.EmotionRepository
import com.example.moodtracker.features.main.domain.weather.WeatherRepository
import com.example.moodtracker.features.main.presentation.mock.mockAutumnWeatherForecast
import com.example.moodtracker.features.main.presentation.mock.mockEmotionModels
import com.example.moodtracker.ui.components.dropDownTextField.MoodTrackerDropDownTextOption
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import kotlin.time.Instant

class ProfileViewModel(
    private val userRepository: UserRepository,
    private val weatherRepository: WeatherRepository,
    private val emotionRepository: EmotionRepository,
) : ViewModel() {
    private val _uiState: MutableStateFlow<ProfileUiState> = MutableStateFlow(ProfileUiState())
    val uiState = _uiState.asStateFlow()

    init {
        _uiState.update {
            it.copy(
                citiesOptions = getMockCitiesForDropDownMenu
            )
        }
        observeUserProfile()
    }

    // загрузить моковые данные для удобства демонстрации
    fun addMockEmotionAndWeather() {
        viewModelScope.launch {
            emotionRepository.upsertEmotions(mockEmotionModels)
            weatherRepository.upsertWeather(mockAutumnWeatherForecast)
        }
    }

    fun logout() {
        viewModelScope.launch {
            userRepository.clearAllData()
        }
    }

    fun onBirthDateValueChange(value: Long?) {
        val birthDate = value?.let {
            Instant.fromEpochMilliseconds(value)
                .toLocalDateTime(TimeZone.currentSystemDefault())
                .date
                .formatted(DATE_PATTERN)
        }
        viewModelScope.launch {
            birthDate?.let {
                userRepository.changeUserBirthDate(birthDate)
            }
        }
    }

    fun showConfirmDeletingProfileDialog() {
        _uiState.update {
            it.copy(visibleState = ProfileUiState.VisibleState.DeleteProfileDialog)
        }
    }

    fun showDatePickDialog() {
        _uiState.update {
            it.copy(visibleState = ProfileUiState.VisibleState.DatePickerDialog)
        }
    }

    fun resetState() {
        _uiState.update {
            it.copy(
                visibleState = ProfileUiState.VisibleState.Idle,
                cityDialogField = "",
                nameDialogField = "",
                isNameError = false,
                isCityError = false,
            )
        }
    }

    fun onNameFieldChangeClick() {
        _uiState.update {
            it.copy(visibleState = ProfileUiState.VisibleState.ChangeNameDialog)
        }
    }

    fun onCityFieldChangeClick() {
        _uiState.update {
            it.copy(visibleState = ProfileUiState.VisibleState.ChangeCityDialog)
        }
    }

    fun onNameChange(name: String) {
        _uiState.update {
            it.copy(nameDialogField = name)
        }
    }

    fun onCityChange(city: MoodTrackerDropDownTextOption) {
        _uiState.update {
            it.copy(cityDialogField = city.title)
        }
    }

    fun onConfirmNameChange() {
        val state = uiState.value
        _uiState.update {
            it.copy(
                isNameError = state.nameDialogField.isBlank(),
            )
        }
        if (state.nameDialogField.isNotBlank()) {
            viewModelScope.launch {
                userRepository.changeUserName(uiState.value.nameDialogField)
            }
            resetState()
        }
    }

    fun onConfirmCityChange() {
        val state = uiState.value
        _uiState.update {
            it.copy(
                isCityError = state.cityDialogField.isBlank(),
            )
        }
        if (state.cityDialogField.isNotBlank()){
            viewModelScope.launch {
                userRepository.changeUserCity(uiState.value.cityDialogField)
            }
            resetState()
        }
    }

    private fun observeUserProfile() {
        viewModelScope.launch {
            userRepository.getUserFlow().onStart {
                _uiState.update { it.copy(visibleState = ProfileUiState.VisibleState.Loading) }
            }.collect { user ->
                _uiState.update {
                    it.copy(
                        name = user?.name,
                        city = user?.city,
                        birthDate = user?.birthDate,
                        visibleState = ProfileUiState.VisibleState.Idle
                    )
                }
            }
        }
    }
}
