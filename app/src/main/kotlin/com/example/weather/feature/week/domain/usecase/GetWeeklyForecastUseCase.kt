package com.example.weather.feature.week.domain.usecase

import com.example.weather.core.domain.model.DailyForecast
import com.example.weather.feature.week.data.WeeklyForecastRepositoryImpl
import javax.inject.Inject

class GetWeeklyForecastUseCase @Inject constructor(
    private val repository: WeeklyForecastRepositoryImpl
) {
    suspend operator fun invoke(cityName: String): Result<List<DailyForecast>> =
        repository.getWeeklyForecast(cityName)
}
