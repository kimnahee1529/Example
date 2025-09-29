package com.todaylab.example.data

import com.todaylab.example.core.DataResource

/**
 * Data source interface for CRUD operations on a generic type [TEntity].
 */
interface BaseCRUDDataSource<TEntity> {
    suspend fun getById(id: String): DataResource<TEntity>
    suspend fun getAll(): DataResource<List<TEntity>>
    suspend fun save(item: TEntity): Boolean
    suspend fun delete(item: TEntity): Boolean
}