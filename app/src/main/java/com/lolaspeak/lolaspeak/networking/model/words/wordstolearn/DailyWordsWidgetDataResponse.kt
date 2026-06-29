package com.lolaspeak.lolaspeak.networking.model.words.wordstolearn

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
data class DailyWordsWidgetDataResponse(
    @SerializedName("streaks_count")
    val streaksCount: Int,
    @SerializedName("today_streak_activated")
    val todayStreakActivated: Boolean,
    val word: WordsToLearnItem
)
