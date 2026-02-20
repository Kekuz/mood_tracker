package com.example.moodtracker

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.moodtracker.core.AppDatabase
import com.example.moodtracker.features.ProfileDbModel
import com.example.moodtracker.theme.MoodTrackerTheme
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.launch
import org.koin.compose.koinInject
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@OptIn(ExperimentalUuidApi::class)
@Composable
fun App() {
    val navController = rememberNavController()
    val appDatabase = koinInject<AppDatabase>()

    val dao = remember { appDatabase.profileDao() }



    MoodTrackerTheme {
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .statusBarsPadding(),
        ) {
            Column {
                Text(
                    text = Greeting().greet()
                )
                val scope = CoroutineScope(Dispatchers.IO)
                Button(
                    onClick = {
                        scope.launch {
                            dao.saveProfile(
                                ProfileDbModel(
                                    id = "1",
                                    name = "Антон",
                                    surname = "Е"
                                )
                            )
                        }

                    }
                ){
                    Text("put")
                }

                Button(
                    onClick = {
                        scope.launch {
                            val profile = dao.getProfile("1")
                            println(profile)
                        }

                    }
                ){
                    Text("get")
                }
            }


            val currentBackStackEntry by navController.currentBackStackEntryAsState()
        }
    }
}
