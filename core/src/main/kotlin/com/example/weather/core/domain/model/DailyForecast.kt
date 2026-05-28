package com.example.weather.core.domain.model

data class DailyForecast(
    val date: Long,
    val minTemp: Double,
    val maxTemp: Double,
    val iconCode: String,
    val description: String,
    val precipitationProbability: Double
)
