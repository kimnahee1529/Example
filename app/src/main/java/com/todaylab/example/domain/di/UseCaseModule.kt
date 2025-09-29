package com.todaylab.example.domain.di

import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class UseCaseModule {

//    @Binds
//    @Singleton
//    abstract fun bindGetWeatherByLocationUseCase(impl: GetWeatherByLocationUseCaseImpl): GetWeatherByLocationUseCase
//
//    @Binds
//    @Singleton
//    abstract fun bindSaveBirthDateUseCase(impl: SaveBirthDateUseCaseImpl): SaveBirthDateUseCase
//
//    @Binds
//    @Singleton
//    abstract fun bindGetBirthDateUseCase(impl: GetBirthDateUseCaseImpl): GetBirthDateUseCase
//
//    @Binds
//    @Singleton
//    abstract fun bindGetLuckyResultByIdUseCase(impl: GetLuckyResultByIdUseCaseImpl): GetLuckyResultByIdUseCase
}