package com.lolaspeak.lolaspeak.database.entity.achievements

import com.lolaspeak.lolaspeak.database.entity.streak.StreakProgress

data class AchievementsProgressData(
    val completed: List<AchievementsProgressDataItem>,
    val currentStreak: StreakProgress?,
    val inProgress: List<AchievementsProgressDataItem>
)
