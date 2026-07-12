package com.lolaspeak.lolaspeak.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.lolaspeak.lolaspeak.database.entity.InternalDataEntity

@Dao
interface InternalDataDao {
    @Query("SELECT * FROM internal_data WHERE data_key = :key LIMIT 1")
    suspend fun get(key: String): InternalDataEntity?

    @Query("SELECT * FROM internal_data")
    suspend fun getAll(): List<InternalDataEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(entity: InternalDataEntity)

    @Query("DELETE FROM internal_data WHERE data_key = :key")
    suspend fun delete(key: String)
}
