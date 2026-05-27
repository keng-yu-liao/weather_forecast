package com.example.weather.core.domain.repository

import com.example.weather.core.domain.model.DailyForecast
import com.example.weather.core.domain.model.Weather

interface WeatherRepository {
    suspend fun getCurrentWeather(cityName: String): Result<Weather>
    suspend fun getWeeklyForecast(cityName: String): Result<List<DailyForecast>>
}
