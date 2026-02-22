package com.example.moodtracker.features.main.presentation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.moodtracker.ui.theme.MoodTrackerTheme

@Composable
fun MainScreen(
    uiState: State<MainUiState>,
) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = "Главный экран"
        )
    }
}

@Preview
@Composable
private fun Preview() {
    MoodTrackerTheme {
        MainScreen(
            uiState = mutableStateOf(MainUiState())
        )
    }
}
