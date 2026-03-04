package com.example.moodtracker.core

import androidx.room.ConstructedBy
import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.RoomDatabaseConstructor
import androidx.room.TypeConverters
import androidx.sqlite.SQLiteDriver
import com.example.moodtracker.features.main.data.local.emotion.EmotionDao
import com.example.moodtracker.features.main.data.local.emotion.EmotionDbModel
import com.example.moodtracker.features.main.data.local.filling.FillingDao
import com.example.moodtracker.features.main.data.local.filling.FillingDbModel
import com.example.moodtracker.features.main.data.local.weather.WeatherDao
import com.example.moodtracker.features.main.data.local.weather.WeatherDbModel
import com.example.moodtracker.features.profile.data.ProfileDao
import com.example.moodtracker.features.profile.data.ProfileDbModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO

@Database(
    entities = [
        ProfileDbModel::class,
        WeatherDbModel::class,
        EmotionDbModel::class,
        FillingDbModel::class,
    ],
    version = 1,
    exportSchema = false
)
@TypeConverters(DatabaseTypeConverters::class)
@ConstructedBy(AppDatabaseConstructor::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun profileDao(): ProfileDao
    abstract fun weatherDao(): WeatherDao
    abstract fun emotionDao(): EmotionDao
    abstract fun fillingDao(): FillingDao
}

expect object AppDatabaseConstructor : RoomDatabaseConstructor<AppDatabase> {
    override fun initialize(): AppDatabase
}

expect val platformDriver: SQLiteDriver

fun getRoomDatabase(
    builder: RoomDatabase.Builder<AppDatabase>
): AppDatabase {
    return builder
        .setDriver(platformDriver)
        .setQueryCoroutineContext(Dispatchers.IO)
        .build()
}
