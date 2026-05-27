package com.example.weather.core.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun DailyForecastCard(
    date: Long,
    iconCode: String,
    minTemp: Double,
    maxTemp: Double,
    description: String,
    precipitationProbability: Double = 0.0,
    modifier: Modifier = Modifier
) {
    val dayLabel = SimpleDateFormat("EEE, d MMM", Locale.getDefault())
        .format(Date(date * 1000L))

    Card(
        modifier = modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = dayLabel,
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.weight(1f)
            )
            if (precipitationProbability > 0.0) {
                Text(
                    text = "${(precipitationProbability * 100).toInt()}%",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.primary
                )
                Spacer(Modifier.width(4.dp))
            }
            WeatherIcon(iconCode = iconCode, size = 40.dp, contentDescription = description)
            Spacer(Modifier.width(8.dp))
            Text(
                text = "${minTemp.toInt()}° / ${maxTemp.toInt()}°",
                style = MaterialTheme.typography.titleMedium
            )
        }
    }
}
