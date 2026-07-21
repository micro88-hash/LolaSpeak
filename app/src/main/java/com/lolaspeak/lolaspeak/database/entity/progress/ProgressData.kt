package com.lolaspeak.lolaspeak.database.entity.progress

import androidx.room.ColumnInfo
import com.lolaspeak.lolaspeak.database.entity.streak.StreakData

data class ProgressData(
    val achievements: AchievementsData,
    @ColumnInfo("activity_time")
    val activityTime: Int,
    @ColumnInfo("challenge_streaks_days")
    val challengeStreaksDays: List<Int>,
    @ColumnInfo("challenge_streaks_progress")
    val challengeStreaksProgress: Int,
    @ColumnInfo("current_streaks_count")
    val currentStreaksCount: Int,
    @ColumnInfo("last_available_icon_number")
    val lastAvailableIconNumber: Int?,
    @ColumnInfo("max_streaks_count")
    val maxStreaksCount: Int,
    @ColumnInfo("number_of_freezes")
    val numberOfFreezes: Int,
    val streaks: List<StreakData>,
    @ColumnInfo("total_words")
    val totalWords: Int,
    @ColumnInfo("unique_words_statistics")
    val uniqueWordsStatistics: WordStatisticData,
    @ColumnInfo("word_fav_count")
    val wordFavCount: Int
)
