package com.lolaspeak.lolaspeak.networking.model.progress

import com.google.gson.annotations.SerializedName
import com.lolaspeak.lolaspeak.networking.model.streak.StreakData

data class ProgressData(
    val streaks: List<StreakData>,
    @SerializedName("max_streaks_count")
    val maxStreaksCount: Int,
    @SerializedName("current_streaks_count")
    val currentStreaksCount: Int,
    @SerializedName("activity_time")
    val activityTime: Int,
    @SerializedName("total_words")
    val totalWords: Int,
    val achievements: AchievementsData,
    @SerializedName("unique_words_statistics")
    val uniqueWordsStatistics: WordStatisticData,
    @SerializedName("number_of_freezes")
    val numberOfFreezes: Int,
    @SerializedName("last_available_icon_number")
    val lastAvailableIconNumber: Int?,
    @SerializedName("challenge_streaks_progress")
    val challengeStreaksProgress: Int,
    @SerializedName("challenge_streaks_days")
    val challengeStreaksDays: List<Int>,
    @SerializedName("word_fav_count")
    val wordFavCount: Int
)
