package com.lolaspeak.lolaspeak.modules.grammardetails.interactor

import com.lolaspeak.lolaspeak.modules.grammardetails.presenter.GrammarDetailsPresenterInput
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import com.lolaspeak.lolaspeak.services.grammardetails.GrammarDetailsServiceType
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import java.util.List
import kotlin.coroutines.CoroutineContext
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
class GrammarDetailsInteractor : GrammarDetailsInteractorInput, CoroutineScope {
    private var k: ,
    private val assignmentText: String
    private val grammarDetailsService: GrammarDetailsServiceType
    private val grammarTask: String
    private val improvedIndices: List<WordIndex>
    private val incorrectMeaning: Boolean
    private val localStorage: LocalStorageInput
    private val mistakeIndices: List<WordIndex>
    private val mixpanelAnalytics: MixpanelAnalyticsInput
    private val originalText: String
    private val originalTextEnglish: String
    private val presenter: GrammarDetailsPresenterInput
    private val recognizedText: String
    private val source: Source
    private val targetText: String
    fun getCoroutineContext(): CoroutineContext {
        return $$delegate_0.getCoroutineContext()
    }
    fun GrammarDetailsInteractor(presenter: GrammarDetailsPresenterInput, mixpanelAnalytics: MixpanelAnalyticsInput, grammarDetailsService: GrammarDetailsServiceType, localStorage: LocalStorageInput, originalText: String, originalTextEnglish: String, recognizedText: String, targetText: String, mistakeIndices: List<WordIndex>, improvedIndices: List<WordIndex>, z: Boolean, str: String, str2: String, source: Source): public {
        $$delegate_0 = CoroutineScopeKt.MainScope()
        presenter = presenter
        mixpanelAnalytics = mixpanelAnalytics
        grammarDetailsService = grammarDetailsService
        localStorage = localStorage
        originalText = originalText
        originalTextEnglish = originalTextEnglish
        recognizedText = recognizedText
        targetText = targetText
        mistakeIndices = mistakeIndices
        improvedIndices = improvedIndices
        incorrectMeaning = z
        grammarTask = str
        assignmentText = str2
        source = source
    }
    fun initialize(): Unit {
        launch(this, Dispatchers.getIO(), null, GrammarDetailsInteractor$initialize$1(this, null), 2, null)
    }
    fun requestToClose(): Unit {
        presenter.close()
    }
    fun requestWordsCollectionSelector(): Unit {
        presenter.presentWordsCollectionSelector()
    }
    fun requestFavoritesAdd(wordsCollectionKind: WordsCollectionKind, wordsUserPackId: Int): Unit {
        presenter.presentFavoritesScreen(incorrectMeaning ? originalTextEnglish : targetText, wordsCollectionKind, wordsUserPackId)
    }
}
