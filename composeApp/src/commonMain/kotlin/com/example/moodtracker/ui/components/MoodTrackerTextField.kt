package com.example.moodtracker.ui.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.moodtracker.ui.theme.MoodTrackerTheme

@Composable
fun MoodTrackerTextField(
    modifier: Modifier = Modifier,
    value: String,
    onValueChange: (String) -> Unit,
    isError: Boolean = false,
    labelText: String? = null,
    errorHint: String? = null,
    enabled: Boolean = true,
    singleLine: Boolean = true,
    readOnly: Boolean = false,
    disabledWithDefaultColors: Boolean = false,
    trailingIcon: @Composable (() -> Unit)? = null,
) {
    OutlinedTextField(
        value = value,
        singleLine = singleLine,
        enabled = enabled && !disabledWithDefaultColors,
        onValueChange = onValueChange,
        isError = isError,
        readOnly = readOnly,
        colors = OutlinedTextFieldDefaults.colors(
            disabledBorderColor = if (disabledWithDefaultColors) {
                MaterialTheme.colorScheme.outline
            } else {
                MaterialTheme.colorScheme.outline.copy(alpha = 0.38f)
            },
            disabledTextColor = if (disabledWithDefaultColors) {
                MaterialTheme.colorScheme.onSurface
            } else {
                MaterialTheme.colorScheme.onSurface.copy(alpha = 0.38f)
            },
            disabledLabelColor = if (disabledWithDefaultColors) {
                MaterialTheme.colorScheme.onSurface
            } else {
                MaterialTheme.colorScheme.onSurface.copy(alpha = 0.38f)
            },
            unfocusedBorderColor = MaterialTheme.colorScheme.outline,
            focusedBorderColor = MaterialTheme.colorScheme.primary
        ),
        label = {
            labelText?.let {
                Text(
                    text = labelText,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.outline
                )
            }
        },
        supportingText = {
            if (isError && errorHint != null) {
                Text(
                    text = errorHint,
                    style = MaterialTheme.typography.bodySmall,
                )
            }
        },
        shape = RoundedCornerShape(16.dp),
        modifier = modifier
            .fillMaxWidth(),
        trailingIcon = {
            if (trailingIcon != null) {
                trailingIcon.invoke()
            } else if (isError) {
                Icon(
                    imageVector = Icons.Outlined.Info,
                    tint = MaterialTheme.colorScheme.error,
                    contentDescription = null
                )
            }
        },
    )
}

@Preview(showBackground = true)
@Composable
private fun Preview() {
    MoodTrackerTheme {
        MoodTrackerTextField(
            value = "",
            onValueChange = {},
            labelText = "Логин",
            isError = false
        )
    }
}
