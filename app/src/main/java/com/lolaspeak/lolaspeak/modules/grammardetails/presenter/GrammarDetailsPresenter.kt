package com.lolaspeak.lolaspeak.modules.grammardetails.presenter

import com.lolaspeak.lolaspeak.modules.grammardetails.activity.GrammarDetailsActivityInput
import com.lolaspeak.lolaspeak.modules.grammardetails.model.GrammarDetailsItem
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.lang.ref.WeakReference

class GrammarDetailsPresenter(
    private val activity: WeakReference<GrammarDetailsActivityInput>
) : GrammarDetailsPresenterInput {

    override fun close() {
        activity.get()?.close()
    }

    override fun presentLoaderState(visible: Boolean) {
        activity.get()?.displayLoaderState(visible)
    }

    override fun presentGrammarDetails(
        originalText: String,
        recognizedText: String,
        correctedText: String,
        incorrectMeaning: Boolean,
        source: Source,
        mistakeIndices: List<WordIndex>,
        improvedIndices: List<WordIndex>,
        grammarDetailsItems: List<GrammarDetailsItem>
    ) {
        activity.get()?.displayGrammarDetails(
            originalText,
            recognizedText,
            correctedText,
            incorrectMeaning,
            source,
            mistakeIndices,
            improvedIndices,
            grammarDetailsItems
        )
    }

    override fun presentWordsCollectionSelector() {
        activity.get()?.displayWordsCollectionSelector()
    }

    override fun presentFavoritesScreen(
        phraseText: String,
        wordsCollectionKind: WordsCollectionKind,
        wordsUserPackId: Int
    ) {
        activity.get()?.displayFavoritesScreen(phraseText, wordsCollectionKind, wordsUserPackId)
    }
}
