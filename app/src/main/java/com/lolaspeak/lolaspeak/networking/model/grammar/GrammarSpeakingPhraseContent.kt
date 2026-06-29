package com.lolaspeak.lolaspeak.networking.model.grammar

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
data class GrammarSpeakingPhraseContent(
    @SerializedName("english_sentence")
    val englishSentence: String,
    @SerializedName("text_localized")
    val textLocalized: String,
    @SerializedName("text_source")
    val textSource: String,
    @SerializedName("text_to_show")
    val textToShow: String
)
