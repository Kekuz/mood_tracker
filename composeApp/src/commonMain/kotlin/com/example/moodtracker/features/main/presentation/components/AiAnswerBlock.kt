package com.example.moodtracker.features.main.presentation.components

import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.moodtracker.ui.components.MoodTrackerCard
import com.example.moodtracker.ui.theme.MoodTrackerTheme
import kotlinx.coroutines.delay
import kotlin.random.Random

@Composable
fun AiAnswerBlock(
    modifier: Modifier = Modifier,
    animate: Boolean,
    text: String?,
    onAnimationEnded: () -> Unit,
) {
    if (text.isNullOrBlank()) return

    val words = remember(text) {
        text.trim().split(Regex("\\s+"))
    }

    var visibleWords by remember { mutableIntStateOf(0) }

    LaunchedEffect(animate, words) {
        if (!animate) {
            visibleWords = words.size
            return@LaunchedEffect
        }

        visibleWords = 0
        words.forEachIndexed { index, _ ->
            delay(Random.nextLong(160,200))
            visibleWords = index + 1
        }
        onAnimationEnded()
    }


    MoodTrackerCard(modifier) {
        Text(
            text = "Совет от нейросети:",
            style = MaterialTheme.typography.titleSmall,
            modifier = Modifier.padding(
                bottom = 8.dp,
                start = 16.dp,
                top = 10.dp
            )
        )

        FlowRow(
            modifier = Modifier
                .padding(horizontal = 16.dp)
                .padding(bottom = 10.dp)
        ) {
            words.take(visibleWords).forEach { word ->
                Text("$word ")
            }
        }
    }
}

@Composable
@Preview
private fun Preview() {
    MoodTrackerTheme {
        AiAnswerBlock(
            modifier = Modifier.fillMaxWidth(),
            animate = true,
            onAnimationEnded = {},
            text = "Понимаю, как тяжело сейчас, и ваш опыт полностью важен. Давайте вместе сделаем несколько медленных вдохов и выдох, чтобы немного успокоить мысли. Если захотите поговорить ещё, я всегда рядом."
        )
    }
}