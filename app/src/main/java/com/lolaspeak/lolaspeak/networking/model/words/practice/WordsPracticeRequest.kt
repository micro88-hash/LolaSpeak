package com.lolaspeak.lolaspeak.networking.model.words.practice

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import java.util.List
data class WordsPracticeRequest(
    @SerializedName("pack_id")
    val packId: Integer,
    val words: List<Integer>,
    @SerializedName("words_type")
    val wordsType: WordsCollectionKind
)
