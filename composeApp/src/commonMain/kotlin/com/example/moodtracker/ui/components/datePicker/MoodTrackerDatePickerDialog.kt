package com.example.moodtracker.ui.components.datePicker

import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDefaults
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.DatePickerState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable

@Composable
@OptIn(ExperimentalMaterial3Api::class)
fun MoodTrackerDatePickerDialog(
    onResetState: () -> Unit,
    onDateValueChange: (Long?) -> Unit,
    state: DatePickerState,
) {
    DatePickerDialog(
        onDismissRequest = onResetState,
        confirmButton = {
            TextButton(
                onClick = {
                    onDateValueChange(state.selectedDateMillis)
                    onResetState()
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
            state = state,
            colors = DatePickerDefaults.colors(
                containerColor = MaterialTheme.colorScheme.background
            )
        )
    }
}