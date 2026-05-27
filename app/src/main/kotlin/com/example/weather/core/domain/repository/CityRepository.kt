package com.example.weather.core.domain.repository

import com.example.weather.core.domain.model.City

interface CityRepository {
    fun getCities(): List<City>
    fun searchCities(query: String): List<City>
}
