package com.example.moodtracker.features.main.data.local.weather

import co.touchlab.kermit.Logger
import com.example.moodtracker.features.main.domain.weather.WeatherLocalDataSource
import com.example.moodtracker.features.main.domain.weather.WeatherModel
import com.example.moodtracker.features.main.domain.weather.toWeatherDbModel
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.datetime.LocalDate

class WeatherLocalDataSourceImpl(
    private val dao: WeatherDao,
) : WeatherLocalDataSource {
    override suspend fun upsertWeather(model: WeatherModel) {
        val oldWeather = dao.getWeather(model.date.toString()).first()
        if (oldWeather != null) {
            dao.saveWeather(model.toWeatherDbModel().copy(id = oldWeather.id))
            Logger.d { "Weather was updated for ${model.date}" }
        } else {
            dao.saveWeather(model.toWeatherDbModel())
            Logger.d { "Weather for ${model.date} is saved" }
        }
    }


    override fun getWeather(date: LocalDate) =
        dao.getWeather(date.toString()).map { it?.toWeatherModel() }

    override suspend fun upsertWeather(weather: List<WeatherModel>) =
        dao.upsertWeather(weather.map { it.toWeatherDbModel() })
}
