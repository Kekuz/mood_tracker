package com.example.moodtracker.ui.components.bottomNavBar

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.Description
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.moodtracker.features.graphics.navigation.GraphicsScreen
import com.example.moodtracker.features.main.navigation.MainScreen
import com.example.moodtracker.features.profile.navigation.ProfileScreen

enum class BottomNavItems(
    val icon: ImageVector,
    val label: String,
    val route: String,
) {
    CalendarNavItem(
        icon = Icons.Default.CalendarToday,
        label = "Статистика",
        route = GraphicsScreen::class.qualifiedName ?: "",
    ),
    LibraryNavItem(
        icon = Icons.Default.Description,
        label = "Главный",
        route = MainScreen::class.qualifiedName ?: "",
    ),
    ProfileNavItem(
        icon = Icons.Default.AccountCircle,
        label = "Профиль",
        route = ProfileScreen::class.qualifiedName ?: "",
    )
}
