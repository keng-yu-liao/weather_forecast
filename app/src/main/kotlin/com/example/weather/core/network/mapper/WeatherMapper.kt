package com.example.weather.core.network.mapper

import com.example.weather.core.domain.model.DailyForecast
import com.example.weather.core.domain.model.Weather
import com.example.weather.core.network.dto.ForecastResponseDto
import com.example.weather.core.network.dto.WeatherResponseDto
import java.util.Calendar

fun WeatherResponseDto.toDomain(): Weather = Weather(
    cityName = cityName,
    countryCode = sys.country,
    temperature = main.temp,
    feelsLike = main.feelsLike,
    humidity = main.humidity,
    windSpeed = wind.speed,
    description = weather.firstOrNull()?.description?.replaceFirstChar { it.uppercase() } ?: "",
    iconCode = weather.firstOrNull()?.icon ?: "01d",
    timestamp = timestamp
)

fun ForecastResponseDto.toDailyForecasts(): List<DailyForecast> {
    return list
        .groupBy { item ->
            val cal = Calendar.getInstance().apply { timeInMillis = item.dt * 1000L }
            cal.get(Calendar.YEAR) * 1000 + cal.get(Calendar.DAY_OF_YEAR)
        }
        .values
        .map { dayItems ->
            val minTemp = dayItems.minOf { it.main.tempMin }
            val maxTemp = dayItems.maxOf { it.main.tempMax }
            val midItem = dayItems[dayItems.size / 2]
            DailyForecast(
                date = midItem.dt,
                minTemp = minTemp,
                maxTemp = maxTemp,
                iconCode = midItem.weather.firstOrNull()?.icon ?: "01d",
                description = midItem.weather.firstOrNull()?.description
                    ?.replaceFirstChar { it.uppercase() } ?: ""
            )
        }
        .sortedBy { it.date }
        .take(7)
}
