package com.lolaspeak.lolaspeak.database.entity.grammar

import androidx.room.ColumnInfo

data class GrammarSpeakingPhraseContent(
    @ColumnInfo("english_sentence")
    val englishSentence: String,
    @ColumnInfo("text_localized")
    val textLocalized: String,
    @ColumnInfo("text_source")
    val textSource: String,
    @ColumnInfo("text_to_show")
    val textToShow: String
)
