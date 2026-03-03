package com.example.moodtracker.features.graphics.presentation.composables

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import com.example.moodtracker.core.createRange
import com.example.moodtracker.features.graphics.domain.WeeklyTrendPoint
import com.example.moodtracker.features.main.domain.emotion.Emotion
import com.example.moodtracker.features.main.domain.emotion.getBitmapImage
import com.example.moodtracker.ui.components.MoodTrackerCard
import com.example.moodtracker.ui.theme.MoodTrackerTheme
import kotlin.math.roundToInt

@Composable
fun EmotionalTrendBlock(
    modifier: Modifier = Modifier,
    data: List<WeeklyTrendPoint>,
    minValue: Float,
    maxValue: Float,
) {
    MoodTrackerCard(modifier = modifier) {
        Column(
            modifier = Modifier
                .padding(16.dp)
        ) {

            Text(
                text = "Общий эмоциональный тренд",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            LineChart(
                data = data,
                minValue = minValue,
                maxValue = maxValue,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 36.dp)
                    .height(180.dp)
                    .padding(horizontal = 16.dp)
                    .padding(start = 24.dp)
            )
            Text(
                text = "Тренд: " + when {
                    data.last().temperature > data.first().temperature -> "рост"
                    data.last().temperature < data.first().temperature -> "падение"
                    else -> "стабильность"
                },
                style = MaterialTheme.typography.titleMedium
            )
        }
    }
}

@Composable
fun LineChart(
    data: List<WeeklyTrendPoint>,
    minValue: Float,
    maxValue: Float,
    modifier: Modifier = Modifier
) {
    val textMeasurer = rememberTextMeasurer()
    val dataImages = data.map { it.emotion.getBitmapImage() }
    val primaryColor = MaterialTheme.colorScheme.primary
    val onBackgroundColor = MaterialTheme.colorScheme.onBackground
    val smileImageScale = 0.5f

    val textStyle =
        MaterialTheme.typography.bodyMedium.copy(color = MaterialTheme.colorScheme.onBackground)

    Canvas(modifier = modifier) {
        if (data.isEmpty()) return@Canvas

        val widthStep = size.width / (data.size - 1)
        val heightRange = maxValue - minValue

        val verticalPadding = size.height * 0.05f

        val points = data.mapIndexed { index, item ->
            val x = index * widthStep
            val normalized =
                (item.temperature - minValue) / heightRange
            val y = size.height - (normalized * size.height)
            Offset(x, y)
        }

        val sizeT = 16f
        drawPath(Path().apply {
            moveTo(size.width, size.height - sizeT)
            lineTo(size.width + sizeT, size.height)
            lineTo(size.width, size.height + sizeT)
            close()
        }, Color.Black)

        drawPath(Path().apply {
            moveTo(0f, 0f)
            lineTo(-sizeT, sizeT)
            lineTo(sizeT, sizeT)
            close()
        }, Color.Black)

        drawLine(
            color = onBackgroundColor,
            start = Offset(0f, size.height),
            end = Offset(widthStep * (data.size - 1), size.height),
            strokeWidth = 6f
        )

        drawLine(
            color = onBackgroundColor,
            start = Offset(0f, 0f),
            end = Offset(0f, size.height),
            strokeWidth = 4f
        )
        val valueRange = createRange(minValue, maxValue, 5)
        val horizontalValuePadding = size.width * 0.13f
        valueRange.forEachIndexed { index, value ->
            val heightStep = size.height / (valueRange.size - 1)
            val textLayoutResult = textMeasurer.measure(
                text = ((value * 10).roundToInt() / 10.0).toString(),
                style = textStyle
            )
            drawText(
                textLayoutResult = textLayoutResult,
                topLeft = Offset(
                    -horizontalValuePadding,
                    (index * heightStep) - (textLayoutResult.size.height / 2)
                )
            )
        }

        for (i in 0 until points.size - 1) {
            drawLine(
                color = primaryColor,
                start = points[i],
                end = points[i + 1],
                strokeWidth = 8f
            )
        }

        points.forEachIndexed { index, point ->
            val textLayoutResult = textMeasurer.measure(
                text = data[index].dayLabel,
                style = textStyle
            )
            drawText(
                textLayoutResult = textLayoutResult,
                topLeft = Offset(
                    point.x - (textLayoutResult.size.width / 2),
                    size.height + verticalPadding
                )
            )
            val image = dataImages[index]

            val dstWidth = (image.width * smileImageScale).toInt()
            val dstHeight = (image.height * smileImageScale).toInt()
            drawImage(
                image = dataImages[index],
                dstSize = IntSize(dstWidth, dstHeight),
                dstOffset = IntOffset(
                    x = (point.x - (dstWidth / 2)).toInt(),
                    y = (point.y - (dstHeight / 2)).toInt()
                )
            )
        }
    }
}

@Composable
@Preview(showBackground = true)
private fun Preview() {
    MoodTrackerTheme {
        EmotionalTrendBlock(
            data = listOf(
                WeeklyTrendPoint("Пн", 3.2f, Emotion.HAPPINESS),
                WeeklyTrendPoint("Вт", 3.8f, Emotion.ANGER),
                WeeklyTrendPoint("Ср", 1f, Emotion.NEUTRAL),
                WeeklyTrendPoint("Чт", 5f, Emotion.HAPPINESS),
                WeeklyTrendPoint("Пт", 4.3f, Emotion.ANXIETY),
                WeeklyTrendPoint("Сб", 3.0f, Emotion.NEUTRAL),
                WeeklyTrendPoint("Вс", 3.7f, Emotion.SADNESS),
            ),
            minValue = 1f,
            maxValue = 5f
        )
    }
}