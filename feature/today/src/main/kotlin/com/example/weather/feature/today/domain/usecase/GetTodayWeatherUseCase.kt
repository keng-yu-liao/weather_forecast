package com.example.weather.feature.today.domain.usecase

import com.example.weather.core.domain.model.Weather
import com.example.weather.feature.today.data.TodayWeatherRepositoryImpl
import javax.inject.Inject

class GetTodayWeatherUseCase @Inject constructor(
    private val repository: TodayWeatherRepositoryImpl
) {
    suspend operator fun invoke(cityName: String): Result<Weather> = repository.getCurrentWeather(cityName)
}
