package com.example.moodtracker.features.main.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.moodtracker.features.login.domain.UserRepository
import com.example.moodtracker.features.main.domain.Emotion
import com.example.moodtracker.features.main.domain.Measurement
import com.example.moodtracker.features.main.domain.WeatherNetworkRepository
import com.example.moodtracker.features.main.presentation.models.WeatherUiModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.math.roundToInt

class MainViewModel(
    private val userRepository: UserRepository,
    private val weatherNetworkRepository: WeatherNetworkRepository,
) : ViewModel() {
    private val _uiState: MutableStateFlow<MainUiState> = MutableStateFlow(MainUiState())
    val uiState = _uiState.asStateFlow()

    init {
        observeUser()
        setMockData()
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
            _uiState.update {
                it.copy(visibleState = MainUiState.VisibleState.Loading)
            }
            userCity?.let { city ->
                try {
                    val response = weatherNetworkRepository.getWeatherForecast(
                        city = city,
                        measure = Measurement.METRIC
                    )
                    val weather = response?.weather?.firstOrNull()

                    _uiState.update { state ->
                        state.copy(
                            weatherUiModel = WeatherUiModel(
                                weatherFeelsLike =
                                    response?.main?.feelsLike?.roundToInt()?.toString(),
                                weatherTemp =
                                    response?.main?.temp?.roundToInt()?.toString(),
                                weatherDescription =
                                    weather?.description?.replaceFirstChar { char ->
                                        char.uppercase()
                                    },
                                iconName = weather?.icon,
                                pressure = response?.main?.pressure?.toString(),
                                humidity = response?.main?.humidity?.toString(),
                                visibility = response?.visibility?.toString(),
                            )
                        )
                    }

                } catch (_: Exception) {
                    _uiState.update { state ->
                        state.copy(
                            visibleState = MainUiState.VisibleState.Idle,
                        )
                    }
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
