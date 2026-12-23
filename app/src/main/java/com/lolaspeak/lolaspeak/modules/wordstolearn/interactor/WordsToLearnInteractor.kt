package com.lolaspeak.lolaspeak.modules.wordstolearn.interactor

import com.lolaspeak.lolaspeak.services.offlinespeech.SherpaOnnxSpeech
import com.lolaspeak.lolaspeak.services.texttospeech.OfflineAudio
import com.lolaspeak.lolaspeak.modules.words.networking.WordsNetworkingInput
import com.lolaspeak.lolaspeak.modules.wordstolearn.model.WordsToLearnItem
import com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworkingInput
import com.lolaspeak.lolaspeak.modules.wordstolearn.presenter.WordsToLearnPresenterInput
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.WordSelectionAnswer
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.NewOldTestVariant
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import com.lolaspeak.lolaspeak.services.user.User
import com.lolaspeak.lolaspeak.services.user.UserInput
import java.util.concurrent.atomic.AtomicBoolean
import kotlin.random.Random
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.async
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class WordsToLearnInteractor(
    private val presenter: WordsToLearnPresenterInput,
    private val wordsToLearnNetworking: WordsToLearnNetworkingInput,
    private val wordsNetworking: WordsNetworkingInput,
    private val localStorage: LocalStorageInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val internalAnalyticsV2: InternalAnalyticsV2Input,
    private val journeyItemId: Int,
    private val aiContentId: Int,
    private val useWordFromWidget: Boolean
) : WordsToLearnInteractorInput, CoroutineScope by MainScope() {

    private val user: UserInput = User()
    private val selectedWords: MutableSet<Int> = LinkedHashSet()
    private val skippedWords: MutableSet<Int> = LinkedHashSet()
    private val wordSelectionAnswers: MutableList<WordSelectionAnswer> = ArrayList()
    private var wordsToLearn: List<WordsToLearnItem> = emptyList()
    private var currentWordIndex = 0
    private var isLoading = AtomicBoolean(false)
    private val showTranslation = localStorage.currentLanguage != "en"
    private var desiredWordsCount = 0
    private val wordAlgoModel = NewOldTestVariant.entries.random(Random)

    private val currentWord: WordsToLearnItem?
        get() = wordsToLearn.getOrNull(currentWordIndex)

    override fun initialize() {
        launch(Dispatchers.IO) {
            val result = when {
                aiContentId != 0 -> {
                    val resultDeferred = async {
                        wordsToLearnNetworking.getAiWordsToLearn(aiContentId)
                    }
                    val wordsUpdateDataDeferred = async {
                        wordsNetworking.getWordsUpdateData()
                    }
                    desiredWordsCount =
                        wordsUpdateDataDeferred.await()?.unspeakableWordsCount ?: 0
                    resultDeferred.await()
                }
                journeyItemId != 0 -> {
                    var result = wordsToLearnNetworking.getJourneyWordsToLearn(journeyItemId)
                    desiredWordsCount = result?.unspeakableWordsCount ?: 0
                    if (result?.data.isNullOrEmpty()) {
                        result = wordsToLearnNetworking.getWordsToLearn(
                            false,
                            NewOldTestVariant.OLD
                        )
                        if (desiredWordsCount == 0) {
                            desiredWordsCount =
                                result?.unspeakableWordsCount ?: DEFAULT_WORDS_COUNT
                        }
                    }
                    result
                }
                useWordFromWidget -> {
                    val result = wordsToLearnNetworking.getWordsToLearn(
                        true,
                        NewOldTestVariant.OLD
                    )
                    desiredWordsCount =
                        result?.unspeakableWordsCount ?: DEFAULT_WORDS_COUNT
                    result
                }
                else -> {
                    val result = wordsToLearnNetworking.getWordsToLearn(
                        false,
                        wordAlgoModel
                    )
                    desiredWordsCount =
                        result?.unspeakableWordsCount ?: DEFAULT_WORDS_COUNT
                    result
                }
            }
            if (result != null) {
                wordsToLearn = result.data
                    .filterNotNull()
                    .map { WordsToLearnItem(it, showTranslation) }
                withContext(Dispatchers.Main) {
                    presenter.presentTotalWordsCount(desiredWordsCount)
                    presenter.presentSelectedWordsCount(0)
                    if (wordsToLearn.isEmpty()) {
                        if (aiContentId != 0) {
                            requestToClose()
                        } else {
                            presenter.presentNoMoreWordsModal()
                        }
                    } else {
                        presenter.presentWordsToLearn(wordsToLearn)
                        if (!localStorage.getWordsToLearnTooltipsShown(user.id)) {
                            localStorage.setWordsToLearnTooltipsShown(user.id, true)
                            val showTranslationTooltip =
                                localStorage.currentLanguage != "en"
                            presenter.presentWordsToLearnTooltips(showTranslationTooltip)
                        }
                    }
                    presenter.presentLoaderState(false)
                }
            } else {
                requestToClose()
            }
        }
    }

    override fun requestToClose() {
        launch(Dispatchers.IO) {
            if (wordSelectionAnswers.isNotEmpty()) {
                wordsToLearnNetworking.saveSelectedWords(wordSelectionAnswers, false)
            }
            withContext(Dispatchers.Main) {
                presenter.close()
            }
        }
    }

    override fun reportIssue() {
        val word = currentWord
        if (word != null) {
            presenter.presentIssueReportModal(word.id)
        }
    }

    override fun skipCurrentWord() {
        if (isLoading.get()) {
            return
        }
        val word = currentWord
        if (word != null) {
            skippedWords.add(word.id)
            wordSelectionAnswers.add(WordSelectionAnswer(word.id, true))
        }
        showNextWord()
    }

    override fun learnCurrentWord() {
        if (isLoading.get()) {
            return
        }
        val word = currentWord
        if (word != null) {
            selectedWords.add(word.id)
            wordSelectionAnswers.add(WordSelectionAnswer(word.id, false))
        }
        presenter.presentSelectedWordsCount(selectedWords.size)
        if (selectedWords.size == desiredWordsCount) {
            finishWithSelectedWords()
        } else {
            showNextWord()
        }
    }

    private fun finishWithSelectedWords() {
        isLoading.set(true)
        presenter.presentButtonsEnabledState(false)
        launch(Dispatchers.IO) {
            internalAnalyticsV2.wordsAddToPractice(selectedWords.toList())
            if (journeyItemId == 0 && !useWordFromWidget) {
                val totalWordsShown = skippedWords.size + selectedWords.size
                if (totalWordsShown > 0) {
                    val skipRate = skippedWords.size.toFloat() / totalWordsShown
                    internalAnalyticsV2.wordAlgoTest(wordAlgoModel, skipRate)
                }
            }
        }
        launch(Dispatchers.IO) {
            if (journeyItemId != 0) {
                wordsToLearnNetworking.saveJourneyWordsState(
                    journeyItemId,
                    JourneyWordsProgressRequest(
                        JourneyWordsProgressRequest.TYPE_WORDS,
                        JourneyWordsProgressRequest.ACTION_STARTED,
                        selectedWords.toList()
                    )
                )
            }
            withContext(Dispatchers.Main) {
                presenter.presentSelectedWordsResult(selectedWords, useWordFromWidget)
                requestToClose()
            }
        }
    }

    override fun playCurrentWordSound() {
        val word = currentWord
        if (word != null && word.audio.isNotEmpty()) {
            // offline the recording (CDN URL) is replaced by the on-device voice saying the word
            OfflineAudio.resolve(SherpaOnnxSpeech.context(), word.audio, word.word) { source ->
                presenter.presentWordSoundPlay(source)
            }
        }
    }

    override fun stopCurrentWordSound() {
        presenter.presentWordSoundStop()
    }

    override fun requestScrollToCurrentWord() {
        presenter.presentWordItem(currentWordIndex)
    }

    override fun requestPracticeIfNoMoreWords() {
        if (selectedWords.isNotEmpty()) {
            finishWithSelectedWords()
        } else {
            finishWithAlreadyLearnedWords()
        }
    }

    private fun finishWithAlreadyLearnedWords() {
        launch(Dispatchers.IO) {
            if (journeyItemId != 0) {
                wordsToLearnNetworking.saveJourneyWordsState(
                    journeyItemId,
                    JourneyWordsProgressRequest(
                        JourneyWordsProgressRequest.TYPE_WORDS,
                        JourneyWordsProgressRequest.ACTION_COMPLETED,
                        null
                    )
                )
            }
            withContext(Dispatchers.Main) {
                presenter.presentAlreadyLearnedWordsResult()
                requestToClose()
            }
        }
    }

    private fun showNextWord() {
        stopCurrentWordSound()
        val newWordIndex = currentWordIndex + 1
        if (newWordIndex < wordsToLearn.size) {
            currentWordIndex = newWordIndex
            requestScrollToCurrentWord()
            return
        }
        if (aiContentId != 0) {
            finishWithSelectedWords()
            return
        }
        isLoading.set(true)
        presenter.presentButtonsEnabledState(false)
        launch(Dispatchers.IO) {
            if (wordSelectionAnswers.isNotEmpty()) {
                wordsToLearnNetworking.saveSelectedWords(wordSelectionAnswers, true)
            }
            val algo = if (useWordFromWidget) {
                NewOldTestVariant.OLD
            } else {
                wordAlgoModel
            }
            val result = wordsToLearnNetworking.getWordsToLearn(false, algo)
            if (result != null) {
                wordSelectionAnswers.clear()
                val moreWordsToLearn = result.data
                    .filterNotNull()
                    .map { WordsToLearnItem(it, showTranslation) }
                wordsToLearn = wordsToLearn + moreWordsToLearn
                withContext(Dispatchers.Main) {
                    if (moreWordsToLearn.isEmpty()) {
                        presenter.presentNoMoreWordsModal()
                    } else {
                        currentWordIndex = newWordIndex
                        presenter.presentWordsToLearn(wordsToLearn)
                    }
                }
            }
            isLoading.set(false)
            withContext(Dispatchers.Main) {
                presenter.presentButtonsEnabledState(true)
            }
        }
    }

    companion object {
        private const val DEFAULT_WORDS_COUNT = 2
    }
}
