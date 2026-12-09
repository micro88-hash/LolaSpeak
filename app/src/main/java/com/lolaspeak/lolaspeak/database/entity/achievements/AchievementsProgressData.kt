package com.lolaspeak.lolaspeak.database.entity.achievements

import com.lolaspeak.lolaspeak.database.entity.streak.StreakProgress

data class AchievementsProgressData(
    val inProgress: List<AchievementsProgressDataItem>,
    val completed: List<AchievementsProgressDataItem>,
    val currentStreak: StreakProgress?
)
