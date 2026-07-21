package com.lolaspeak.lolaspeak.database.entity.streak

import androidx.room.ColumnInfo

data class StreakProgress(
    @ColumnInfo("last_week")
    val lastWeek: List<StreakData>,
    @ColumnInfo("current_streaks_count")
    val currentStreaksCount: Int,
    @ColumnInfo("challenge_streaks_progress")
    val challengeStreaksProgress: Int,
    @ColumnInfo("challenge_streaks_days")
    val challengeStreaksDays: List<Int>,
    @ColumnInfo("reached_goal")
    val reachedGoal: StreaksReachedGoal?
)
