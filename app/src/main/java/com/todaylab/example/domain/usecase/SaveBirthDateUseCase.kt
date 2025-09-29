package com.todaylab.example.domain.usecase

import com.todaylab.example.domain.model.BirthDate

interface SaveBirthDateUseCase{
    suspend operator fun invoke(birthDate: BirthDate)
}