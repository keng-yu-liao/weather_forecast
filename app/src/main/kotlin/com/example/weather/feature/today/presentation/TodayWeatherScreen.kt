package com.example.weather.feature.today.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.weather.core.ui.components.ErrorMessage
import com.example.weather.core.ui.components.LoadingIndicator
import com.example.weather.core.ui.components.WeatherIcon
import com.example.weather.core.ui.components.WeatherStat
import com.example.weather.core.ui.components.WeatherStatRow
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TodayWeatherScreen(
    cityName: String,
    onOpenWeekForecast: () -> Unit,
    onChangeCity: () -> Unit,
    viewModel: TodayWeatherViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(cityName) {
        viewModel.loadWeather(cityName)
    }

    Scaffold(
        topBar = { TopAppBar(title = { Text(cityName.ifBlank { "Today" }) }) }
    ) { padding ->
        when {
            uiState.isLoading -> LoadingIndicator(modifier = Modifier.padding(padding))
            uiState.errorMessage != null -> ErrorMessage(
                message = uiState.errorMessage.orEmpty(),
                modifier = Modifier.padding(padding),
                onRetry = { viewModel.loadWeather(cityName, forceRefresh = true) }
            )
            uiState.weather != null -> {
                val weather = uiState.weather
                if (weather != null) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(padding)
                            .verticalScroll(rememberScrollState())
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Text(
                            text = "${weather.cityName}, ${weather.countryCode}",
                            style = MaterialTheme.typography.headlineLarge
                        )
                        WeatherIcon(
                            iconCode = weather.iconCode,
                            contentDescription = weather.description,
                            size = 120.dp
                        )
                        Text(
                            text = "${weather.temperature.toInt()}°C",
                            style = MaterialTheme.typography.displayLarge
                        )
                        Text(
                            text = weather.description.replaceFirstChar {
                                if (it.isLowerCase()) it.titlecase(Locale.getDefault()) else it.toString()
                            },
                            style = MaterialTheme.typography.titleMedium
                        )
                        Card(modifier = Modifier.fillMaxWidth()) {
                            Column(
                                modifier = Modifier.padding(vertical = 24.dp, horizontal = 12.dp),
                                verticalArrangement = Arrangement.spacedBy(24.dp)
                            ) {
                                WeatherStatRow(
                                    stats = listOf(
                                        WeatherStat("Feels Like", "${weather.feelsLike.toInt()}°C"),
                                        WeatherStat("Humidity", "${weather.humidity}%"),
                                        WeatherStat("Pressure", "${weather.pressure} hPa")
                                    )
                                )
                                WeatherStatRow(
                                    stats = listOf(
                                        WeatherStat("Wind", "${weather.windSpeed} m/s"),
                                        WeatherStat("Low", "${weather.tempMin.toInt()}°C"),
                                        WeatherStat("High", "${weather.tempMax.toInt()}°C")
                                    )
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Button(
                            onClick = onOpenWeekForecast,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("View Forecast")
                        }
                        OutlinedButton(
                            onClick = onChangeCity,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Change City")
                        }
                    }
                }
            }
        }
    }
}
