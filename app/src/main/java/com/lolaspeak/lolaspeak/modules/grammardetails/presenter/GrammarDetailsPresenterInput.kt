package com.lolaspeak.lolaspeak.modules.grammardetails.presenter

import com.lolaspeak.lolaspeak.modules.grammardetails.model.GrammarDetailsItem
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.util.List
interface GrammarDetailsPresenterInput {

    fun close(): Unit
    fun presentFavoritesScreen(phraseText: String, wordsCollectionKind: WordsCollectionKind, wordsUserPackId: Int): Unit
    fun presentGrammarDetails(originalText: String, recognizedText: String, correctedText: String, incorrectMeaning: Boolean, source: Source, mistakeIndices: List<WordIndex>, improvedIndices: List<WordIndex>, grammarDetailsItems: List<GrammarDetailsItem>): Unit
    fun presentLoaderState(visible: Boolean): Unit
    fun presentWordsCollectionSelector(): Unit
}
