package com.example.moodtracker.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.moodtracker.ui.theme.MoodTrackerTheme

@Composable
fun MoodTrackerDialog(
    modifier: Modifier = Modifier,
    onClickConfirm: () -> Unit = {},
    buttonTextConfirm: String? = null,
    onClickDismiss: () -> Unit = {},
    onDismissRequest: () -> Unit = {},
    buttonTextDismiss: String? = null,
    title: String,
    redConfirmButton: Boolean = false,
    body: @Composable (() -> Unit)? = null,
) {
    AlertDialog(
        modifier = modifier,
        onDismissRequest = { onDismissRequest() },
        containerColor = MaterialTheme.colorScheme.surface,
        confirmButton = {
            buttonTextConfirm?.let {
                Text(
                    modifier = Modifier
                        .clip(shape = RoundedCornerShape(20.dp))
                        .clickable { onClickConfirm() }
                        .padding(all = 8.dp),
                    text = it,
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.W500,
                    color = if (redConfirmButton){
                        MaterialTheme.colorScheme.error
                    }else{
                        MaterialTheme.colorScheme.primary
                    }
                )
            }
        },
        dismissButton = {
            buttonTextDismiss?.let {
                Text(
                    modifier = Modifier
                        .clip(shape = RoundedCornerShape(20.dp))
                        .clickable { onClickDismiss() }
                        .padding(all = 8.dp),
                    text = it,
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.W500,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        },
        title = {
            Text(
                text = title,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Normal,
                color = MaterialTheme.colorScheme.onSurface,
                textAlign = TextAlign.Center
            )
        },
        text = body,
        tonalElevation = 0.dp,
    )
}

@Preview
@Composable
fun CrewAppDialogPreview() {
    MoodTrackerTheme {
        MoodTrackerDialog(
            title = "Добро пожаловать!",
            buttonTextConfirm = "Продолжить",
            buttonTextDismiss = "Отмена",
            body = { Text("Мы рады вас видеть в нашем приложении!") }
        )
    }
}
