package com.example.weather.feature.today.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.weather.feature.today.domain.usecase.GetTodayWeatherUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TodayWeatherViewModel @Inject constructor(
    private val getTodayWeather: GetTodayWeatherUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(TodayWeatherUiState())
    val uiState: StateFlow<TodayWeatherUiState> = _uiState.asStateFlow()

    private var loadedCity: String? = null

    fun loadWeather(cityName: String, forceRefresh: Boolean = false) {
        if (!forceRefresh && loadedCity == cityName && (_uiState.value.weather != null || _uiState.value.isLoading)) {
            return
        }
        loadedCity = cityName
        _uiState.update { it.copy(isLoading = true, errorMessage = null) }
        viewModelScope.launch {
            getTodayWeather(cityName)
                .onSuccess { weather ->
                    _uiState.value = TodayWeatherUiState(weather = weather)
                }
                .onFailure { error ->
                    _uiState.value = TodayWeatherUiState(
                        errorMessage = error.message ?: "Could not load weather data."
                    )
                }
        }
    }
}
