package com.todaylab.example.domain.usecase

import com.todaylab.example.core.DataResource
import com.todaylab.example.domain.model.Weather

interface GetWeatherByLocationUseCase {
    suspend operator fun invoke(lat: Double, lon: Double): DataResource<Weather>
}