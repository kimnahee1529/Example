package com.todaylab.example.domain.impl

import com.todaylab.example.core.DataResource
import com.todaylab.example.domain.model.Weather
import com.todaylab.example.domain.repository.WeatherRepository
import javax.inject.Inject

class GetWeatherByLocationUseCase @Inject constructor(
    private val weatherRepository: WeatherRepository,
) {
    suspend operator fun invoke(lat: Double, lon: Double): DataResource<Weather> {
        return weatherRepository.getByLocation(lat, lon)
    }
}