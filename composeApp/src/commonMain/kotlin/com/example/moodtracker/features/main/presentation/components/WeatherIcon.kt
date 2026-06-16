package com.example.moodtracker.features.main.presentation.components

import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import moodtracker.composeapp.generated.resources.Res
import moodtracker.composeapp.generated.resources.ic_01d
import moodtracker.composeapp.generated.resources.ic_01n
import moodtracker.composeapp.generated.resources.ic_02d
import moodtracker.composeapp.generated.resources.ic_02n
import moodtracker.composeapp.generated.resources.ic_03d04d
import moodtracker.composeapp.generated.resources.ic_09d
import moodtracker.composeapp.generated.resources.ic_10d
import moodtracker.composeapp.generated.resources.ic_10n
import moodtracker.composeapp.generated.resources.ic_11d
import moodtracker.composeapp.generated.resources.ic_13d
import moodtracker.composeapp.generated.resources.ic_50d
import org.jetbrains.compose.resources.painterResource

@Composable
fun WeatherIcon(
    iconName: String,
    modifier: Modifier = Modifier,
) {
    val iconDrawable = getIcon(iconName)
    iconDrawable?.let {
        Icon(
            painter = painterResource(iconDrawable),
            contentDescription = "weather icon",
            tint = MaterialTheme.colorScheme.primary,
            modifier = modifier
        )
    }

}

private fun getIcon(iconName: String) = when (iconName) {
    "01d" -> Res.drawable.ic_01d
    "01n" -> Res.drawable.ic_01n
    "02d" -> Res.drawable.ic_02d
    "02n" -> Res.drawable.ic_02n
    "03d", "03n", "04d", "04n" -> Res.drawable.ic_03d04d
    "09d", "09n" -> Res.drawable.ic_09d
    "10d" -> Res.drawable.ic_10d
    "10n" -> Res.drawable.ic_10n
    "11d", "11n" -> Res.drawable.ic_11d
    "13d", "13n" -> Res.drawable.ic_13d
    "50d", "50n" -> Res.drawable.ic_50d
    else -> null
}
