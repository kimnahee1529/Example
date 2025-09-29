package com.todaylab.example.domain.usecase

import com.todaylab.example.core.DataResource
import com.todaylab.example.domain.model.BirthDate

interface GetBirthDateUseCase{
    suspend operator fun invoke(): DataResource<BirthDate>
}