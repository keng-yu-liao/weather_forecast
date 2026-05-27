package com.example.weather.feature.today.data.mapper

import com.example.weather.core.domain.model.Weather
import com.example.weather.core.network.dto.WeatherResponseDto

fun WeatherResponseDto.toDomain(): Weather = Weather(
    cityName = cityName,
    countryCode = sys.country,
    temperature = main.temp,
    feelsLike = main.feelsLike,
    humidity = main.humidity,
    windSpeed = wind.speed,
    description = weather.firstOrNull()?.description ?: "",
    iconCode = weather.firstOrNull()?.icon ?: "01d",
    timestamp = timestamp
)
