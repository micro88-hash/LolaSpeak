package com.lolaspeak.lolaspeak.database.entity.achievements

import androidx.room.ColumnInfo
import com.lolaspeak.lolaspeak.database.entity.streak.StreakProgress

data class AchievementsProgressData(
    val completed: List<AchievementsProgressDataItem>,
    @ColumnInfo("current_streak")
    val currentStreak: StreakProgress?,
    @ColumnInfo("in_progress")
    val inProgress: List<AchievementsProgressDataItem>
)
