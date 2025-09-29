package com.todaylab.example.data.impl

import com.todaylab.example.core.DataResource
import com.todaylab.example.data.local.BirthDateLocalDataSource
import com.todaylab.example.data.mapper.BirthDateMapper
import com.todaylab.example.domain.model.BirthDate
import com.todaylab.example.domain.repository.BirthDateRepository
import timber.log.Timber
import javax.inject.Inject

class BirthDateRepositoryImpl @Inject constructor(
    private val birthDateLocalDataSource: BirthDateLocalDataSource
): BirthDateRepository{
    override suspend fun get(): DataResource<BirthDate> {
        try {
            val localBirthDate = birthDateLocalDataSource.get()
            return localBirthDate.mapData(BirthDateMapper::mapToHigh)
        } catch (e: Exception) {
            return DataResource.error(Throwable("data layer error - ${e.message}"))
        }
    }

    override suspend fun save(item: BirthDate): Boolean {
        try {
            birthDateLocalDataSource.save(BirthDateMapper.mapToLow(item))
            return true
        } catch (e: Exception) {
            Timber.e("data layer error - ${e.message}")
            return false
        }
    }

    override suspend fun delete(): Boolean {
        try {
            birthDateLocalDataSource.delete()
            return true
        } catch (e: Exception) {
            Timber.e("data layer error - ${e.message}")
            return false
        }
    }
}

