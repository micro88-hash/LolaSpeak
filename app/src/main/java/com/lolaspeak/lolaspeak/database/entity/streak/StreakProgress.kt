package com.lolaspeak.lolaspeak.database.entity.streak


data class StreakProgress(
    val lastWeek: List<StreakData>,
    val currentStreaksCount: Int,
    val challengeStreaksProgress: Int,
    val challengeStreaksDays: List<Int>,
    val reachedGoal: StreaksReachedGoal?
)
