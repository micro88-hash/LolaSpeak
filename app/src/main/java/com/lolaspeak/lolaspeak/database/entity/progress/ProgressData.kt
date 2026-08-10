package com.lolaspeak.lolaspeak.database.entity.progress

import com.lolaspeak.lolaspeak.database.entity.streak.StreakData

data class ProgressData(
    val achievements: AchievementsData,
    val activityTime: Int,
    val challengeStreaksDays: List<Int>,
    val challengeStreaksProgress: Int,
    val currentStreaksCount: Int,
    val lastAvailableIconNumber: Int?,
    val maxStreaksCount: Int,
    val numberOfFreezes: Int,
    val streaks: List<StreakData>,
    val totalWords: Int,
    val uniqueWordsStatistics: WordStatisticData,
    val wordFavCount: Int
)
