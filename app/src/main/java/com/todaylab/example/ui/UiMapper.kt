package com.todaylab.example.ui

import com.todaylab.example.presentation.model.HomeScreenModel
import com.todaylab.example.ui.mapper.BirthDateMapper
import com.todaylab.example.ui.mapper.WeatherMapper
import com.todaylab.example.ui.model.HomeScreenState

internal fun HomeScreenModel.toUi() = HomeScreenState(
    weather = weather.mapData(WeatherMapper::mapToLow),
    birthDate = birthDate.mapData(BirthDateMapper::mapToLow),
)
