package com.example.moodtracker.features.main.data.local

import co.touchlab.kermit.Logger
import com.example.moodtracker.features.main.domain.WeatherDataLocalDataSource
import com.example.moodtracker.features.main.domain.WeatherModel
import com.example.moodtracker.features.main.domain.toWeatherDbModel
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

class WeatherDataLocalDataSourceImpl(
    private val dao: WeatherDao,
) : WeatherDataLocalDataSource {
    override suspend fun saveWeather(model: WeatherModel) {
        val oldWeather = dao.getWeather(model.date.toString()).first()
        if (oldWeather != null) {
            dao.saveWeather(model.toWeatherDbModel().copy(id = oldWeather.id))
            Logger.d { "Weather was updated for ${model.date}" }
        } else {
            dao.saveWeather(model.toWeatherDbModel())
            Logger.d { "Weather for ${model.date} is saved" }
        }
    }


    override fun getWeather(date: String) =
        dao.getWeather(date).map { it?.toWeatherModel() }
}
