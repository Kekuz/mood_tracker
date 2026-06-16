package com.example.moodtracker.features.login.presentation

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.moodtracker.ui.components.MoodTrackerButton
import com.example.moodtracker.ui.components.MoodTrackerTextField
import com.example.moodtracker.ui.components.datePicker.MoodTrackerDatePickerDialog
import com.example.moodtracker.ui.components.datePicker.getMoodTrackerDatePickerState
import com.example.moodtracker.ui.components.dropDownTextField.MoodTrackerDropDownTextField
import com.example.moodtracker.ui.components.dropDownTextField.MoodTrackerDropDownTextOption
import com.example.moodtracker.ui.theme.MoodTrackerTheme
import moodtracker.composeapp.generated.resources.Res
import moodtracker.composeapp.generated.resources.logo
import org.jetbrains.compose.resources.painterResource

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
                        Text(
                            text = "Вход",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onPrimary,
                            modifier = Modifier.padding(start = 16.dp)
                        )
                    },
                    scrollBehavior = scrollBehavior,
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Color.Transparent,
                        scrolledContainerColor = Color.Transparent
                    )
                )
            }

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
        val keyboardController = LocalSoftwareKeyboardController.current


        val datePickerState =
            getMoodTrackerDatePickerState(uiState.value.currentDateTime)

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
            Column {
                Text(
                    text = "Добро пожаловать в",
                    style = MaterialTheme.typography.titleLarge,
                    fontSize = 28.sp,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.padding(horizontal = 24.dp).padding(top = 16.dp)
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
                            .padding(vertical = 16.dp)
                    ) {
                        Spacer(modifier = Modifier.weight(1f))
                        Box(
                            modifier = Modifier.weight(0.8f),
                            contentAlignment = Alignment.Center
                        ) {
                            Image(
                                painter = painterResource(Res.drawable.logo),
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
                        MoodTrackerDatePickerDialog(
                            onResetState = resetState,
                            onDateValueChange = onDateValueChange,
                            state = datePickerState
                        )
                    }
                    MoodTrackerDropDownTextField(
                        value = uiState.value.city,
                        options = uiState.value.citiesOptions,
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
