package com.todaylab.example.domain.impl

import com.todaylab.example.core.DataResource
import com.todaylab.example.domain.model.LuckyResult
import com.todaylab.example.domain.repository.LuckyResultRepository
import javax.inject.Inject

class GetLuckyResultByIdUseCase @Inject constructor(
    private val luckyResultRepository: LuckyResultRepository,
) {

    suspend fun invoke(id: String): DataResource<LuckyResult> {
        return luckyResultRepository.getById(id)
    }
}
