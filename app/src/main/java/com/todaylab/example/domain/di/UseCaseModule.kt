package com.todaylab.example.domain.di

import com.todaylab.example.domain.impl.GetBirthDateUseCaseImpl
import com.todaylab.example.domain.impl.GetLuckyResultByIdUseCaseImpl
import com.todaylab.example.domain.impl.GetWeatherByLocationUseCaseImpl
import com.todaylab.example.domain.impl.SaveBirthDateUseCaseImpl
import com.todaylab.example.domain.usecase.GetBirthDateUseCase
import com.todaylab.example.domain.usecase.GetLuckyResultByIdUseCase
import com.todaylab.example.domain.usecase.GetWeatherByLocationUseCase
import com.todaylab.example.domain.usecase.SaveBirthDateUseCase
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class UseCaseModule {

    @Binds
    @Singleton
    abstract fun bindGetWeatherByLocationUseCase(impl: GetWeatherByLocationUseCaseImpl): GetWeatherByLocationUseCase

    @Binds
    @Singleton
    abstract fun bindSaveBirthDateUseCase(impl: SaveBirthDateUseCaseImpl): SaveBirthDateUseCase

    @Binds
    @Singleton
    abstract fun bindGetBirthDateUseCase(impl: GetBirthDateUseCaseImpl): GetBirthDateUseCase

    @Binds
    @Singleton
    abstract fun bindGetLuckyResultByIdUseCase(impl: GetLuckyResultByIdUseCaseImpl): GetLuckyResultByIdUseCase
}