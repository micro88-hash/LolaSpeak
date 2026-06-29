package com.lolaspeak.lolaspeak.networking.model.grammar

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
import java.util.List
data class GrammarSpeakingResponse(
    @SerializedName("cefr_level")
    val cefrLevel: Int,
    val id: Int,
    @SerializedName("is_user_phrase_map")
    val isUserPhraseMap: List<Boolean>,
    val next: GrammarSpeakingPhrase,
    @SerializedName("next_practice")
    val nextPractice: GrammarNextPractice,
    val phrases: List<GrammarSpeakingPhrase>,
    val started: Boolean,
    @SerializedName("theory_id")
    val theoryId: Integer,
    val title: String,
    val topic: String,
    @SerializedName("total_phrases")
    val totalPhrases: Int,
    @SerializedName("total_phrases_count")
    val totalPhrasesCount: Int
)
