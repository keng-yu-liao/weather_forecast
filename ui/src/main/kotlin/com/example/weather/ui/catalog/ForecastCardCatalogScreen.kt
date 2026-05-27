package com.example.weather.ui.catalog

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.weather.core.ui.components.DailyForecastCard

private data class ForecastSample(
    val date: Long,
    val icon: String,
    val min: Double,
    val max: Double,
    val description: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ForecastCardCatalogScreen(onNavigateBack: () -> Unit) {
    val samples = listOf(
        ForecastSample(1716220800L, "10d", 18.0, 26.0, "Light rain"),
        ForecastSample(1716307200L, "01d", 17.0, 28.0, "Sunny"),
        ForecastSample(1716393600L, "03d", 15.0, 23.0, "Cloudy")
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Forecast Cards") },
                navigationIcon = {
                    TextButton(onClick = onNavigateBack) {
                        Text("Back")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(samples) { sample ->
                DailyForecastCard(
                    date = sample.date,
                    iconCode = sample.icon,
                    minTemp = sample.min,
                    maxTemp = sample.max,
                    description = sample.description,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
            }
        }
    }
}
