package com.lolaspeak.lolaspeak.networking.model.words.packs

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest
data class WordsUserPackItem(
    val completed: Boolean,
    @SerializedName("is_available_for_practice")
    val isAvailableForPractice: Boolean,
    @SerializedName("mistake_total")
    val mistakeTotal: Int,
    @SerializedName("train_total")
    val trainTotal: Int,
    val word: WordsPackItemWord
)
