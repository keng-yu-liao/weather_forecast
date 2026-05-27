package com.example.weather.feature.cities.domain.usecase

import com.example.weather.core.domain.model.City
import com.example.weather.core.domain.repository.CityRepository
import javax.inject.Inject

class GetCitiesUseCase @Inject constructor(
    private val cityRepository: CityRepository
) {
    operator fun invoke(): List<City> = cityRepository.getCities()
}
