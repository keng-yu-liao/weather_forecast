package com.example.weather.feature.cities.presentation

import androidx.lifecycle.ViewModel
import com.example.weather.feature.cities.domain.usecase.GetCitiesUseCase
import com.example.weather.feature.cities.domain.usecase.SearchCitiesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class CityListViewModel @Inject constructor(
    private val getCities: GetCitiesUseCase,
    private val searchCities: SearchCitiesUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(CityListUiState(cities = getCities()))
    val uiState: StateFlow<CityListUiState> = _uiState.asStateFlow()

    fun onSearchQueryChanged(query: String) {
        _uiState.update {
            it.copy(
                searchQuery = query,
                cities = if (query.isBlank()) getCities() else searchCities(query)
            )
        }
    }
}
