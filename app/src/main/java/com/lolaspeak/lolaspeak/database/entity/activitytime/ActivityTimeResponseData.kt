package com.lolaspeak.lolaspeak.database.entity.activitytime

import androidx.room.ColumnInfo

data class ActivityTimeResponseData(
    @ColumnInfo("time_in_seconds")
    val timeInSeconds: Int
)
