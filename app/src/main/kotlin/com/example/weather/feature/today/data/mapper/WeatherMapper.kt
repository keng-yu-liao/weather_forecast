package com.example.weather.feature.today.data.mapper

import com.example.weather.core.domain.model.Weather
import com.example.weather.core.network.dto.WeatherResponseDto

fun WeatherResponseDto.toDomain(): Weather = Weather(
    cityName = cityName,
    countryCode = sys.country,
    temperature = main.temp,
    feelsLike = main.feelsLike,
    tempMin = main.tempMin,
    tempMax = main.tempMax,
    pressure = main.pressure,
    humidity = main.humidity,
    windSpeed = wind.speed,
    windDeg = wind.deg,
    visibility = visibility,
    description = weather.firstOrNull()?.description ?: "",
    iconCode = weather.firstOrNull()?.icon ?: "01d",
    sunrise = sys.sunrise,
    sunset = sys.sunset,
    timestamp = timestamp
)
