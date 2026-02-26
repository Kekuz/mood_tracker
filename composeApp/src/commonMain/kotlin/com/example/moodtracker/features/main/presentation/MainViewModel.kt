package com.example.moodtracker.features.main.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.moodtracker.core.getToday
import com.example.moodtracker.features.login.domain.UserRepository
import com.example.moodtracker.features.main.domain.Emotion
import com.example.moodtracker.features.main.domain.Measurement
import com.example.moodtracker.features.main.domain.WeatherRepository
import com.example.moodtracker.features.main.presentation.models.toWeatherUiModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class MainViewModel(
    private val userRepository: UserRepository,
    private val weatherRepository: WeatherRepository
) : ViewModel() {
    private val _uiState: MutableStateFlow<MainUiState> = MutableStateFlow(MainUiState())
    val uiState = _uiState.asStateFlow()

    init {
        observeUser()
        setMockData()
        observeWeather()
    }

    private fun setMockData() {
        _uiState.update {
            it.copy(
                emotionDateRelations = mockEmotionDateRelationsMap
            )
        }
    }

    private fun observeUser() {
        viewModelScope.launch {
            userRepository.getUserFlow().onStart {
                _uiState.update { it.copy(visibleState = MainUiState.VisibleState.Loading) }
            }.collect { user ->
                val cityIsUpdated = user?.city != _uiState.value.user?.city
                _uiState.update {
                    it.copy(
                        user = user,
                    )
                }
                if (cityIsUpdated) {
                    loadWeather(user?.city)
                }
                _uiState.update {
                    it.copy(
                        user = user,
                        visibleState = MainUiState.VisibleState.Idle
                    )
                }
            }
        }
    }

    private fun loadWeather(userCity: String?) {
        viewModelScope.launch {
            userCity?.let {
                weatherRepository.saveWeatherFromNetwork(
                    city = userCity,
                    //TODO: сделать выбор единиц измерения
                    measurement = Measurement.METRIC,
                )
            }
        }
    }

    private fun observeWeather() {
        viewModelScope.launch {
            weatherRepository.getWeather(getToday().toString()).onStart {
                _uiState.update {
                    it.copy(
                        visibleState = MainUiState.VisibleState.Loading
                    )
                }
            }.collect { weather ->
                weather?.let {
                    _uiState.update {
                        it.copy(
                            weatherUiModel = weather.toWeatherUiModel(),
                        )
                    }
                }

                _uiState.update {
                    it.copy(
                        visibleState = MainUiState.VisibleState.Idle
                    )
                }
            }
        }
    }

    fun onCurrentDateClick() {
        // TODO
    }

    fun onTodayEmotionChooseClick(emotion: Emotion) {
        _uiState.update {
            it.copy(
                chosenEmotion = emotion
            )
        }
    }

    fun onFillingValueChange(value: String) {
        _uiState.update {
            it.copy(
                fillingsTextFieldValue = value
            )
        }
    }

    fun onSaveEmotionsClick() {
        // TODO логика сохранения
    }
}
