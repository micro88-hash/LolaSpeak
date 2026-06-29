package com.lolaspeak.lolaspeak.networking.model.streak

import android.os.Parcelable
import kotlinx.parcelize.Parcelize
import com.google.gson.annotations.SerializedName
@Parcelize
data class StreakProgress(
    @SerializedName("challenge_streaks_days")
    val challengeStreaksDays: List<Int>,
    @SerializedName("challenge_streaks_progress")
    val challengeStreaksProgress: Int,
    @SerializedName("current_streaks_count")
    val currentStreaksCount: Int,
    @SerializedName("last_week")
    val lastWeek: List<StreakData>,
    @SerializedName("reached_goal")
    val reachedGoal: StreaksReachedGoal
) : Parcelable
