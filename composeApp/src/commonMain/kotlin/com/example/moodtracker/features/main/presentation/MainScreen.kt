package com.example.moodtracker.features.main.presentation

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.moodtracker.core.getToday
import com.example.moodtracker.features.main.domain.emotion.Emotion
import com.example.moodtracker.features.main.domain.weather.TemperatureMeasure
import com.example.moodtracker.features.main.presentation.components.AiAnswerBlock
import com.example.moodtracker.features.main.presentation.components.EmotionChooser
import com.example.moodtracker.features.main.presentation.components.LoadingDots
import com.example.moodtracker.features.main.presentation.components.MoodTrackerWeekPager
import com.example.moodtracker.features.main.presentation.components.WeatherBlock
import com.example.moodtracker.features.main.presentation.components.WeatherBlockWithCharacter
import com.example.moodtracker.ui.components.MoodTrackerTextField
import com.example.moodtracker.ui.theme.MoodTrackerTheme
import kotlinx.datetime.DatePeriod
import kotlinx.datetime.minus
import moodtracker.composeapp.generated.resources.Res
import moodtracker.composeapp.generated.resources.ic_location
import moodtracker.composeapp.generated.resources.ic_sparkles
import org.jetbrains.compose.resources.painterResource

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(
    uiState: State<MainUiState>,
    onCurrentDateClick: () -> Unit,
    onTodayEmotionChooseClick: (Emotion) -> Unit,
    onFillingValueChange: (String) -> Unit,
    onSaveEmotionsClick: (() -> Unit) -> Unit,
    onAiAnswerAnimationEnded: () -> Unit,
) {
    val scrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior()
    val collapsedFraction = scrollBehavior.state.collapsedFraction
    val shape by animateDpAsState(
        targetValue = 24.dp * (1f - collapsedFraction),
        label = ""
    )

    Scaffold(
        modifier = Modifier
            .nestedScroll(scrollBehavior.nestedScrollConnection),
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = MaterialTheme.colorScheme.primary,
                shape = RoundedCornerShape(
                    bottomStart = shape,
                    bottomEnd = shape
                ),
                tonalElevation = 4.dp
            ) {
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
                    scrollBehavior = scrollBehavior,
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Color.Transparent,
                        scrolledContainerColor = Color.Transparent
                    )
                )
            }
        },
        contentWindowInsets = WindowInsets()
    ) { innerPadding ->
        val keyboardController = LocalSoftwareKeyboardController.current
        val focusManager = LocalFocusManager.current

        if (uiState.value.visibleState == MainUiState.VisibleState.Loading) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Transparent),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
            return@Scaffold
        }

        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .nestedScroll(scrollBehavior.nestedScrollConnection)
                .verticalScroll(rememberScrollState())
                .pointerInput(Unit) {
                    detectTapGestures(onTap = {
                        keyboardController?.hide()
                    })
                }
                .imePadding()
        ) {
            MoodTrackerWeekPager(
                modifier = Modifier.padding(top = 8.dp),
                today = uiState.value.today,
                onCurrentDateClick = onCurrentDateClick,
                emotionDateRelations = uiState.value.emotionDateRelations
            )
            WeatherBlockWithCharacter(
                weatherFeelsLike = uiState.value.weatherUiModel.weatherFeelsLike ?: "",
                weatherTemp = uiState.value.weatherUiModel.weatherTemp ?: "",
                weatherDescription = uiState.value.weatherUiModel.weatherDescription ?: "",
                iconName = uiState.value.weatherUiModel.iconName ?: "",
                characterMood = uiState.value.chosenEmotion
                    ?: (uiState.value.emotionDateRelations[getToday().minus(DatePeriod(days = 1))]
                        ?: Emotion.NEUTRAL),
                temperatureMeasure = TemperatureMeasure.CELSIUS,
                isLoading = uiState.value.isWeatherLoading,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp)
                    .padding(horizontal = 16.dp)
                    .padding(top = 10.dp)
            )
            WeatherBlock(
                modifier = Modifier
                    .padding(bottom = 16.dp)
                    .padding(horizontal = 16.dp),
                pressure = uiState.value.weatherUiModel.pressure ?: "",
                humidity = uiState.value.weatherUiModel.humidity ?: "",
                visibility = uiState.value.weatherUiModel.visibility ?: "",
            )
            Text(
                text = "Mood на сегодня",
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp)
                    .padding(bottom = 8.dp),
                textAlign = TextAlign.Center
            )

            EmotionChooser(
                modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp),
                onChooseClick = onTodayEmotionChooseClick,
                currentChosenEmotion = uiState.value.chosenEmotion
            )

            MoodTrackerTextField(
                enabled = uiState.value.isFillingsTextFieldValueEnabled,
                modifier = Modifier
                    .padding(horizontal = 24.dp),
                labelText = "Как вы себя чувствуете?",
                value = uiState.value.fillingsTextFieldValue,
                onValueChange = onFillingValueChange,
                keyboardActions = KeyboardActions(
                    onDone = {
                        focusManager.clearFocus()
                    }
                ),
                keyboardOptions = KeyboardOptions.Default.copy(
                    imeAction = ImeAction.Done
                ),
                trailingIcon = {
                    if (uiState.value.isFillingsTextFieldValueEnabled) {
                        IconButton(
                            onClick = {
                                onSaveEmotionsClick {
                                    keyboardController?.hide()
                                    focusManager.clearFocus()
                                }
                            }
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.Send,
                                contentDescription = "send",
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                },
                leadingIcon = {
                    Icon(
                        painter = painterResource(Res.drawable.ic_sparkles),
                        contentDescription = "send",
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier
                            .size(24.dp)
                    )
                },
            )
            AnimatedVisibility(
                visible = uiState.value.isAiAdviceLoading,
                enter = fadeIn(animationSpec = tween(500)),
                exit = fadeOut(animationSpec = tween(500))
            ) {
                LoadingDots(
                    modifier = Modifier.fillMaxWidth().padding(bottom = 20.dp, top = 4.dp)
                )
            }
            AnimatedVisibility(
                visible = !uiState.value.isAiAdviceLoading,
                enter = fadeIn(animationSpec = tween(500)),
                exit = fadeOut(animationSpec = tween(500))
            ) {
                AiAnswerBlock(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    animate = uiState.value.animateAiAdvice,
                    text = uiState.value.aiAdvice,
                    onAnimationEnded = onAiAnswerAnimationEnded,
                )
            }

            Text(
                text = "ИИ проанализирует ваше состояние и даст советы",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.outline,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp).then(
                        if (uiState.value.aiAdvice != null) {
                            Modifier.padding(top = 12.dp)
                        } else {
                            Modifier.offset(y = (-10).dp)
                        }
                    ),
                textAlign = TextAlign.Center,
            )

            Spacer(
                modifier = Modifier.height(16.dp)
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
                    visibleState = MainUiState.VisibleState.Idle,
                    aiAdvice = "Очень рад,что чувствуешь себя хорошо! Не забудь насладиться этим положительным чувством.",
                    isAiAdviceLoading = true

                )
            ),
            onCurrentDateClick = {},
            onTodayEmotionChooseClick = {},
            onFillingValueChange = {},
            onSaveEmotionsClick = {},
            onAiAnswerAnimationEnded = {}
        )
    }
}
