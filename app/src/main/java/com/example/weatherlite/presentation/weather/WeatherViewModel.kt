package com.example.weatherlite.presentation.weather

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.weatherlite.data.remote.FakeNetwork
import com.example.weatherlite.domain.model.WeatherResult
import com.example.weatherlite.domain.usecase.GetWeatherUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class WeatherViewModel @Inject constructor(
    private val getWeather: GetWeatherUseCase,
) : ViewModel() {

    val cities = listOf("Москва", "Казань", "Сочи")

    private val _uiState = MutableStateFlow(WeatherUiState())
    val uiState: StateFlow<WeatherUiState> = _uiState

    init {
        load("Москва")
    }

    fun onCitySelected(city: String) {
        load(city)
    }

    fun onRefresh() {
        load(_uiState.value.selectedCity)
    }

    fun onNetworkToggled(online: Boolean) {
        FakeNetwork.isOnline = online
        _uiState.update { it.copy(isOnline = online) }
    }

    private fun load(city: String) {
        _uiState.update { it.copy(selectedCity = city, isLoading = true) }
        viewModelScope.launch {
            val res = getWeather(city)
            var tmp = "—"
            var label = ""
            when (res) {
                is WeatherResult.Fresh -> {
                    tmp = res.weather.temperatureC.toString() + "°C"
                    label = "Онлайн"
                }
                is WeatherResult.Cached -> {
                    tmp = res.weather.temperatureC.toString() + "°C"
                    label = if (res.isStale) "Из кэша (устарело)" else "Из кэша"
                }
                is WeatherResult.Unavailable -> {
                    label = "Нет данных"
                }
            }
            _uiState.update { it.copy(isLoading = false, temperatureText = tmp, sourceLabel = label) }
        }
    }
}
