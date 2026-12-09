package com.lolaspeak.lolaspeak.networking.model.grammar

import com.google.gson.annotations.SerializedName

data class GrammarSpeakingResponse(
    val id: Int,
    val title: String,
    val topic: String,
    @SerializedName("cefr_level")
    val cefrLevel: Int,
    @SerializedName("theory_id")
    val theoryId: Int?,
    @SerializedName("is_user_phrase_map")
    val isUserPhraseMap: List<Boolean>,
    @SerializedName("total_phrases_count")
    val totalPhrasesCount: Int,
    val started: Boolean,
    val phrases: List<GrammarSpeakingPhrase>,
    val next: GrammarSpeakingPhrase?,
    @SerializedName("next_practice")
    val nextPractice: GrammarNextPractice?
)
