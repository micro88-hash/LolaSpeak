package com.lolaspeak.lolaspeak.modules.wordstolearn.interactor

import com.lolaspeak.lolaspeak.modules.languages.helpers.UserLanguageHelper
import com.lolaspeak.lolaspeak.modules.words.networking.WordsNetworkingInput
import com.lolaspeak.lolaspeak.modules.wordstolearn.model.WordsToLearnItem
import com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworkingInput
import com.lolaspeak.lolaspeak.modules.wordstolearn.presenter.WordsToLearnPresenterInput
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.WordSelectionAnswer
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.NewOldTestVariant
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import com.lolaspeak.lolaspeak.services.user.User
import com.lolaspeak.lolaspeak.services.user.UserInput
import io.sentry.SentryBaseEvent
import java.util.ArrayList
import java.util.LinkedHashSet
import java.util.List
import java.util.Set
import java.util.concurrent.atomic.AtomicBoolean
import kotlin.collections.CollectionsKt
import kotlin.coroutines.CoroutineContext
import kotlin.random.Random
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
class WordsToLearnInteractor : WordsToLearnInteractorInput, CoroutineScope {
    private var k: ,
    private val aiContentId: Int
    private var currentWordIndex: Int
    private var desiredWordsCount: Int
    private val internalAnalyticsV2: InternalAnalyticsV2Input
    private var isLoading: AtomicBoolean
    private val journeyItemId: Int
    private val localStorage: LocalStorageInput
    private val mixpanelAnalytics: MixpanelAnalyticsInput
    private val presenter: WordsToLearnPresenterInput
    private val selectedWords: Set<Integer>
    private val showTranslation: Boolean
    private val skippedWords: Set<Integer>
    private val useWordFromWidget: Boolean
    private val user: UserInput
    private val wordAlgoModel: NewOldTestVariant
    private val wordSelectionAnswers: List<WordSelectionAnswer>
    private val wordsNetworking: WordsNetworkingInput
    private var wordsToLearn: List<WordsToLearnItem>
    private val wordsToLearnNetworking: WordsToLearnNetworkingInput
    fun getCoroutineContext(): CoroutineContext {
        return $$delegate_0.getCoroutineContext()
    }
    fun WordsToLearnInteractor(presenter: WordsToLearnPresenterInput, wordsToLearnNetworking: WordsToLearnNetworkingInput, wordsNetworking: WordsNetworkingInput, localStorage: LocalStorageInput, mixpanelAnalytics: MixpanelAnalyticsInput, internalAnalyticsV2: InternalAnalyticsV2Input, i: Int, i2: Int, z: Boolean): public {
        $$delegate_0 = CoroutineScopeKt.MainScope()
        presenter = presenter
        wordsToLearnNetworking = wordsToLearnNetworking
        wordsNetworking = wordsNetworking
        localStorage = localStorage
        mixpanelAnalytics = mixpanelAnalytics
        internalAnalyticsV2 = internalAnalyticsV2
        journeyItemId = i
        aiContentId = i2
        useWordFromWidget = z
        user = User()
        selectedWords = LinkedHashSet()
        skippedWords = LinkedHashSet()
        wordSelectionAnswers = ArrayList()
        wordsToLearn = emptyList()
        isLoading = AtomicBoolean(false)
        showTranslation = !Intrinsics.areEqual(localStorage.getCurrentLanguage(), UserLanguageHelper.ENG_LANG_CODE)
        wordAlgoModel = (NewOldTestVariant) random(NewOldTestVariant.getEntries(), Random.INSTANCE)
    }
    fun getCurrentWord(): WordsToLearnItem {
        return (WordsToLearnItem) getOrNull(wordsToLearn, currentWordIndex)
    }
    fun initialize(): Unit {
        launch(this, Dispatchers.getIO(), null, WordsToLearnInteractor$initialize$1(this, null), 2, null)
    }
    fun requestToClose(): Unit {
        launch(this, Dispatchers.getIO(), null, WordsToLearnInteractor$requestToClose$1(this, null), 2, null)
    }
    fun reportIssue(): Unit {
        val currentWord: WordsToLearnItem = getCurrentWord()
        if (currentWord != null) {
        presenter.presentIssueReportModal(currentWord.getId())
    }
    fun skipCurrentWord(): Unit {
        if (isLoading.get()) {
        return
        val currentWord: WordsToLearnItem = getCurrentWord()
        if (currentWord != null) {
        skippedWords.add(Integer.valueOf(currentWord.getId()))
        wordSelectionAnswers.add(WordSelectionAnswer(currentWord.getId(), true))
        showNextWord()
    }
    fun learnCurrentWord(): Unit {
        if (isLoading.get()) {
        return
        val currentWord: WordsToLearnItem = getCurrentWord()
        if (currentWord != null) {
        selectedWords.add(Integer.valueOf(currentWord.getId()))
        wordSelectionAnswers.add(WordSelectionAnswer(currentWord.getId(), false))
        presenter.presentSelectedWordsCount(selectedWords.size())
        if (selectedWords.size() == desiredWordsCount) {
        finishWithSelectedWords()
        } else {
        showNextWord()
    }
    fun finishWithSelectedWords(): Unit {
        isLoading.set(true)
        presenter.presentButtonsEnabledState(false)
        val wordsToLearnInteractor: WordsToLearnInteractor = this
        launch(wordsToLearnInteractor, Dispatchers.getIO(), null, WordsToLearnInteractor$finishWithSelectedWords$1(this, null), 2, null)
        launch(wordsToLearnInteractor, Dispatchers.getIO(), null, WordsToLearnInteractor$finishWithSelectedWords$2(this, null), 2, null)
    }
    fun playCurrentWordSound(): Unit {
        if (getCurrentWord() != null) {
        val currentWord: WordsToLearnItem = getCurrentWord()
        Intrinsics.checkNotNull(currentWord)
        if (currentWord.getAudio().length() > 0) {
        val wordsToLearnPresenterInput: WordsToLearnPresenterInput = presenter
        val currentWord2: WordsToLearnItem = getCurrentWord()
        Intrinsics.checkNotNull(currentWord2)
        wordsToLearnPresenterInput.presentWordSoundPlay(currentWord2.getAudio())
    }
    fun stopCurrentWordSound(): Unit {
        presenter.presentWordSoundStop()
    }
    fun requestScrollToCurrentWord(): Unit {
        presenter.presentWordItem(currentWordIndex)
    }
    fun requestPracticeIfNoMoreWords(): Unit {
        if (!selectedWords.isEmpty()) {
        finishWithSelectedWords()
        } else {
        finishWithAlreadyLearnedWords()
    }
    fun finishWithAlreadyLearnedWords(): Unit {
        launch(this, Dispatchers.getIO(), null, WordsToLearnInteractor$finishWithAlreadyLearnedWords$1(this, null), 2, null)
    }
    fun showNextWord(): Unit {
        stopCurrentWordSound()
        val i: Int = currentWordIndex + 1
        if (i < wordsToLearn.size()) {
        currentWordIndex = i
        requestScrollToCurrentWord()
        } else {
        if (aiContentId != 0) {
        finishWithSelectedWords()
        return
        isLoading.set(true)
        presenter.presentButtonsEnabledState(false)
        launch(this, Dispatchers.getIO(), null, WordsToLearnInteractor$showNextWord$1(this, i, null), 2, null)
    }
}
