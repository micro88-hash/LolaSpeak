package com.lolaspeak.lolaspeak.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "internal_data")
data class InternalDataEntity(
    @PrimaryKey
    val dataKey: String,
    val value: String,
    val updatedAt: Long,
)
