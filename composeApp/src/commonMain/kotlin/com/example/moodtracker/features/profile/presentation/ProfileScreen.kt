package com.example.moodtracker.features.profile.presentation

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.moodtracker.ui.components.MoodTrackerButton
import com.example.moodtracker.ui.components.MoodTrackerCard
import com.example.moodtracker.ui.components.MoodTrackerDialog
import com.example.moodtracker.ui.components.MoodTrackerTextField
import com.example.moodtracker.ui.components.datePicker.MoodTrackerDatePickerDialog
import com.example.moodtracker.ui.components.datePicker.getMoodTrackerDatePickerState
import com.example.moodtracker.ui.components.dropDownTextField.MoodTrackerDropDownTextField
import com.example.moodtracker.ui.components.dropDownTextField.MoodTrackerDropDownTextOption
import com.example.moodtracker.ui.theme.MoodTrackerTheme
import moodtracker.composeapp.generated.resources.Res
import moodtracker.composeapp.generated.resources.neutral_emotion
import org.jetbrains.compose.resources.painterResource

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    uiState: State<ProfileUiState>,
    onNameValueChange: (String) -> Unit,
    onConfirmNameChange: () -> Unit,
    onNameFieldChangeClick: () -> Unit,
    onCityFieldChangeClick: () -> Unit,
    onDateValueChange: (Long?) -> Unit,
    onConfirmCityChange: () -> Unit,
    onChangeCityClick: (MoodTrackerDropDownTextOption) -> Unit,
    showDatePickerDialog: () -> Unit,
    resetState: () -> Unit,
    onDeleteProfileClick: () -> Unit,
    showConfirmDeletingProfileDialog: () -> Unit,
) {
    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Профиль",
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
    ) { innerPadding ->
        val scrollState = rememberScrollState()
        val keyboardController = LocalSoftwareKeyboardController.current


        val datePickerState =
            getMoodTrackerDatePickerState(uiState.value.currentDateTime)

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

                Column(
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .fillMaxSize()
                ) {

                    Image(//AsyncImage
                        painter = painterResource(Res.drawable.neutral_emotion),
                        contentDescription = "profileAvatar",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .padding(bottom = 12.dp)
                            .clip(CircleShape)
                            .size(100.dp)
                            .background(MaterialTheme.colorScheme.surfaceVariant),
                        //placeholder = painterResource(Res.drawable.ic_profile),
                    )

                    TextButton(
                        onClick = { /* TODO сделать камера пикер */ },
                        modifier = Modifier.padding(bottom = 42.dp)
                    ) {
                        Text(
                            text = "Изменить аватар",
                            color = MaterialTheme.colorScheme.primary,
                            style = MaterialTheme.typography.titleSmall,
                        )
                    }

                    MoodTrackerCard(
                        modifier = Modifier
                            .padding(horizontal = 24.dp)
                            .padding(bottom = 12.dp),
                        title = "Имя",
                        value = uiState.value.name ?: "",
                        onClick = onNameFieldChangeClick
                    )
                    if (uiState.value.visibleState == ProfileUiState.VisibleState.ChangeNameDialog) {
                        MoodTrackerDialog(
                            onClickConfirm = onConfirmNameChange,
                            buttonTextConfirm = "Применить",
                            onDismissRequest = resetState,
                            title = "Введите новое имя",
                        ) {
                            MoodTrackerTextField(
                                modifier = Modifier,
                                labelText = "Имя",
                                value = uiState.value.nameDialogField,
                                onValueChange = onNameValueChange,
                                isError = uiState.value.isNameError,
                            )
                        }
                    }

                    MoodTrackerCard(
                        modifier = Modifier
                            .padding(horizontal = 24.dp)
                            .padding(bottom = 12.dp),
                        onClick = showDatePickerDialog,
                        title = "Дата рождения",
                        value = uiState.value.birthDate ?: "",
                        //onValueChange = {},
                        //readOnly = true,
                        //isError = uiState.value.isBirthDateError,
                    )

                    if (uiState.value.visibleState == ProfileUiState.VisibleState.DatePickerDialog) {
                        MoodTrackerDatePickerDialog(
                            onResetState = resetState,
                            onDateValueChange = onDateValueChange,
                            state = datePickerState
                        )
                    }
                    MoodTrackerCard(
                        value = uiState.value.city ?: "",
                        onClick = onCityFieldChangeClick,
                        modifier = Modifier
                            .padding(horizontal = 24.dp)
                            .padding(bottom = 56.dp),
                        title = "Город",
                    )
                    if (uiState.value.visibleState == ProfileUiState.VisibleState.ChangeCityDialog) {
                        MoodTrackerDialog(
                            onClickConfirm = onConfirmCityChange,
                            buttonTextConfirm = "Применить",
                            onDismissRequest = resetState,
                            title = "Выберите новый город",
                        ) {
                            MoodTrackerDropDownTextField(
                                value = uiState.value.cityDialogField,
                                options = uiState.value.citiesOptions,
                                isError = uiState.value.isCityError,
                                onOptionClick = onChangeCityClick,
                                labelText = "Город"
                            )
                        }
                    }

                    MoodTrackerButton(
                        onClick = showConfirmDeletingProfileDialog,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 24.dp)
                            .padding(bottom = 16.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.error
                        )
                    ) {
                        Text(
                            text = "Удалить профиль",
                            style = MaterialTheme.typography.bodyLarge,
                            modifier = Modifier.padding(vertical = 4.dp)
                        )
                    }
                    if (uiState.value.visibleState == ProfileUiState.VisibleState.DeleteProfileDialog) {
                        MoodTrackerDialog(
                            onClickConfirm = onDeleteProfileClick,
                            buttonTextConfirm = "Удалить",
                            buttonTextDismiss = "Отмена",
                            onClickDismiss = resetState,
                            onDismissRequest = resetState,
                            redConfirmButton = true,
                            title = "Вы действительно хотите удалить профиль?",
                        ) {
                            Text(
                                "После этого действия вы потеряете все сохраненные данные!"
                            )
                        }
                    }
                }
            }
        }
    }
}

@Preview
@Composable
private fun Preview() {
    MoodTrackerTheme {
        ProfileScreen(
            uiState = mutableStateOf(ProfileUiState()),
            onNameValueChange = {},
            onConfirmNameChange = {},
            onNameFieldChangeClick = {},
            onCityFieldChangeClick = {},
            onDateValueChange = {},
            onConfirmCityChange = {},
            onChangeCityClick = {},
            showDatePickerDialog = {},
            resetState = {},
            showConfirmDeletingProfileDialog = {},
            onDeleteProfileClick = {}
        )
    }
}
