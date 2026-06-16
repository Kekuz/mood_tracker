package com.example.moodtracker.features.main.presentation.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.StartOffset
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.moodtracker.ui.theme.MoodTrackerTheme

@Composable
fun LoadingDots(
    modifier: Modifier = Modifier,
    dotSize: Dp = 8.dp,
    jumpHeight: Dp = 6.dp,
    space: Dp = 6.dp,
    color: Color = MaterialTheme.colorScheme.primary
) {
    val transition = rememberInfiniteTransition(label = "dots")

    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center
    ){
        Row(
            modifier = Modifier.padding(top = jumpHeight),
            horizontalArrangement = Arrangement.spacedBy(space),
            verticalAlignment = Alignment.CenterVertically
        ) {
            repeat(3) { index ->
                val offsetY by transition.animateFloat(
                    initialValue = 0f,
                    targetValue = -jumpHeight.value,
                    animationSpec = infiniteRepeatable(
                        animation = tween(
                            durationMillis = 350,
                            easing = FastOutSlowInEasing
                        ),
                        repeatMode = RepeatMode.Reverse,
                        initialStartOffset = StartOffset(index * 120)
                    ),
                    label = "dot$index"
                )

                Box(
                    modifier = Modifier
                        .size(dotSize)
                        .offset(y = offsetY.dp)
                        .clip(CircleShape)
                        .background(color)
                )
            }
        }
    }

}

@Composable
@Preview
private fun Preview(){
    MoodTrackerTheme {
        LoadingDots()
    }
}
