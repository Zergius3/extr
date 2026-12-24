package com.example.weatherlite.domain.usecase

import com.example.weatherlite.domain.model.Weather
import com.example.weatherlite.domain.model.WeatherResult
import com.example.weatherlite.domain.repository.WeatherRepository
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class GetWeatherUseCaseTest {

    private class FakeRepository(private val result: WeatherResult) : WeatherRepository {
        override suspend fun getWeather(city: String) = result
    }

    @Test
    fun `возвращает то, что вернул репозиторий`() = runTest {
        val expected = WeatherResult.Fresh(Weather("Москва", 10, 0L))
        val useCase = GetWeatherUseCase(FakeRepository(expected))

        assertEquals(expected, useCase("Москва"))
    }
}
