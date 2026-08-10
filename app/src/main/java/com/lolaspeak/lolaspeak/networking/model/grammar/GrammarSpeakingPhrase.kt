package com.lolaspeak.lolaspeak.networking.model.grammar

import com.google.gson.annotations.SerializedName

data class GrammarSpeakingPhrase(
    val id: Int,
    @SerializedName("content_type")
    val contentType: GrammarSpeakingPhraseContentKind,
    @SerializedName("is_users_phrase")
    val isUsersPhrase: Boolean,
    val content: GrammarSpeakingPhraseContent,
    val progress: GrammarSpeakingPhraseProgress?
)
