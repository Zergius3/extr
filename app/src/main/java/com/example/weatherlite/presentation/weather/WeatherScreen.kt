package com.example.weatherlite.presentation.weather

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel

@Composable
fun WeatherScreen(modifier: Modifier = Modifier, viewModel: WeatherViewModel = hiltViewModel()) {
    val state by viewModel.uiState.collectAsState()

    Column(
        modifier = modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Text("Сеть доступна")
            Switch(
                checked = state.isOnline,
                onCheckedChange = viewModel::onNetworkToggled,
                modifier = Modifier.testTag("network_switch"),
            )
        }

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            viewModel.cities.forEach { city ->
                if (city == state.selectedCity) {
                    Button(onClick = { viewModel.onCitySelected(city) }, modifier = Modifier.testTag("city_$city")) {
                        Text(city)
                    }
                } else {
                    OutlinedButton(onClick = { viewModel.onCitySelected(city) }, modifier = Modifier.testTag("city_$city")) {
                        Text(city)
                    }
                }
            }
        }

        if (state.isLoading) {
            CircularProgressIndicator(modifier = Modifier.testTag("loading_indicator"))
        } else {
            Text(
                text = state.temperatureText,
                style = MaterialTheme.typography.displayMedium,
                modifier = Modifier.testTag("temperature_text"),
            )
            Text(
                text = state.sourceLabel,
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.testTag("source_label"),
            )
        }

        Button(onClick = viewModel::onRefresh, modifier = Modifier.testTag("refresh_button")) {
            Text("Обновить")
        }
    }
}
