package com.example.weatherlite.data.di

import com.example.weatherlite.data.remote.FakeWeatherApi
import com.example.weatherlite.data.remote.WeatherApi
import com.example.weatherlite.data.repository.WeatherRepositoryImpl
import com.example.weatherlite.domain.repository.WeatherRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindWeatherRepository(impl: WeatherRepositoryImpl): WeatherRepository

    @Binds
    @Singleton
    abstract fun bindWeatherApi(impl: FakeWeatherApi): WeatherApi
}
