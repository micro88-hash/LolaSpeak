package com.lolaspeak.lolaspeak.networking.model.words.main

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
data class DailyWordsCountRequest(
    @SerializedName("unspeakable_words_count")
    val unspeakableWordsCount: Int
)
