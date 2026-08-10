package com.lolaspeak.lolaspeak.networking.model.words.practice

import com.google.gson.annotations.SerializedName
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarNextPractice

data class WordsPracticeDataResponse(
    val data: List<WordsPracticeItem>,
    @SerializedName("repeat_data")
    val repeatData: List<WordsPracticeItem>?,
    @SerializedName("theory_id")
    val theoryId: Int?,
    @SerializedName("speakable_total_in_progress")
    val wordsInProgressTotal: Int,
    @SerializedName("speakable_total_completed")
    val wordsLearnedTotal: Int,
    @SerializedName("next_practice")
    val nextPractice: GrammarNextPractice?,
)
