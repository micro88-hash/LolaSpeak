package com.lolaspeak.lolaspeak.modules.grammardetails.activity

import com.lolaspeak.lolaspeak.modules.grammardetails.model.GrammarDetailsItem
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.util.List
interface GrammarDetailsActivityInput {

    fun close(): Unit
    fun displayFavoritesScreen(phraseText: String, wordsCollectionKind: WordsCollectionKind, wordsUserPackId: Int): Unit
    fun displayGrammarDetails(originalText: String, recognizedText: String, correctedText: String, incorrectMeaning: Boolean, source: Source, mistakeIndices: List<WordIndex>, improvedIndices: List<WordIndex>, grammarDetailsItems: List<GrammarDetailsItem>): Unit
    fun displayLoaderState(visible: Boolean): Unit
    fun displayWordsCollectionSelector(): Unit
}
