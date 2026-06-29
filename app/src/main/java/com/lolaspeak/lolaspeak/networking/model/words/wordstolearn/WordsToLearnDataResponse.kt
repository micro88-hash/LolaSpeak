package com.lolaspeak.lolaspeak.networking.model.words.wordstolearn

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
import java.util.List
data class WordsToLearnDataResponse(
    val data: List<WordsToLearnItem>,
    @SerializedName("unspeakable_words_count")
    val unspeakableWordsCount: Int
)
