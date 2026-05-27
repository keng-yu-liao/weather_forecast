package com.example.weather.feature.today.data

import com.example.weather.core.domain.model.DailyForecast
import com.example.weather.core.domain.model.Weather
import com.example.weather.core.domain.repository.WeatherRepository
import com.example.weather.core.network.WeatherApiService
import com.example.weather.core.network.di.WeatherApiKey
import com.example.weather.feature.today.data.mapper.toDomain
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class TodayWeatherRepositoryImpl @Inject constructor(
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
        Result.failure(UnsupportedOperationException("Use WeeklyForecastRepositoryImpl"))
}
