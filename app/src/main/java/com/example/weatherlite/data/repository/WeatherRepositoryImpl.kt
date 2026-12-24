package com.example.weatherlite.data.repository

import com.example.weatherlite.data.remote.WeatherApi
import com.example.weatherlite.domain.model.WeatherResult
import com.example.weatherlite.domain.repository.WeatherRepository
import java.io.IOException
import javax.inject.Inject

class WeatherRepositoryImpl @Inject constructor(
    private val api: WeatherApi,
) : WeatherRepository {

    override suspend fun getWeather(city: String): WeatherResult {
        return try {
            val res = api.fetchWeather(city)
            WeatherResult.Fresh(res)
        } catch (e: IOException) {
            WeatherResult.Unavailable
        }
    }
}
