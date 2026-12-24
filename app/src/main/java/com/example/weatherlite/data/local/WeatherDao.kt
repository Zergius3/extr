package com.example.weatherlite.data.local

import androidx.room3.Dao
import androidx.room3.Query
import androidx.room3.Upsert


@Dao
interface WeatherDao {

    @Query("SELECT * FROM weather_cache WHERE city = :city")
    suspend fun getWeather(city: String): WeatherEntity?

    @Upsert
    suspend fun save(weather: WeatherEntity)
}