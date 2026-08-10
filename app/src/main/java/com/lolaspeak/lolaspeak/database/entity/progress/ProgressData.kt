package com.lolaspeak.lolaspeak.database.entity.progress

import com.lolaspeak.lolaspeak.database.entity.streak.StreakData

data class ProgressData(
    val streaks: List<StreakData>,
    val maxStreaksCount: Int,
    val currentStreaksCount: Int,
    val activityTime: Int,
    val totalWords: Int,
    val achievements: AchievementsData,
    val uniqueWordsStatistics: WordStatisticData,
    val numberOfFreezes: Int,
    val lastAvailableIconNumber: Int?,
    val challengeStreaksProgress: Int,
    val challengeStreaksDays: List<Int>,
    val wordFavCount: Int
)
