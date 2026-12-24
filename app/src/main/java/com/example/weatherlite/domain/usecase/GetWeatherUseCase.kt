package com.example.weatherlite.domain.usecase

import com.example.weatherlite.domain.model.WeatherResult
import com.example.weatherlite.domain.repository.WeatherRepository
import javax.inject.Inject

class GetWeatherUseCase @Inject constructor(
    private val repository: WeatherRepository,
) {
    suspend operator fun invoke(city: String): WeatherResult = repository.getWeather(city)
}
