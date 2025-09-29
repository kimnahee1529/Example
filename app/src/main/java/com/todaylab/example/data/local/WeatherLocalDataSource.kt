package com.todaylab.example.data.local

import com.todaylab.example.core.DataResource
import com.todaylab.example.data.BaseSingletonDataSource
import com.todaylab.example.data.model.WeatherEntity

interface WeatherLocalDataSource : BaseSingletonDataSource<WeatherEntity> {
    suspend fun getByLocation(lat: Double, lon: Double): DataResource<WeatherEntity>
}