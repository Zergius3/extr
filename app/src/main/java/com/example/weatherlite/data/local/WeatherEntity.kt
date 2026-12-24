package com.example.weatherlite.data.local

import androidx.room3.Entity
import androidx.room3.PrimaryKey

@Entity(tableName = "weather_cahce")
data class WeatherEntity (
    @PrimaryKey
    val city: String,
    val temperatureC: Int,
    val updatedAtMs: Long
)