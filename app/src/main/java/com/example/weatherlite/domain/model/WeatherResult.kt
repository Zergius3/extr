package com.example.weatherlite.domain.model

/** Что именно мы показываем пользователю и откуда это взялось. */
sealed interface WeatherResult {
    data class Fresh(val weather: Weather) : WeatherResult
    data class Cached(val weather: Weather, val isStale: Boolean) : WeatherResult
    data object Unavailable : WeatherResult
}
