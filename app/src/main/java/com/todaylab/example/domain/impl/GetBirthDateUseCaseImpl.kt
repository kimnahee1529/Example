package com.todaylab.example.domain.impl

import com.todaylab.example.core.DataResource
import com.todaylab.example.domain.model.BirthDate
import com.todaylab.example.domain.repository.BirthDateRepository
import com.todaylab.example.domain.usecase.GetBirthDateUseCase
import javax.inject.Inject

class GetBirthDateUseCaseImpl @Inject constructor(
    private val birthDateRepository: BirthDateRepository,
): GetBirthDateUseCase {
    override suspend operator fun invoke(): DataResource<BirthDate> {
        return birthDateRepository.get()
    }
}