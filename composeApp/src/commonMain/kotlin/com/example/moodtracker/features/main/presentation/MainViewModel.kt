package com.example.moodtracker.features.main.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.moodtracker.features.login.domain.UserRepository
import com.example.moodtracker.features.main.domain.Emotion
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class MainViewModel(
    private val userRepository: UserRepository,
) : ViewModel() {
    private val _uiState: MutableStateFlow<MainUiState> = MutableStateFlow(MainUiState())
    val uiState = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            userRepository.getUserFlow().onStart {
                _uiState.update { it.copy(visibleState = MainUiState.VisibleState.Loading) }
            }.collect { user ->
                _uiState.update {
                    it.copy(
                        user = user,
                        visibleState = MainUiState.VisibleState.Idle
                    )
                }
            }
        }
        _uiState.update {
            it.copy(
                emotionDateRelations = mockEmotionDateRelationsMap
            )
        }
    }

    fun onCurrentDateClick(){
        // TODO
    }

    fun onTodayEmotionChooseClick(emotion: Emotion){
        _uiState.update {
            it.copy(
                chosenEmotion = emotion
            )
        }
    }

    fun onFillingValueChange(value: String){
        _uiState.update {
            it.copy(
                fillingsTextFieldValue = value
            )
        }
    }

    fun onSaveEmotionsClick(){
        // TODO логика сохранения
    }
}
