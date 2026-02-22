package com.example.moodtracker.features.login.presentation

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDefaults
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SelectableDates
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.moodtracker.ui.components.MoodTrackerButton
import com.example.moodtracker.ui.components.MoodTrackerTextField
import com.example.moodtracker.ui.components.dropDownTextField.MoodTrackerDropDownTextField
import com.example.moodtracker.ui.components.dropDownTextField.MoodTrackerDropDownTextOption
import com.example.moodtracker.ui.theme.MoodTrackerTheme
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import moodtracker.composeapp.generated.resources.Res
import moodtracker.composeapp.generated.resources.neutral_emotion
import org.jetbrains.compose.resources.painterResource
import kotlin.time.Clock
import kotlin.time.Instant

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginScreen(
    uiState: State<LoginUiState>,
    onLoginClick: () -> Unit,
    onNameValueChange: (String) -> Unit,
    onDateValueChange: (Long?) -> Unit,
    onChangeCityClick: (MoodTrackerDropDownTextOption) -> Unit,
    showDatePickerDialog: () -> Unit,
    resetState: () -> Unit,
) {
    Scaffold(
        modifier = Modifier,
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Вход",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onPrimary,
                        modifier = Modifier.padding(start = 16.dp)
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary
                )
            )
        },
        bottomBar = {
            MoodTrackerButton(
                onClick = onLoginClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp)
                    .padding(bottom = 16.dp)
                    .navigationBarsPadding()
            ) {
                Text(
                    text = "Войти",
                    style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier.padding(vertical = 4.dp)
                )
            }
        }
    ) { innerPadding ->
        val scrollState = rememberScrollState()
        val keyboardController = LocalSoftwareKeyboardController.current


        val datePickerState = rememberDatePickerState(
            yearRange = 1900..uiState.value.currentDateTime.year,
            selectableDates = object : SelectableDates {
                val today = uiState.value.currentDateTime.date

                override fun isSelectableDate(utcTimeMillis: Long): Boolean {
                    val selectedDate = Instant
                        .fromEpochMilliseconds(utcTimeMillis)
                        .toLocalDateTime(TimeZone.currentSystemDefault())
                        .date

                    return selectedDate <= today
                }

                override fun isSelectableYear(year: Int): Boolean {
                    return year <= today.year
                }
            }
        )

        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .verticalScroll(scrollState)
                .pointerInput(Unit) {
                    detectTapGestures(onTap = {
                        keyboardController?.hide()
                    })
                }
                .imePadding()
        ) {
            Column {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(24.dp)
                        .background(MaterialTheme.colorScheme.primary)
                        .clip(RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp))
                ) {
                    Box(
                        modifier = Modifier
                            .background(color = MaterialTheme.colorScheme.background)
                            .fillMaxSize()
                    ) {}
                }
                Text(
                    text = "Добро пожаловать в",
                    style = MaterialTheme.typography.titleLarge,
                    fontSize = 28.sp,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.padding(horizontal = 24.dp)
                )
                Text(
                    text = "MoodTracker,",
                    style = MaterialTheme.typography.titleLarge,
                    fontSize = 24.sp,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.padding(horizontal = 24.dp)
                )
                Text(
                    text = "введите данные о вас",
                    style = MaterialTheme.typography.labelMedium,
                    modifier = Modifier.padding(horizontal = 24.dp)
                )

                Column(
                    verticalArrangement = Arrangement.Center,
                    modifier = Modifier
                        .fillMaxSize()
                ) {

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 22.dp)
                    ) {
                        Spacer(modifier = Modifier.weight(1f))
                        Box(
                            modifier = Modifier.weight(2f),
                            contentAlignment = Alignment.Center
                        ) {
                            Image(
                                painter = painterResource(Res.drawable.neutral_emotion),
                                contentDescription = "logo",
                            )
                        }
                        Spacer(modifier = Modifier.weight(1f))
                    }

                    MoodTrackerTextField(
                        modifier = Modifier.padding(horizontal = 24.dp),
                        labelText = "Имя",
                        value = uiState.value.name,
                        onValueChange = onNameValueChange,
                        isError = uiState.value.isNameError,
                    )
                    // Вложенность с боксами нужна, чтобы правильно отобразить эффект нажатия на
                    //  поле с датой рождения
                    Box {
                        MoodTrackerTextField(
                            modifier = Modifier
                                .padding(horizontal = 24.dp),
                            labelText = "Дата рождения",
                            value = uiState.value.birthDate ?: "",
                            onValueChange = {},
                            readOnly = true,
                            isError = uiState.value.isBirthDateError,
                        )
                        Box(
                            modifier = Modifier
                                .matchParentSize()
                                .padding(horizontal = 24.dp, vertical = 12.dp)
                                .padding(bottom = 4.dp)
                                .clip(RoundedCornerShape(16.dp))
                                .clickable(onClick = showDatePickerDialog)
                        )
                    }

                    if (uiState.value.visibleState == LoginUiState.VisibleState.DatePickerDialog) {
                        DatePickerDialog(
                            onDismissRequest = resetState,
                            confirmButton = {
                                TextButton(
                                    onClick = {
                                        onDateValueChange(datePickerState.selectedDateMillis)
                                        resetState()
                                    }
                                ) {
                                    Text("OK")
                                }
                            },
                            colors = DatePickerDefaults.colors(
                                containerColor = MaterialTheme.colorScheme.background
                            )
                        ) {
                            DatePicker(
                                state = datePickerState,
                                colors = DatePickerDefaults.colors(
                                    containerColor = MaterialTheme.colorScheme.background
                                )
                            )
                        }
                    }
                    MoodTrackerDropDownTextField(
                        value = uiState.value.city,
                        options = listOf(
                            MoodTrackerDropDownTextOption(
                                id = "1",
                                title = "Москва"
                            ),
                            MoodTrackerDropDownTextOption(
                                id = "2",
                                title = "Ростов-на-Дону"
                            )
                        ),
                        isError = uiState.value.isCityError,
                        onOptionClick = onChangeCityClick,
                        modifier = Modifier.padding(horizontal = 24.dp),
                        labelText = "Город"
                    )
                }
            }
        }
    }
}

@Preview
@Composable
private fun Preview() {
    MoodTrackerTheme {
        LoginScreen(
            uiState = mutableStateOf(LoginUiState()),
            onLoginClick = {},
            onNameValueChange = {},
            onDateValueChange = {},
            onChangeCityClick = {},
            showDatePickerDialog = {},
            resetState = {},
        )
    }
}
