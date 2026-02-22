package com.example.moodtracker.features.login.presentation

import androidx.lifecycle.ViewModel
import com.example.moodtracker.ui.components.dropDownTextField.MoodTrackerDropDownTextOption
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class LoginViewModel : ViewModel() {
    private val _uiState: MutableStateFlow<LoginUiState> = MutableStateFlow(LoginUiState())
    val uiState = _uiState.asStateFlow()

    fun onNameValueChange(value: String) {
        _uiState.update {
            it.copy(name = value)
        }
    }

    fun onBirthDateValueChange(value: Long?) {
        _uiState.update {
            it.copy(birthDate = value)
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
