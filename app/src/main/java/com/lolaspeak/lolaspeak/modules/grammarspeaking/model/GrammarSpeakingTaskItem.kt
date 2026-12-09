package com.lolaspeak.lolaspeak.modules.grammarspeaking.model

import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingPhrase

data class GrammarSpeakingTaskItem(
    val id: Int,
    val targetSentence: String,
    val textLocalized: String,
    val textSource: String,
    val textToShow: String,
    val correct: Boolean,
    val recognizedText: String
) {
    constructor(model: GrammarSpeakingPhrase) : this(
        id = model.id,
        targetSentence = model.content.englishSentence,
        textLocalized = model.content.textLocalized,
        textSource = model.content.textSource,
        textToShow = model.content.textToShow,
        correct = model.progress?.quality == 100,
        recognizedText = model.progress?.recognizedText ?: ""
    )
}
