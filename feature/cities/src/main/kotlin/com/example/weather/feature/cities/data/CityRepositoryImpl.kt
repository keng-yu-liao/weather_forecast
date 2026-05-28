package com.example.weather.feature.cities.data

import com.example.weather.core.domain.model.City
import com.example.weather.core.domain.repository.CityRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CityRepositoryImpl @Inject constructor() : CityRepository {

    private val cities = listOf(
        City("London", "GB"), City("New York", "US"), City("Tokyo", "JP"),
        City("Paris", "FR"), City("Sydney", "AU"), City("Berlin", "DE"),
        City("Dubai", "AE"), City("Singapore", "SG"), City("Hong Kong", "HK"),
        City("Toronto", "CA"), City("Seoul", "KR"), City("Mumbai", "IN"),
        City("São Paulo", "BR"), City("Mexico City", "MX"), City("Cairo", "EG"),
        City("Bangkok", "TH"), City("Istanbul", "TR"), City("Moscow", "RU"),
        City("Amsterdam", "NL"), City("Stockholm", "SE"), City("Oslo", "NO"),
        City("Copenhagen", "DK"), City("Zurich", "CH"), City("Vienna", "AT"),
        City("Rome", "IT"), City("Madrid", "ES"), City("Lisbon", "PT"),
        City("Warsaw", "PL"), City("Prague", "CZ"), City("Budapest", "HU")
    )

    override fun getCities(): List<City> = cities

    override fun searchCities(query: String): List<City> =
        if (query.isBlank()) cities
        else cities.filter { it.name.contains(query, ignoreCase = true) }
}
