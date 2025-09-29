package com.todaylab.example.data.di

import com.todaylab.example.data.impl.BirthDateRepositoryImpl
import com.todaylab.example.data.impl.LuckyResultRepositoryImpl
import com.todaylab.example.data.impl.WeatherRepositoryImpl
import com.todaylab.example.domain.repository.BirthDateRepository
import com.todaylab.example.domain.repository.LuckyResultRepository
import com.todaylab.example.domain.repository.WeatherRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindWeatherRepository(impl: WeatherRepositoryImpl): WeatherRepository

    @Binds
    @Singleton
    abstract fun bindBirthDateRepository(impl: BirthDateRepositoryImpl): BirthDateRepository

    @Binds
    @Singleton
    abstract fun bindLuckyResultRepository(impl: LuckyResultRepositoryImpl): LuckyResultRepository

}