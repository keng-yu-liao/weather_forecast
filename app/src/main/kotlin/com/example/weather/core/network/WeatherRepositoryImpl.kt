package com.example.weather.core.network

import com.example.weather.core.domain.model.DailyForecast
import com.example.weather.core.domain.model.Weather
import com.example.weather.core.domain.repository.WeatherRepository
import com.example.weather.core.network.mapper.toDailyForecasts
import com.example.weather.core.network.mapper.toDomain
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

class WeatherRepositoryImpl @Inject constructor(
    private val apiService: WeatherApiService,
    @WeatherApiKey private val apiKey: String
) : WeatherRepository {

    override suspend fun getCurrentWeather(cityName: String): Result<Weather> =
        withContext(Dispatchers.IO) {
            runCatching {
                apiService.getCurrentWeather(cityName, apiKey).toDomain()
            }
        }

    override suspend fun getWeeklyForecast(cityName: String): Result<List<DailyForecast>> =
        withContext(Dispatchers.IO) {
            runCatching {
                apiService.getFiveDayForecast(cityName, apiKey).toDailyForecasts()
            }
        }
}
