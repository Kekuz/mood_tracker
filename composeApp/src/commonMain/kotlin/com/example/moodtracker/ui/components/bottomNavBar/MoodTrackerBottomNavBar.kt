package com.example.moodtracker.ui.components.bottomNavBar

import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.moodtracker.features.home.navigation.navigateToNavItem
import com.example.moodtracker.ui.theme.MoodTrackerTheme
import org.jetbrains.compose.resources.painterResource

@Composable
fun MoodTrackerNavBar(
    navController: NavController
) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val bottomNavItems = BottomNavItems.entries.toList()

    NavigationBar(
        tonalElevation = 0.dp,
        containerColor = MaterialTheme.colorScheme.surface
    ) {
        bottomNavItems.forEach { navItem ->
            NavigationBarItem(
                selected = currentRoute == navItem.route,
                onClick = { navController.navigateToNavItem(navItem.route) },
                icon = {
                    Icon(
                        painter = painterResource(navItem.icon) ,
                        contentDescription = null,
                    )
                },
                label = { Text(text = navItem.label) },
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun Preview() {
    MoodTrackerTheme {
        val navController = rememberNavController()
        MoodTrackerNavBar(
            navController = navController
        )
    }
}
