package com.lolaspeak.lolaspeak.networking.model.grammar

import com.google.gson.annotations.SerializedName

data class GrammarSpeakingProgressResponse(
    val completed: Boolean,
    @SerializedName("next_answer")
    val nextAnswer: GrammarSpeakingPhrase?,
    @SerializedName("next_phrases")
    val nextPhrases: List<GrammarSpeakingPhrase>
)
