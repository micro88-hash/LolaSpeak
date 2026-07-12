package com.lolaspeak.lolaspeak.database.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "internal_data")
data class InternalDataEntity(
    @PrimaryKey
    @ColumnInfo(name = "data_key")
    val dataKey: String,
    val value: String,
    @ColumnInfo(name = "updated_at")
    val updatedAt: Long,
)
