package com.lolaspeak.lolaspeak.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.lolaspeak.lolaspeak.database.entity.appstate.AppStateInfo

@Dao
interface AppStateDao {

    @Query("SELECT value FROM app_state_info WHERE `key` = :key")
    suspend fun get(key: String): String?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun put(entity: AppStateInfo)

    @Query("DELETE FROM app_state_info WHERE `key` = :key")
    suspend fun delete(key: String)
}
