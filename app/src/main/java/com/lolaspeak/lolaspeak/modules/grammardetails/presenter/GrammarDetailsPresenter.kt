package com.lolaspeak.lolaspeak.modules.grammardetails.presenter

import com.lolaspeak.lolaspeak.modules.grammardetails.activity.GrammarDetailsActivityInput
import com.lolaspeak.lolaspeak.modules.grammardetails.model.GrammarDetailsItem
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.lang.ref.WeakReference
import java.util.List
class GrammarDetailsPresenter : GrammarDetailsPresenterInput {
    private var xi: ,
    fun GrammarDetailsPresenter(activity: WeakReference<GrammarDetailsActivityInput>): public {
        activity = activity
    }
    fun close(): Unit {
        val grammarDetailsActivityInput: GrammarDetailsActivityInput = activity.get()
        if (grammarDetailsActivityInput != null) {
        grammarDetailsActivityInput.close()
    }
    fun presentLoaderState(visible: Boolean): Unit {
        val grammarDetailsActivityInput: GrammarDetailsActivityInput = activity.get()
        if (grammarDetailsActivityInput != null) {
        grammarDetailsActivityInput.displayLoaderState(visible)
    }
    fun presentGrammarDetails(originalText: String, recognizedText: String, correctedText: String, incorrectMeaning: Boolean, source: Source, mistakeIndices: List<WordIndex>, improvedIndices: List<WordIndex>, grammarDetailsItems: List<GrammarDetailsItem>): Unit {
        val grammarDetailsActivityInput: GrammarDetailsActivityInput = activity.get()
        if (grammarDetailsActivityInput != null) {
        grammarDetailsActivityInput.displayGrammarDetails(originalText, recognizedText, correctedText, incorrectMeaning, source, mistakeIndices, improvedIndices, grammarDetailsItems)
    }
    fun presentWordsCollectionSelector(): Unit {
        val grammarDetailsActivityInput: GrammarDetailsActivityInput = activity.get()
        if (grammarDetailsActivityInput != null) {
        grammarDetailsActivityInput.displayWordsCollectionSelector()
    }
    fun presentFavoritesScreen(phraseText: String, wordsCollectionKind: WordsCollectionKind, wordsUserPackId: Int): Unit {
        val grammarDetailsActivityInput: GrammarDetailsActivityInput = activity.get()
        if (grammarDetailsActivityInput != null) {
        grammarDetailsActivityInput.displayFavoritesScreen(phraseText, wordsCollectionKind, wordsUserPackId)
    }
}
