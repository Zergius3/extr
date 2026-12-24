package com.example.weatherlite.data.remote

import com.example.weatherlite.domain.model.Weather
import kotlinx.coroutines.delay
import java.io.IOException
import javax.inject.Inject
import kotlin.math.abs

// Имитация сервера погоды: настоящая сеть нужна не на экзамене.
class FakeWeatherApi @Inject constructor() : WeatherApi {

    override suspend fun fetchWeather(city: String): Weather {
        delay(500) // имитация задержки сети
        if (!FakeNetwork.isOnline) {
            throw IOException("No network")
        }
        val t = abs(city.hashCode()) % 30 - 5 // от -5 до +24
        // println("fetched $city = $t")
        return Weather(city = city, temperatureC = t, updatedAtMs = System.currentTimeMillis())
    }
}
