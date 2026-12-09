package com.lolaspeak.lolaspeak.modules.grammardetails.interactor

import com.lolaspeak.lolaspeak.modules.grammardetails.model.GrammarDetailsItem
import com.lolaspeak.lolaspeak.modules.grammardetails.presenter.GrammarDetailsPresenterInput
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import com.lolaspeak.lolaspeak.services.grammardetails.GrammarDetailsServiceType
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class GrammarDetailsInteractor(
    private val presenter: GrammarDetailsPresenterInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val grammarDetailsService: GrammarDetailsServiceType,
    private val localStorage: LocalStorageInput,
    private val originalText: String,
    private val originalTextEnglish: String,
    private val recognizedText: String,
    private val targetText: String,
    private val mistakeIndices: List<WordIndex>,
    private val improvedIndices: List<WordIndex>,
    private val incorrectMeaning: Boolean,
    private val grammarTask: String?,
    private val assignmentText: String?,
    private val source: Source
) : GrammarDetailsInteractorInput, CoroutineScope by MainScope() {

    override fun initialize() {
        launch(Dispatchers.IO) {
            val language = localStorage.currentLanguage
            val grammarDetailsItems = if (!incorrectMeaning) {
                val result = grammarDetailsService.getGrammarDetails(
                    recognizedText,
                    targetText,
                    language,
                    grammarTask,
                    assignmentText
                )
                val items = if (result != null) {
                    result.map { GrammarDetailsItem(it) }
                } else {
                    emptyList()
                }
                items.firstOrNull()?.isExpanded = true
                items
            } else {
                emptyList()
            }
            val correctedTextToShow = if (incorrectMeaning) {
                originalTextEnglish
            } else {
                targetText
            }
            withContext(Dispatchers.Main) {
                presenter.presentGrammarDetails(
                    originalText,
                    recognizedText,
                    correctedTextToShow,
                    incorrectMeaning,
                    source,
                    mistakeIndices,
                    improvedIndices,
                    grammarDetailsItems
                )
                presenter.presentLoaderState(false)
            }
        }
    }

    override fun requestToClose() {
        presenter.close()
    }

    override fun requestWordsCollectionSelector() {
        presenter.presentWordsCollectionSelector()
    }

    override fun requestFavoritesAdd(wordsCollectionKind: WordsCollectionKind, wordsUserPackId: Int) {
        val phrase = if (incorrectMeaning) {
            originalTextEnglish
        } else {
            targetText
        }
        presenter.presentFavoritesScreen(phrase, wordsCollectionKind, wordsUserPackId)
    }
}
