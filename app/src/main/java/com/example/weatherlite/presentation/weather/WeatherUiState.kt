package com.example.weatherlite.presentation.weather

data class WeatherUiState(
    val selectedCity: String = "Москва",
    val isLoading: Boolean = false,
    val isOnline: Boolean = true,
    val temperatureText: String = "—",
    val sourceLabel: String = "",
)
