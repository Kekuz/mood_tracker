package com.example.moodtracker.features.main.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import co.touchlab.kermit.Logger
import com.example.moodtracker.core.getToday
import com.example.moodtracker.features.login.domain.UserRepository
import com.example.moodtracker.features.main.domain.emotion.Emotion
import com.example.moodtracker.features.main.domain.emotion.EmotionModel
import com.example.moodtracker.features.main.domain.emotion.EmotionRepository
import com.example.moodtracker.features.main.domain.weather.Measurement
import com.example.moodtracker.features.main.domain.weather.WeatherRepository
import com.example.moodtracker.features.main.presentation.mock.mockEmotionModels
import com.example.moodtracker.features.main.presentation.mock.mockSummerWeatherForecast
import com.example.moodtracker.features.main.presentation.models.toWeatherUiModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class MainViewModel(
    private val userRepository: UserRepository,
    private val weatherRepository: WeatherRepository,
    private val emotionRepository: EmotionRepository,
) : ViewModel() {
    private val _uiState: MutableStateFlow<MainUiState> = MutableStateFlow(MainUiState())
    val uiState = _uiState.asStateFlow()

    init {
        observeUser()
        //addMockEmotionAndWeather()
        observeWeather()
        observeEmotions()
    }

    // Load mockup data
    private fun addMockEmotionAndWeather() {
        viewModelScope.launch {
            emotionRepository.upsertEmotions(mockEmotionModels)
            weatherRepository.upsertWeather(mockSummerWeatherForecast)
        }
    }

    private fun observeEmotions() {
        viewModelScope.launch {
            emotionRepository.getAllEmotions().onStart {
                _uiState.update { it.copy(visibleState = MainUiState.VisibleState.Loading) }
            }.collect { emotions ->
                val emotionDateRelations = emotions.associate { it.date to it.emotion }
                val todayEmotion = emotionDateRelations[getToday()]

                _uiState.update {
                    it.copy(
                        emotionDateRelations = emotionDateRelations,
                        chosenEmotion = todayEmotion
                    )
                }
            }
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
                weatherRepository.upsertWeatherFromNetwork(
                    city = userCity,
                    //TODO: сделать выбор единиц измерения
                    measurement = Measurement.METRIC,
                )
            }
        }
    }

    private fun observeWeather() {
        viewModelScope.launch {
            weatherRepository.getWeather(getToday()).onStart {
                _uiState.update {
                    it.copy(
                        visibleState = MainUiState.VisibleState.Loading,
                        isWeatherLoading = true
                    )
                }
            }.collect { weather ->
                weather?.let {
                    _uiState.update {
                        it.copy(
                            weatherUiModel = weather.toWeatherUiModel(),
                            isWeatherLoading = false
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
        // TODO: сделать функционал (открытие диалога со своими эмоциями)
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

    fun onSaveEmotionsClick(onSuccessAction: () -> Unit) {
        viewModelScope.launch {
            val state = uiState.value
            if (state.chosenEmotion == null || state.fillingsTextFieldValue.isBlank()) {
                // TODO сделать реакцию на ошибку
                Logger.d { "Saving emotions error, chosen emotion or fillings are not exist" }
            } else {
                val emotionModel = EmotionModel(
                    emotion = state.chosenEmotion,
                    fillings = state.fillingsTextFieldValue,
                    date = getToday()
                )
                emotionRepository.upsertEmotion(emotionModel)
                onSuccessAction()
            }
        }
    }
}
