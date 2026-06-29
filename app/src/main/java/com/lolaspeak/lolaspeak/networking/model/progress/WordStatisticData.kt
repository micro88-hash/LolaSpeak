package com.lolaspeak.lolaspeak.networking.model.progress

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
data class WordStatisticData(
    @SerializedName("advanced_vocabulary")
    val advancedVocabulary: WordsStatisticItem,
    val idioms: WordsStatisticItem,
    @SerializedName("phrasal_verbs")
    val phrasalVerbs: WordsStatisticItem,
    val slang: WordsStatisticItem
)
