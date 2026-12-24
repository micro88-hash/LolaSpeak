package com.lolaspeak.lolaspeak.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.lolaspeak.lolaspeak.database.entity.firstlaunch.UserPreferencesRow

@Dao
interface UserPreferencesDao {

    @Query("SELECT * FROM user_preferences WHERE id = 1")
    suspend fun get(): UserPreferencesRow?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun save(row: UserPreferencesRow)
}
