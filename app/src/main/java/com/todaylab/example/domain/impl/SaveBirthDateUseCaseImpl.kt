package com.todaylab.example.domain.impl

import com.todaylab.example.domain.model.BirthDate
import com.todaylab.example.domain.repository.BirthDateRepository
import com.todaylab.example.domain.usecase.SaveBirthDateUseCase
import javax.inject.Inject

class SaveBirthDateUseCaseImpl @Inject constructor(
    private val birthDateRepository: BirthDateRepository,
): SaveBirthDateUseCase {
    override suspend operator fun invoke(birthDate: BirthDate) {
        birthDateRepository.save(birthDate)
    }
}