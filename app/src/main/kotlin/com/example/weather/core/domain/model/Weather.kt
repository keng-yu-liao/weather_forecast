package com.example.weather.core.domain.model

data class Weather(
    val cityName: String,
    val countryCode: String,
    val temperature: Double,
    val feelsLike: Double,
    val tempMin: Double,
    val tempMax: Double,
    val pressure: Int,
    val humidity: Int,
    val windSpeed: Double,
    val windDeg: Int?,
    val visibility: Int?,
    val description: String,
    val iconCode: String,
    val sunrise: Long,
    val sunset: Long,
    val timestamp: Long
)
