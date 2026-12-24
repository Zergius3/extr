package com.example.weatherlite.domain.usecase

import com.example.weatherlite.domain.model.Weather
import com.example.weatherlite.domain.model.WeatherResult

class ChooseWeatherUseCase {
    operator fun invoke(
        remote: Weather?,
        cached: Weather?,
        nowMs: Long
        ): WeatherResult {

        if (remote != null){
            return WeatherResult.Fresh(remote)
        }

        if(cached != null){
            val isStale = nowMs - cached.updatedAtMs > 30 * 60 * 1000L
            return WeatherResult.Cached(cached, isStale)
        }

        return WeatherResult.Unavailable
    }
}