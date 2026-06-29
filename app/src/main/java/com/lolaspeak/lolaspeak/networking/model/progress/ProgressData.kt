package com.lolaspeak.lolaspeak.networking.model.progress

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
import com.lolaspeak.lolaspeak.networking.model.streak.StreakData
import java.util.List
data class ProgressData(
    val achievements: AchievementsData,
    @SerializedName("activity_time")
    val activityTime: Int,
    @SerializedName("challenge_streaks_days")
    val challengeStreaksDays: List<Integer>,
    @SerializedName("challenge_streaks_progress")
    val challengeStreaksProgress: Int,
    @SerializedName("current_streaks_count")
    val currentStreaksCount: Int,
    @SerializedName("last_available_icon_number")
    val lastAvailableIconNumber: Integer,
    @SerializedName("max_streaks_count")
    val maxStreaksCount: Int,
    @SerializedName("number_of_freezes")
    val numberOfFreezes: Int,
    val streaks: List<StreakData>,
    @SerializedName("total_words")
    val totalWords: Int,
    @SerializedName("unique_words_statistics")
    val uniqueWordsStatistics: WordStatisticData,
    @SerializedName("word_fav_count")
    val wordFavCount: Int
)
