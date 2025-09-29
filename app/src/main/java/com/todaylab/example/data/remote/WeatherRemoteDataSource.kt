package com.todaylab.example.data.remote

import com.todaylab.example.core.DataResource
import com.todaylab.example.data.model.WeatherEntity

interface WeatherRemoteDataSource {
    suspend fun getWeather(lat: Double, lon: Double): DataResource<WeatherEntity>
}