package com.example.moodtracker.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.moodtracker.ui.theme.MoodTrackerTheme

@Composable
fun MoodTrackerCardElement(
    modifier: Modifier = Modifier,
    title: String,
    value: String,
    onClick: (() -> Unit)? = null,
) {
    if (onClick == null) {
        MoodTrackerCard(
            modifier = modifier
        ) {
            CardBody(
                title = title,
                value = value,
            )
        }
    } else {
        MoodTrackerCard(
            modifier = modifier,
            onClick = onClick,
        ) {
            CardBody(
                title = title,
                value = value,
            )
        }
    }
}

@Composable
private fun CardBody(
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
                .padding(horizontal = 16.dp, vertical = 16.dp)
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

@Composable
fun MoodTrackerCard(
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
    shape: Shape = CardDefaults.shape,
    containerColor: Color = MaterialTheme.colorScheme.surface,
    content: @Composable (ColumnScope.() -> Unit)
) {
    if (onClick == null) {
        Card(
            shape = shape,
            modifier = modifier,
            elevation = CardDefaults.elevatedCardElevation(
                defaultElevation = 4.dp
            ),
            colors = CardDefaults.cardColors(
                containerColor = containerColor
            )
        ) {
            content()
        }
    } else {
        Card(
            shape = shape,
            onClick = onClick,
            modifier = modifier,
            elevation = CardDefaults.elevatedCardElevation(
                defaultElevation = 4.dp
            ),
            colors = CardDefaults.cardColors(
                containerColor = containerColor
            )
        ) {
            content()
        }
    }
}

@Composable
@Preview
private fun Preview() {
    MoodTrackerTheme {
        MoodTrackerCardElement(
            title = "Имя",
            value = "Пепе",
            onClick = {},
        )
    }
}