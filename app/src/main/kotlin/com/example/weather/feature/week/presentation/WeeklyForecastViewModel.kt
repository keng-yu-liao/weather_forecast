package com.example.weather.feature.week.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.weather.feature.week.domain.usecase.GetWeeklyForecastUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class WeeklyForecastViewModel @Inject constructor(
    private val getWeeklyForecast: GetWeeklyForecastUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(WeeklyForecastUiState())
    val uiState: StateFlow<WeeklyForecastUiState> = _uiState.asStateFlow()

    private var loadedCity: String? = null

    fun loadForecast(cityName: String, forceRefresh: Boolean = false) {
        if (!forceRefresh && loadedCity == cityName && (_uiState.value.forecasts.isNotEmpty() || _uiState.value.isLoading)) {
            return
        }
        loadedCity = cityName
        _uiState.update { it.copy(isLoading = true, errorMessage = null) }
        viewModelScope.launch {
            getWeeklyForecast(cityName)
                .onSuccess { forecasts ->
                    _uiState.value = WeeklyForecastUiState(forecasts = forecasts)
                }
                .onFailure { error ->
                    _uiState.value = WeeklyForecastUiState(
                        errorMessage = error.message ?: "Could not load forecast data."
                    )
                }
        }
    }
}
