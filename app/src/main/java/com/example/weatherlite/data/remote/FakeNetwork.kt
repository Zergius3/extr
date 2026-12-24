package com.example.weatherlite.data.remote

/** Переключатель «сети» для эмулятора: из экрана можно «выключить интернет». */
object FakeNetwork {
    @Volatile
    var isOnline: Boolean = true
}
