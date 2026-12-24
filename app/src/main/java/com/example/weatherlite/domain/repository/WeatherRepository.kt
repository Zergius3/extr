package com.example.weatherlite.domain.repository

import com.example.weatherlite.domain.model.WeatherResult

interface WeatherRepository {
    suspend fun getWeather(city: String): WeatherResult
}
