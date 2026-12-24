package com.example.weatherlite.domain.model

data class Weather(
    val city: String,
    val temperatureC: Int,
    val updatedAtMs: Long,
)
