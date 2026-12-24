package com.example.weatherlite.data.remote

import com.example.weatherlite.domain.model.Weather
import java.io.IOException

interface WeatherApi {
    /** Бросает [IOException], если сети нет. */
    suspend fun fetchWeather(city: String): Weather
}
