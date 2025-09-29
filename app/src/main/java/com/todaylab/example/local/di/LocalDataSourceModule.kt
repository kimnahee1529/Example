package com.todaylab.example.local.di

import com.todaylab.example.data.local.BirthDateLocalDataSource
import com.todaylab.example.data.local.LuckyResultLocalDataSource
import com.todaylab.example.data.local.WeatherLocalDataSource
import com.todaylab.example.local.impl.BirthDateLocalDataSourceImpl
import com.todaylab.example.local.impl.LuckyResultLocalDataSourceImpl
import com.todaylab.example.local.impl.WeatherLocalDataSourceImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class LocalDataSourceModule {

    @Binds
    @Singleton
    abstract fun bindWeatherLocalDataSource(impl: WeatherLocalDataSourceImpl): WeatherLocalDataSource

    @Binds
    @Singleton
    abstract fun bindBirthDateLocalDataSource(impl: BirthDateLocalDataSourceImpl): BirthDateLocalDataSource

    @Binds
    @Singleton
    abstract fun bindLuckyResultLocalDataSource(impl: LuckyResultLocalDataSourceImpl): LuckyResultLocalDataSource
}