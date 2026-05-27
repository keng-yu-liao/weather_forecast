package com.example.weather.core.domain.model

data class Weather(
    val cityName: String,
    val countryCode: String,
    val temperature: Double,
    val feelsLike: Double,
    val humidity: Int,
    val windSpeed: Double,
    val description: String,
    val iconCode: String,
    val timestamp: Long
)
