package com.todaylab.example.domain.impl

import com.todaylab.example.core.DataResource
import com.todaylab.example.domain.model.LuckyResult
import com.todaylab.example.domain.repository.LuckyResultRepository
import com.todaylab.example.domain.usecase.GetLuckyResultByIdUseCase
import javax.inject.Inject

class GetLuckyResultByIdUseCaseImpl @Inject constructor(
    private val luckyResultRepository: LuckyResultRepository,
) : GetLuckyResultByIdUseCase {

    override suspend fun invoke(id: String): DataResource<LuckyResult> {
        return luckyResultRepository.getById(id)
    }
}
