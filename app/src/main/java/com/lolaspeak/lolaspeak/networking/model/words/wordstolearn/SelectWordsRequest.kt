package com.lolaspeak.lolaspeak.networking.model.words.wordstolearn

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
import java.util.List
data class SelectWordsRequest(
    @SerializedName("prepare_batch")
    val prepareBatch: Boolean,
    val words: List<WordSelectionAnswer>
)
