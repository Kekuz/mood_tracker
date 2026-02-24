package com.example.moodtracker.features.main.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.moodtracker.features.main.domain.Emotion
import com.example.moodtracker.ui.components.MoodTrackerCard
import com.example.moodtracker.ui.theme.MoodTrackerTheme

@Composable
fun EmotionChooser(
    modifier: Modifier = Modifier,
    currentChosenEmotion: Emotion?,
    onChooseClick: (Emotion) -> Unit,
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.Center
    ) {
        Emotion.entries.forEachIndexed { index, emotion ->
            ChooserItem(
                modifier = Modifier.then(
                    if (index != Emotion.entries.size - 1) {
                        Modifier.padding(end = 8.dp)
                    } else {
                        Modifier
                    }
                ),
                emotion = emotion,
                isChosen = emotion == currentChosenEmotion,
                onChooseClick = { onChooseClick(emotion) }
            )
        }
    }
}

@Composable
private fun ChooserItem(
    modifier: Modifier = Modifier,
    onChooseClick: () -> Unit,
    isChosen: Boolean,
    emotion: Emotion,
) {
    MoodTrackerCard(
        modifier = modifier,
        onClick = onChooseClick,
        containerColor = if (isChosen) {
            MaterialTheme.colorScheme.primary
        } else {
            MaterialTheme.colorScheme.surface
        },
        shape = RoundedCornerShape(14.dp)
    ) {
        EmotionImage(
            modifier = Modifier.padding(10.dp).size(40.dp),
            emotion = emotion
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun Preview() {
    MoodTrackerTheme {
        EmotionChooser(
            onChooseClick = {},
            currentChosenEmotion = Emotion.ANGER
        )
    }
}
