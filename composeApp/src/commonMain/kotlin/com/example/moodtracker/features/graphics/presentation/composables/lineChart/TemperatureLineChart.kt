package com.example.moodtracker.features.graphics.presentation.composables.lineChart

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.text.TextMeasurer
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import com.example.moodtracker.core.createRange
import com.example.moodtracker.features.graphics.domain.LineChartDayPoint
import com.example.moodtracker.features.main.domain.emotion.Emotion
import com.example.moodtracker.features.main.domain.emotion.getBitmapImage
import com.example.moodtracker.ui.theme.MoodTrackerTheme
import kotlin.math.roundToInt

@Composable
fun TemperatureLineChart(
    data: List<LineChartDayPoint>,
    minValue: Float,
    maxValue: Float,
    modifier: Modifier = Modifier
) {
    val textMeasurer = rememberTextMeasurer()
    val dataImages = data.map { it.emotion.getBitmapImage() }
    val primaryColor = MaterialTheme.colorScheme.primary
    val onBackgroundColor = MaterialTheme.colorScheme.onBackground
    val textStyle = MaterialTheme.typography.bodyMedium.copy(color = onBackgroundColor)

    Canvas(modifier = modifier) {
        if (data.isEmpty()) return@Canvas

        val widthStep = if (data.size > 1) {
            size.width / (data.size - 1)
        } else 0f

        val heightRange = (maxValue - minValue).takeIf { it != 0f } ?: 1f

        val points = calculateGraphicPoints(
            data = data,
            widthStep = widthStep,
            minValue = minValue,
            heightRange = heightRange,
        )

        drawArrows(
            color = onBackgroundColor
        )

        drawAxes(
            color = onBackgroundColor,
            widthStep = widthStep,
            data = data,
        )

        dropNumbersOnYAxis(
            minValue = minValue,
            maxValue = maxValue,
            textMeasurer = textMeasurer,
            textStyle = textStyle,
        )

        drowConnectingLines(
            points = points,
            color = primaryColor,
        )

        drawEmotionAndWeekdaysOnXAxis(
            points = points,
            textMeasurer = textMeasurer,
            data = data,
            textStyle = textStyle,
            dataImages = dataImages,
        )
    }
}

/**
 * Отрисовка осей графика
 */
private fun DrawScope.drawAxes(
    color: Color,
    widthStep: Float,
    data: List<LineChartDayPoint>
) {
    drawLine(
        color = color,
        start = Offset(0f, size.height),
        end = Offset(widthStep * (data.size - 1), size.height),
        strokeWidth = 6f
    )

    drawLine(
        color = color,
        start = Offset(0f, 0f),
        end = Offset(0f, size.height),
        strokeWidth = 4f
    )
}

/**
 * Отрисовка стерлок на осях графика
 */
private fun DrawScope.drawArrows(color: Color) {
    val arrowSize = 16f
    drawPath(Path().apply {
        moveTo(size.width, size.height - arrowSize)
        lineTo(size.width + arrowSize, size.height)
        lineTo(size.width, size.height + arrowSize)
        close()
    }, color)

    drawPath(Path().apply {
        moveTo(0f, 0f)
        lineTo(-arrowSize, arrowSize)
        lineTo(arrowSize, arrowSize)
        close()
    }, color)
}

/**
 * Расчёт точки графика
 */
private fun DrawScope.calculateGraphicPoints(
    data: List<LineChartDayPoint>,
    widthStep: Float,
    minValue: Float,
    heightRange: Float
): List<Offset> {
    return data.mapIndexed { index, item ->
        val x = index * widthStep
        val normalized =
            (item.temperature - minValue) / heightRange
        val y = size.height - (normalized * size.height)
        Offset(x, y)
    }
}

/**
 * Отрисовка цифр на оси Y
 */
private fun DrawScope.dropNumbersOnYAxis(
    minValue: Float,
    maxValue: Float,
    textMeasurer: TextMeasurer,
    textStyle: TextStyle,
) {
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
}

/**
 * Соединение точек на графике линиями
 */
private fun DrawScope.drowConnectingLines(
    points: List<Offset>,
    color: Color,
) {
    for (i in 0 until points.size - 1) {
        drawLine(
            color = color,
            start = points[i],
            end = points[i + 1],
            strokeWidth = 8f
        )
    }
}

/**
 * Отрисовка точек на графике (картинок эмоций) и дней недели на оси X
 */
private fun DrawScope.drawEmotionAndWeekdaysOnXAxis(
    points: List<Offset>,
    textMeasurer: TextMeasurer,
    data: List<LineChartDayPoint>,
    textStyle: TextStyle,
    dataImages: List<ImageBitmap>,
) {
    val verticalPadding = size.height * 0.05f
    val smileImageScale = 0.5f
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


@Composable
@Preview(showBackground = true)
private fun Preview() {
    MoodTrackerTheme {
        TemperatureLineChart(
            data = listOf(
                LineChartDayPoint("Пн", 3.2f, Emotion.HAPPINESS),
                LineChartDayPoint("Вт", 3.8f, Emotion.ANGER),
                LineChartDayPoint("Ср", 1f, Emotion.NEUTRAL),
                LineChartDayPoint("Чт", 5f, Emotion.HAPPINESS),
                LineChartDayPoint("Пт", 4.3f, Emotion.ANXIETY),
                LineChartDayPoint("Сб", 3.0f, Emotion.NEUTRAL),
                LineChartDayPoint("Вс", 3.7f, Emotion.SADNESS),
            ),
            minValue = 1f,
            maxValue = 5f,
            modifier = Modifier
                .fillMaxWidth()
                .padding(50.dp)
                .height(180.dp)
        )
    }
}