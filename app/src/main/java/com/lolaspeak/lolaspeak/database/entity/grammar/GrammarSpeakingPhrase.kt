package com.lolaspeak.lolaspeak.database.entity.grammar

import androidx.room.ColumnInfo

data class GrammarSpeakingPhrase(
    val content: GrammarSpeakingPhraseContent,
    @ColumnInfo("content_type")
    val contentType: GrammarSpeakingPhraseContentKind,
    val id: Int,
    @ColumnInfo("is_users_phrase")
    val isUsersPhrase: Boolean,
    val progress: GrammarSpeakingPhraseProgress?
)
