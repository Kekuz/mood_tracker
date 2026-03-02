package com.example.moodtracker.features.graphics.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.moodtracker.features.graphics.domain.GraphicsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class GraphicsViewModel(
    private val graphicsRepository: GraphicsRepository,
) : ViewModel() {
    private val _uiState: MutableStateFlow<GraphicsUiState> = MutableStateFlow(GraphicsUiState())
    val uiState = _uiState.asStateFlow()

    init {
        observeAverageMoodForWeather()
        observeEmotionRatio()
    }

    private fun observeAverageMoodForWeather() {
        viewModelScope.launch {
            graphicsRepository.getEmotionForWeatherMapFlow().onStart {
                _uiState.update { it.copy(visibleState = GraphicsUiState.VisibleState.Loading) }
            }.collect { emotionForWeatherMap ->
                _uiState.update {
                    it.copy(
                        averageMoodForWeather = emotionForWeatherMap,
                        visibleState = GraphicsUiState.VisibleState.Idle,
                    )
                }
            }
        }
    }

    private fun observeEmotionRatio(){
        viewModelScope.launch {
            graphicsRepository.emotionRatio().onStart {
                _uiState.update { it.copy(visibleState = GraphicsUiState.VisibleState.Loading) }
            }.collect { emotionRatio ->
                _uiState.update {
                    it.copy(
                        emotionsRatio = emotionRatio,
                        allEmotionsCount = emotionRatio.sumOf { emotionCount -> emotionCount.count },
                        visibleState = GraphicsUiState.VisibleState.Idle,
                    )
                }
            }
        }
    }
}
