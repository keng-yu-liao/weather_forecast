package com.example.weather.feature.week.presentation

import com.example.weather.core.domain.model.DailyForecast

data class WeeklyForecastUiState(
    val isLoading: Boolean = false,
    val forecasts: List<DailyForecast> = emptyList(),
    val errorMessage: String? = null
)
