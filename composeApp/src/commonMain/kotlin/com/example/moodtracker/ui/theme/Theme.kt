package com.example.moodtracker.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColorScheme = lightColorScheme(
    primary = md_theme_light_primary,
    onPrimary = md_theme_light_onPrimary,
    primaryContainer = md_theme_light_primaryContainer,
    onPrimaryContainer = md_theme_light_onPrimaryContainer,
    secondary = md_theme_light_secondary,
    onSecondary = md_theme_light_onSecondary,
    outline = md_theme_light_outline,
    background = md_theme_light_background
)
private val DarkColorScheme = darkColorScheme(
    primary = md_theme_light_onPrimary,
    onPrimary = md_theme_light_primary,
    primaryContainer = md_theme_light_onPrimaryContainer,
    onPrimaryContainer = md_theme_light_primaryContainer,
    secondary = md_theme_light_onSecondary,
    onSecondary = md_theme_light_secondary,
    outline = md_theme_light_outline,
    background = md_theme_dark_background
)

@Composable
fun MoodTrackerTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme =
        if (darkTheme) DarkColorScheme
        else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = getTypography(),
        content = content,
    )
}
