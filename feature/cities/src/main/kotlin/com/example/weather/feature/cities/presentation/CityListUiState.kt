package com.example.weather.feature.cities.presentation

import com.example.weather.core.domain.model.City

data class CityListUiState(
    val cities: List<City> = emptyList(),
    val searchQuery: String = ""
)
