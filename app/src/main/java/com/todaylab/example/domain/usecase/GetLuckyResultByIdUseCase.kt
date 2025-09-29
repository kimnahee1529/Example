package com.todaylab.example.domain.usecase

import com.todaylab.example.core.DataResource
import com.todaylab.example.domain.model.LuckyResult

interface GetLuckyResultByIdUseCase {
    suspend operator fun invoke(id: String): DataResource<LuckyResult>
}