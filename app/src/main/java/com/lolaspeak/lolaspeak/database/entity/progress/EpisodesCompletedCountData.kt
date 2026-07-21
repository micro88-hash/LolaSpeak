package com.lolaspeak.lolaspeak.database.entity.progress

import androidx.room.ColumnInfo

data class EpisodesCompletedCountData(
    @ColumnInfo("episodes_completed")
    val episodesCompleted: Int
)
