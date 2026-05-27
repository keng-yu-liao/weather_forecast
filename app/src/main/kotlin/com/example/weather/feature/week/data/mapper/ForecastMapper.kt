package com.example.weather.feature.week.data.mapper

import com.example.weather.core.domain.model.DailyForecast
import com.example.weather.core.network.dto.ForecastItemDto
import com.example.weather.core.network.dto.ForecastResponseDto
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

fun ForecastResponseDto.toDailyForecasts(): List<DailyForecast> {
    val formatter = SimpleDateFormat("yyyy-MM-dd", Locale.US)
    return list
        .groupBy { item -> formatter.format(Date(item.dt * 1000L)) }
        .values
        .map { items -> items.sortedBy(ForecastItemDto::dt) }
        .map { dayItems ->
            val representative = dayItems[dayItems.size / 2]
            DailyForecast(
                date = dayItems.first().dt,
                minTemp = dayItems.minOf { it.main.tempMin },
                maxTemp = dayItems.maxOf { it.main.tempMax },
                iconCode = representative.weather.firstOrNull()?.icon ?: "01d",
                description = representative.weather.firstOrNull()?.description ?: "Unavailable",
                precipitationProbability = dayItems.maxOf { it.pop }
            )
        }
        .sortedBy(DailyForecast::date)
}
