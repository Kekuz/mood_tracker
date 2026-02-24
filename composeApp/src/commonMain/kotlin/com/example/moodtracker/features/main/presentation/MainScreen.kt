package com.example.moodtracker.features.main.presentation

import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.moodtracker.features.main.domain.Emotion
import com.example.moodtracker.features.main.presentation.components.EmotionChooser
import com.example.moodtracker.features.main.presentation.components.MoodTrackerWeekPager
import com.example.moodtracker.ui.components.TopBarBottom
import com.example.moodtracker.ui.theme.MoodTrackerTheme
import moodtracker.composeapp.generated.resources.Res
import moodtracker.composeapp.generated.resources.ic_location
import org.jetbrains.compose.resources.painterResource

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(
    uiState: State<MainUiState>,
    onCurrentDateClick: () -> Unit,
    onTodayEmotionChooseClick: (Emotion) -> Unit,
) {
    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            TopAppBar(
                title = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        uiState.value.user?.city?.let {
                            Icon(
                                painter = painterResource(Res.drawable.ic_location),
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onPrimary,
                            )
                        }
                        Text(
                            text = uiState.value.user?.city ?: "",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onPrimary,
                            modifier = Modifier.padding(start = 8.dp)
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary
                )
            )
        },
        contentWindowInsets = WindowInsets()
    ) { innerPadding ->
        val scrollState = rememberScrollState()
        val keyboardController = LocalSoftwareKeyboardController.current

        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                //.verticalScroll(scrollState)
                .pointerInput(Unit) {
                    detectTapGestures(onTap = {
                        keyboardController?.hide()
                    })
                }
                .imePadding()
        ) {
            TopBarBottom()
            MoodTrackerWeekPager(
                today = uiState.value.today,
                onCurrentDateClick = onCurrentDateClick,
                emotionDateRelations = uiState.value.emotionDateRelations
            )
            Column(
                modifier = Modifier.weight(1f).fillMaxWidth(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Главный экран"
                )
                Text(
                    text = "${uiState.value.user?.name ?: ""} ${uiState.value.user?.birthDate ?: ""}"
                )
            }
            EmotionChooser(
                modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
                onChooseClick = onTodayEmotionChooseClick,
                currentChosenEmotion = uiState.value.chosenEmotion
            )
        }
    }
}

@Preview
@Composable
private fun Preview() {
    MoodTrackerTheme {
        MainScreen(
            uiState = mutableStateOf(
                MainUiState(
                    visibleState = MainUiState.VisibleState.Idle
                )
            ),
            onCurrentDateClick = {},
            onTodayEmotionChooseClick = {},
        )
    }
}
