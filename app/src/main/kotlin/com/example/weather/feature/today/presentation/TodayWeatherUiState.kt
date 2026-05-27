package com.example.weather.feature.today.presentation

import com.example.weather.core.domain.model.Weather

data class TodayWeatherUiState(
    val isLoading: Boolean = false,
    val weather: Weather? = null,
    val errorMessage: String? = null
)
