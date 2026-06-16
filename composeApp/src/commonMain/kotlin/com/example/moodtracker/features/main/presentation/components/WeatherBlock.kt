package com.example.moodtracker.features.main.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.moodtracker.ui.components.MoodTrackerCard
import com.example.moodtracker.ui.theme.MoodTrackerTheme

@Composable
fun WeatherBlock(
    modifier: Modifier = Modifier,
    pressure: String?,
    humidity: String?,
    visibility: String?,
) {
    if (pressure != null || humidity != null || visibility != null) {
        MoodTrackerCard(
            modifier.fillMaxWidth(),
        ) {
            pressure?.let {
                CardItem(
                    title = "Давление",
                    value = "$pressure гПа",
                )
            }
            humidity?.let {
                CardItem(
                    title = "Влажность",
                    value = "$humidity%",
                )
            }
            visibility?.let {
                CardItem(
                    title = "Видимость",
                    value = "$visibility м",
                )
            }

        }
    }

}

@Composable
private fun CardItem(
    title: String,
    value: String,
) {
    Row(
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.fillMaxWidth(),
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleSmall,
            overflow = TextOverflow.Ellipsis,
            maxLines = 1,
            modifier = Modifier
                .padding(horizontal = 16.dp, vertical = 8.dp)
        )
        Text(
            text = value,
            style = MaterialTheme.typography.titleSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            overflow = TextOverflow.Ellipsis,
            maxLines = 1,
            modifier = Modifier.padding(end = 16.dp)
        )
    }
}


@Preview(showBackground = true)
@Composable
private fun Preview() {
    MoodTrackerTheme {
        WeatherBlock(
            pressure = "1013",
            humidity = "97",
            visibility = "1013",
        )
    }
}
