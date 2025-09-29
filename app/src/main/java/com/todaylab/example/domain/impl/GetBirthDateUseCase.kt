package com.todaylab.example.domain.impl

import com.todaylab.example.core.DataResource
import com.todaylab.example.domain.model.BirthDate
import com.todaylab.example.domain.repository.BirthDateRepository
import javax.inject.Inject

class GetBirthDateUseCase @Inject constructor(
    private val birthDateRepository: BirthDateRepository,
) {
    suspend operator fun invoke(): DataResource<BirthDate> {
        return birthDateRepository.get()
    }
}