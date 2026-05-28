package com.example.weather.feature.week.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.weather.core.ui.components.DailyForecastCard
import com.example.weather.core.ui.components.ErrorMessage
import com.example.weather.core.ui.components.LoadingIndicator

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WeeklyForecastScreen(
    cityName: String,
    onNavigateBack: () -> Unit,
    onChangeCity: () -> Unit,
    viewModel: WeeklyForecastViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(cityName) {
        viewModel.loadForecast(cityName)
    }

    Scaffold(
        topBar = { TopAppBar(title = { Text("Forecast: $cityName") }) }
    ) { padding ->
        when {
            uiState.isLoading -> LoadingIndicator(modifier = Modifier.padding(padding))
            uiState.errorMessage != null -> ErrorMessage(
                message = uiState.errorMessage.orEmpty(),
                modifier = Modifier.padding(padding),
                onRetry = { viewModel.loadForecast(cityName, forceRefresh = true) }
            )
            else -> {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding)
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    item {
                        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            Button(
                                onClick = onNavigateBack,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text("Back to Today")
                            }
                            OutlinedButton(
                                onClick = onChangeCity,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text("Change City")
                            }
                        }
                    }
                    items(uiState.forecasts, key = { it.date }) { forecast ->
                        DailyForecastCard(
                            date = forecast.date,
                            iconCode = forecast.iconCode,
                            minTemp = forecast.minTemp,
                            maxTemp = forecast.maxTemp,
                            description = forecast.description,
                            precipitationProbability = forecast.precipitationProbability
                        )
                    }
                }
            }
        }
    }
}
