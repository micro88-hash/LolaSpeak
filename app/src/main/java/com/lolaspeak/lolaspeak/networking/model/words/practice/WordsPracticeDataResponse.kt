package com.lolaspeak.lolaspeak.networking.model.words.practice

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarNextPractice
import java.util.List
data class WordsPracticeDataResponse(
    val data: List<WordsPracticeItem>,
    @SerializedName("next_practice")
    val nextPractice: GrammarNextPractice,
    @SerializedName("repeat_data")
    val repeatData: List<WordsPracticeItem>,
    @SerializedName("theory_id")
    val theoryId: Integer,
    @SerializedName("speakable_total_in_progress")
    val wordsInProgressTotal: Int,
    @SerializedName("speakable_total_completed")
    val wordsLearnedTotal: Int
)
