package com.example.moodtracker.features.main.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import co.touchlab.kermit.Logger
import com.example.moodtracker.core.getToday
import com.example.moodtracker.features.login.domain.UserRepository
import com.example.moodtracker.features.main.domain.emotion.Emotion
import com.example.moodtracker.features.main.domain.emotion.EmotionModel
import com.example.moodtracker.features.main.domain.emotion.EmotionRepository
import com.example.moodtracker.features.main.domain.fillings.FillingModel
import com.example.moodtracker.features.main.domain.fillings.FillingRepository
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
    private val fillingRepository: FillingRepository,
) : ViewModel() {
    private val _uiState: MutableStateFlow<MainUiState> = MutableStateFlow(MainUiState())
    val uiState = _uiState.asStateFlow()

    init {
        observeUser()
        // addMockEmotionAndWeather()
        observeWeather()
        observeEmotions()
        observeFilling()
    }

    // Load mockup data
    private fun addMockEmotionAndWeather() {
        viewModelScope.launch {
            emotionRepository.upsertEmotions(mockEmotionModels)
            weatherRepository.upsertWeather(mockSummerWeatherForecast)
        }
    }

    private fun observeFilling() {
        viewModelScope.launch {
            fillingRepository.getFilling(getToday()).onStart {
                _uiState.update { it.copy(visibleState = MainUiState.VisibleState.Loading) }
            }.collect { filling ->
                if (filling == null) {
                    _uiState.update {
                        it.copy(
                            isFillingsTextFieldValueEnabled = true,
                            aiAdvice = null,
                        )
                    }
                } else {
                    _uiState.update {
                        it.copy(
                            fillingsTextFieldValue = filling.filling,
                            aiAdvice = filling.aiAdvice,
                            isFillingsTextFieldValueEnabled = false,
                        )
                    }
                }
            }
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
        viewModelScope.launch {
            val emotionModel = EmotionModel(
                emotion = emotion,
                date = getToday()
            )
            emotionRepository.upsertEmotion(emotionModel)
        }
    }

    fun onFillingValueChange(value: String) {
        _uiState.update {
            it.copy(
                fillingsTextFieldValue = value
            )
        }
    }

    fun onAiAnswerAnimationEnded() {
        _uiState.update { it.copy(animateAiAdvice = false) }
    }

    fun onSaveEmotionsClick(onSuccessAction: () -> Unit) {
        viewModelScope.launch {
            val state = uiState.value
            if (state.fillingsTextFieldValue.isBlank()) {
                // TODO сделать реакцию на ошибку
                Logger.d { "Saving filling error, chosen filling is not exist" }
            } else {
                _uiState.update { it.copy(isAiAdviceLoading = true) }
                val fillingModel = FillingModel(
                    filling = state.fillingsTextFieldValue,
                    date = getToday(),
                )
                fillingRepository.upsertFilling(fillingModel)
                fillingRepository.getAndSaveAiAdviceForDate(getToday(), fillingModel.filling)
                onSuccessAction()
                _uiState.update { it.copy(animateAiAdvice = true, isAiAdviceLoading = false) }
            }
        }
    }
}
