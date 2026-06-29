package com.lolaspeak.lolaspeak.networking.model.streak

import android.os.Parcel
import android.os.Parcelable
import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
import com.mixpanel.android.util.MPConstants
import java.util.List
import kotlin.collections.CollectionsKt
data class StreakProgress(
    @SerializedName("challenge_streaks_days")
    val challengeStreaksDays: List<Integer>,
    @SerializedName("challenge_streaks_progress")
    val challengeStreaksProgress: Int,
    @SerializedName("current_streaks_count")
    val currentStreaksCount: Int,
    @SerializedName("last_week")
    val lastWeek: List<StreakData>,
    @SerializedName("reached_goal")
    val reachedGoal: StreaksReachedGoal
)
