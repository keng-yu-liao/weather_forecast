package com.example.weather.core.network

import com.example.weather.core.network.dto.ForecastResponseDto
import com.example.weather.core.network.dto.WeatherResponseDto
import retrofit2.http.GET
import retrofit2.http.Query

interface WeatherApiService {
    @GET("data/2.5/weather")
    suspend fun getCurrentWeather(
        @Query("q") cityName: String
    ): WeatherResponseDto

    @GET("data/2.5/forecast")
    suspend fun getFiveDayForecast(
        @Query("q") cityName: String,
        @Query("cnt") count: Int = 40
    ): ForecastResponseDto
}
