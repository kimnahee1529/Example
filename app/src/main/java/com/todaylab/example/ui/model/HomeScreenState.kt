package com.todaylab.example.ui.model

import com.todaylab.example.core.DataResource

data class HomeScreenState(
    val weather: DataResource<WeatherState> = DataResource.loading(),
    val birthDate: DataResource<BirthDateState> = DataResource.loading(),
)