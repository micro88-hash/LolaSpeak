package com.lolaspeak.lolaspeak.database.entity.achievements

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Local achievement state per type.
 * [progress] is only used for counters that have no other source in the DB
 * (LORD_OF_TIME: total activity seconds). [notifiedLevel] is the highest level the
 * user was already shown as "completed", so each level is announced once.
 */
@Entity(tableName = "achievement_progress_info")
data class AchievementProgressInfo(
    @PrimaryKey
    val type: String,
    val progress: Int,
    val notifiedLevel: Int,
)
