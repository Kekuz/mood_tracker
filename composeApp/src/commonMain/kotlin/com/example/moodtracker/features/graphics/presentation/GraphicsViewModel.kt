package com.example.moodtracker.features.graphics.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.moodtracker.core.getToday
import com.example.moodtracker.features.graphics.domain.GraphicsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.datetime.DatePeriod
import kotlinx.datetime.minus

class GraphicsViewModel(
    private val graphicsRepository: GraphicsRepository,
) : ViewModel() {
    private val _uiState: MutableStateFlow<GraphicsUiState> = MutableStateFlow(GraphicsUiState())
    val uiState = _uiState.asStateFlow()

    init {
        observeAverageMoodForWeather()
        observeEmotionRatio()
        observeLineChartDayPointList()
    }

    private fun observeAverageMoodForWeather() {
        viewModelScope.launch {
            graphicsRepository.getEmotionForWeatherMapFlow().onStart {
                _uiState.update { it.copy(visibleState = GraphicsUiState.VisibleState.Loading) }
            }.distinctUntilChanged().collect { emotionForWeatherMap ->
                _uiState.update {
                    it.copy(
                        averageMoodForWeather = emotionForWeatherMap,
                        visibleState = GraphicsUiState.VisibleState.Idle,
                    )
                }
            }
        }
    }

    private fun observeEmotionRatio() {
        viewModelScope.launch {
            graphicsRepository.emotionRatio().onStart {
                _uiState.update { it.copy(visibleState = GraphicsUiState.VisibleState.Loading) }
            }.distinctUntilChanged().collect { emotionRatio ->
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

    private fun observeLineChartDayPointList() {
        viewModelScope.launch {
            graphicsRepository.getLineChartDayPointList(
                dateFrom = getToday().minus(DatePeriod(days = 14))
            ).onStart {
                _uiState.update { it.copy(visibleState = GraphicsUiState.VisibleState.Loading) }
            }.distinctUntilChanged().collect { lineChartDayPointList ->
                val min = lineChartDayPointList.minOfOrNull { it.temperature }
                val max = lineChartDayPointList.maxOfOrNull { it.temperature }

                _uiState.update {
                    it.copy(
                        lineChartDayPointsList = lineChartDayPointList,
                        lineChartDayPointMinValue = min ?: 0f,
                        lineChartDayPointMaxValue = max ?: 0f,
                    )
                }
            }
        }
    }
}
