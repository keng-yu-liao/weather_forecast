package com.example.weather.feature.week.data

import com.example.weather.core.domain.model.DailyForecast
import com.example.weather.core.domain.model.Weather
import com.example.weather.core.domain.repository.WeatherRepository
import com.example.weather.core.network.WeatherApiService
import com.example.weather.core.network.di.WeatherApiKey
import com.example.weather.feature.week.data.mapper.toDailyForecasts
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class WeeklyForecastRepositoryImpl @Inject constructor(
    private val apiService: WeatherApiService,
    @WeatherApiKey private val apiKey: String
) : WeatherRepository {

    override suspend fun getCurrentWeather(cityName: String): Result<Weather> =
        Result.failure(UnsupportedOperationException("Use TodayWeatherRepositoryImpl"))

    override suspend fun getWeeklyForecast(cityName: String): Result<List<DailyForecast>> =
        withContext(Dispatchers.IO) {
            runCatching {
                apiService.getFiveDayForecast(cityName, apiKey).toDailyForecasts()
            }
        }
}
