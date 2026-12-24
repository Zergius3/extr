package com.example.weatherlite.domain.usecase

import com.example.weatherlite.domain.model.Weather
import org.junit.Test
import org.junit.Assert.assertEquals
import com.example.weatherlite.domain.model.WeatherResult

class ChooseWeatherUseCaseTest {
    private val useCase = ChooseWeatherUseCase();

    @Test
    fun remoteHasPriority(){
        val remote = Weather("Москва", 15, 1000L)
        val cached = Weather("Москва", 10, 0L)

        val result = useCase(remote, cached, 1000L)

        assertEquals(WeatherResult.Fresh(remote), result)
    }

    @Test
    fun freshCache(){
        val remote = null
        val cached = Weather("Москва", 10, 0L)

        val result = useCase(remote, cached, 10 * 60 * 1000L)

        assertEquals(WeatherResult.Cached(cached, false), result)
    }

    @Test
    fun boundaryCache(){
        val remote = null
        val cached = Weather("Москва", 10, 0L)

        val result = useCase(remote, cached, 30 * 60 * 1000L)

        assertEquals(WeatherResult.Cached(cached, false), result)
    }

    @Test
    fun staleCache(){
        val remote = null
        val cached = Weather("Москва", 10, 0L)

        val result = useCase(remote, cached, 31 * 60 * 1000L)

        assertEquals(WeatherResult.Cached(cached, true), result)
    }

    @Test
    fun noData(){
        val remote = null
        val cached = null

        val result = useCase(remote, cached, 31 * 60 * 1000L)

        assertEquals(WeatherResult.Unavailable, result)
    }
}