package com.example.moodtracker.ui.components.bottomNavBar

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Description
import com.example.moodtracker.features.graphics.navigation.GraphicsScreen
import com.example.moodtracker.features.main.navigation.MainScreen
import com.example.moodtracker.features.profile.navigation.ProfileScreen
import moodtracker.composeapp.generated.resources.Res
import moodtracker.composeapp.generated.resources.ic_graphics
import moodtracker.composeapp.generated.resources.ic_location
import moodtracker.composeapp.generated.resources.ic_main_screen
import moodtracker.composeapp.generated.resources.ic_profile
import org.jetbrains.compose.resources.DrawableResource

enum class BottomNavItems(
    val icon: DrawableResource,
    val label: String,
    val route: String,
) {
    GraphicsNavItem(
        icon = Res.drawable.ic_graphics,
        label = "Статистика",
        route = GraphicsScreen::class.qualifiedName ?: "",
    ),
    MainNavItem(
        icon = Res.drawable.ic_main_screen,
        label = "Главный",
        route = MainScreen::class.qualifiedName ?: "",
    ),
    ProfileNavItem(
        icon = Res.drawable.ic_profile,
        label = "Профиль",
        route = ProfileScreen::class.qualifiedName ?: "",
    )
}
