package com.lolaspeak.lolaspeak.database.entity.speak

import androidx.room.ColumnInfo

data class FreeSpeakingItemProgress(
    @ColumnInfo("goals_passed")
    val goalsPassed: Int,
    @ColumnInfo("quality_avg")
    val quality: Float,
    val completed: Boolean,
    @ColumnInfo("avg_cefr")
    val averageLevel: String?,
    @ColumnInfo("nativeness_percent")
    val nativeness: Float?
)
