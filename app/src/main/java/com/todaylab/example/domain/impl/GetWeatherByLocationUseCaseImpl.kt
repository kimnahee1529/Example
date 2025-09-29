package com.todaylab.example.domain.impl

import com.todaylab.example.core.DataResource
import com.todaylab.example.domain.model.Weather
import com.todaylab.example.domain.repository.WeatherRepository
import com.todaylab.example.domain.usecase.GetWeatherByLocationUseCase
import javax.inject.Inject

class GetWeatherByLocationUseCaseImpl @Inject constructor(
    private val weatherRepository: WeatherRepository,
) : GetWeatherByLocationUseCase {
    override suspend operator fun invoke(lat: Double, lon: Double): DataResource<Weather> {
        return weatherRepository.getByLocation(lat, lon)
    }
}