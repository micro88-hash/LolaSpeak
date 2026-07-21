package com.lolaspeak.lolaspeak.database.entity.journey_v4

import androidx.room.ColumnInfo

data class JourneySectionsItemProgress(
    val completed: Int,
    @ColumnInfo("is_completed")
    val isCompleted: Boolean,
    val total: Int
)
