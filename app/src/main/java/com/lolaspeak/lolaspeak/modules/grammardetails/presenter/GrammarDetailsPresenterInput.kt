package com.lolaspeak.lolaspeak.modules.grammardetails.presenter

import com.lolaspeak.lolaspeak.modules.grammardetails.model.GrammarDetailsItem
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source

interface GrammarDetailsPresenterInput {
    fun close()
    fun presentLoaderState(visible: Boolean)
    fun presentGrammarDetails(
        originalText: String,
        recognizedText: String,
        correctedText: String,
        incorrectMeaning: Boolean,
        source: Source,
        mistakeIndices: List<WordIndex>,
        improvedIndices: List<WordIndex>,
        grammarDetailsItems: List<GrammarDetailsItem>
    )
    fun presentWordsCollectionSelector()
    fun presentFavoritesScreen(
        phraseText: String,
        wordsCollectionKind: WordsCollectionKind,
        wordsUserPackId: Int
    )
}
