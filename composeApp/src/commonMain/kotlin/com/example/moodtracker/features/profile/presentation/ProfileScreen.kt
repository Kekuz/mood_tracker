package com.example.moodtracker.features.profile.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.moodtracker.ui.components.MoodTrackerButton
import com.example.moodtracker.ui.theme.MoodTrackerTheme

@Composable
fun ProfileScreen(
    uiState: State<ProfileUiState>,
    onDeleteProfileClick: () -> Unit,
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Экран профиля",
            modifier = Modifier.padding(bottom = 16.dp)
        )
        MoodTrackerButton(
            onClick = onDeleteProfileClick
        ){
            Text("Удалить профиль")
        }
    }
}

@Preview
@Composable
private fun Preview() {
    MoodTrackerTheme {
        ProfileScreen(
            uiState = mutableStateOf(ProfileUiState()),
            onDeleteProfileClick = {}
        )
    }
}
