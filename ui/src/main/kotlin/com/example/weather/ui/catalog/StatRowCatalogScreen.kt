package com.example.weather.ui.catalog

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.weather.core.ui.components.WeatherStat
import com.example.weather.core.ui.components.WeatherStatRow

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StatRowCatalogScreen(onNavigateBack: () -> Unit) {
    val samples = listOf(
        listOf(WeatherStat("Feels Like", "22°C"), WeatherStat("Humidity", "65%"), WeatherStat("Wind", "5 m/s")),
        listOf(WeatherStat("Pressure", "1012 hPa"), WeatherStat("UV", "4"), WeatherStat("Clouds", "30%")),
        listOf(WeatherStat("Sunrise", "06:12"), WeatherStat("Sunset", "19:48"), WeatherStat("Rain", "0 mm"))
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Stat Rows") },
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
            items(samples) { stats ->
                Card(modifier = Modifier.padding(horizontal = 16.dp)) {
                    WeatherStatRow(
                        stats = stats,
                        modifier = Modifier.padding(vertical = 24.dp, horizontal = 12.dp)
                    )
                }
            }
        }
    }
}
