package com.lolaspeak.lolaspeak.database.dao

import androidx.room.Dao
import androidx.room.Query
import com.lolaspeak.lolaspeak.database.entity.assetjson.AssetJsonRow

@Dao
interface AssetJsonDao {
    @Query("SELECT * FROM asset_json")
    suspend fun all(): List<AssetJsonRow>

    @Query("SELECT data FROM asset_json WHERE name = :name")
    suspend fun get(name: String): String?
}
