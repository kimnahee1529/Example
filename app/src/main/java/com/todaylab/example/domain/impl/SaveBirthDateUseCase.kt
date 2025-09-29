package com.todaylab.example.domain.impl

import com.todaylab.example.domain.model.BirthDate
import com.todaylab.example.domain.repository.BirthDateRepository
import javax.inject.Inject

class SaveBirthDateUseCase @Inject constructor(
    private val birthDateRepository: BirthDateRepository,
) {
    suspend operator fun invoke(birthDate: BirthDate) {
        birthDateRepository.save(birthDate)
    }
}