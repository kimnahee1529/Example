package com.todaylab.example.local.impl

import com.todaylab.example.core.DataResource
import com.todaylab.example.data.local.LuckyResultLocalDataSource
import com.todaylab.example.data.model.LuckyResultEntity
import com.todaylab.example.local.mapper.LuckyResultMapper
import com.todaylab.example.local.room.dao.LuckyResultDao
import javax.inject.Inject


class LuckyResultLocalDataSourceImpl @Inject constructor(
    private val luckyDao: LuckyResultDao
) : LuckyResultLocalDataSource {
    override suspend fun getById(id: String): DataResource<LuckyResultEntity> {
        try {
            val luckyResult = luckyDao.getById(id) ?: return DataResource.empty()
            return DataResource.success(LuckyResultMapper.mapToHigh(luckyResult))
        } catch (e: Exception) {
            return DataResource.error(Throwable("local layer error - ${e.message}"))
        }
    }

    override suspend fun getAll(): DataResource<List<LuckyResultEntity>> {
        try {
            val luckyResult = luckyDao.getAll()
            return DataResource.success(
                luckyResult.map { LuckyResultMapper.mapToHigh(it) }
            )
        } catch (e: Exception) {
            return DataResource.error(Throwable("local layer error - ${e.message}"))
        }
    }

    override suspend fun save(item: LuckyResultEntity): Boolean {
        try {
            luckyDao.save(LuckyResultMapper.mapToLow(item))
            return true
        } catch (e: Exception) {
            return false
        }
    }

    override suspend fun delete(item: LuckyResultEntity): Boolean {
        try {
            luckyDao.deleteById(item.id)
            return true
        } catch (e: Exception) {
            return false
        }
    }
}
