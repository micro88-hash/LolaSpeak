package com.lolaspeak.lolaspeak.modules.wordspractice.interactor

import com.lolaspeak.lolaspeak.extensions.cleaned
import com.lolaspeak.lolaspeak.extensions.getRecognizedWordsIndices
import com.lolaspeak.lolaspeak.modules.languages.helpers.UserLanguageHelper
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordAudioItem
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordsPracticeItem
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordsPracticeItemKind
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordsPracticeItemResult
import com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworkingInput
import com.lolaspeak.lolaspeak.modules.wordspractice.presenter.WordsPracticePresenterInput
import com.lolaspeak.lolaspeak.networking.OfflineMode
import com.lolaspeak.lolaspeak.services.offlinespeech.SherpaOnnxSpeech
import com.lolaspeak.lolaspeak.services.texttospeech.OfflineAudio
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarExerciseType
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarHistoryRequest
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarNextPractice
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest
import com.lolaspeak.lolaspeak.networking.model.words.practice.GrammarTopicResultRequest
import com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeRequest
import com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeResultRequest
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.WordsStartSource
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import com.lolaspeak.lolaspeak.services.grammar.GrammarServiceType
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigServiceInput
import com.lolaspeak.lolaspeak.services.remoteconfig.model.PronunciationSettings
import com.lolaspeak.lolaspeak.services.user.User
import com.lolaspeak.lolaspeak.services.user.UserInput
import java.util.UUID
import java.util.concurrent.atomic.AtomicBoolean
import kotlin.math.ceil
import kotlin.math.roundToInt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class WordsPracticeInteractor(
    private val presenter: WordsPracticePresenterInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val internalAnalyticsV2: InternalAnalyticsV2Input,
    private val wordsPracticeNetworking: WordsPracticeNetworkingInput,
    private val localStorage: LocalStorageInput,
    private val recognizer: RecognizerInput,
    private val grammarService: GrammarServiceType,
    remoteConfigService: RemoteConfigServiceInput,
    private val wordsCollectionKind: WordsCollectionKind,
    private val packId: Int,
    private val words: List<Int>,
    private val difficulty: String,
    private val wordsCount: Int,
    private val journeyItemId: Int,
    private val journeyWordsType: String,
    private val grammarTopicId: Int,
    private val grammarProgramId: Int,
    private val source: Source,
) : WordsPracticeInteractorInput, CoroutineScope by MainScope() {

    private val nextItemDelay: Long = 800L
    private val user: UserInput = User()
    private val pronunciationSettings: PronunciationSettings =
        remoteConfigService.getPronunciationSettings()
    private val practiceSessionId: String = UUID.randomUUID().toString()

    private var practiceItems: List<WordsPracticeItem> = emptyList()
    private val closeModuleRequested = AtomicBoolean(false)
    private val networkRequestInProgress = AtomicBoolean(false)
    private val counterIsVisible = AtomicBoolean(true)
    private val itemsAreReady = AtomicBoolean(false)
    private var currentPracticeItemIndex: Int = 0
    private val correctAnswerIds = linkedSetOf<Int>()
    private val allAnswerIds = linkedSetOf<Int>()
    private var wordsLearnedBeforePractice: Int = 0
    private var wordsInProgressBeforePractice: Int = 0
    private var repetitionStartIndex: Int = -1
    private var lastRecognizedText: String = ""
    private val recognizedIndices = linkedSetOf<Int>()
    private var nextPractice: GrammarNextPractice? = null
    private var theoryId: Int? = null
    private var initializationJob: Job? = null

    private val currentPracticeItem: WordsPracticeItem?
        get() = practiceItems.getOrNull(currentPracticeItemIndex)

    override fun initialize() {
        presenter.presentCounter()
        setRecognizerListener()
        initializationJob = launch(Dispatchers.IO) {
            val wordsPracticeData = if (source == Source.JOURNEY && journeyItemId != 0) {
                wordsPracticeNetworking.getJourneyWordsPracticeData(journeyItemId)
            } else if (grammarTopicId != 0) {
                if (source != Source.SPEAK && source != Source.SEARCH_HISTORY) {
                    wordsPracticeNetworking.postGrammarHistory(
                        GrammarHistoryRequest(
                            grammarProgramId,
                            grammarTopicId,
                            GrammarExerciseType.TOPIC,
                        ),
                    )
                    wordsPracticeNetworking.getGrammarTopicPracticeData(
                        grammarTopicId,
                        grammarProgramId,
                    )
                } else {
                    launch(Dispatchers.IO) {
                        val response = wordsPracticeNetworking.generateAiGrammarSpeaking(grammarTopicId)
                        nextPractice = response?.data
                    }
                    wordsPracticeNetworking.getAiGrammarExercise(grammarTopicId)
                }
            } else {
                val request = if (words.isNotEmpty()) {
                    WordsPracticeRequest(words = words)
                } else if (wordsCollectionKind == WordsCollectionKind.PACKS) {
                    WordsPracticeRequest(
                        wordsType = wordsCollectionKind,
                        packId = packId,
                    )
                } else {
                    WordsPracticeRequest(wordsType = wordsCollectionKind)
                }
                wordsPracticeNetworking.getWordsPracticeData(request)
            }

            if (wordsPracticeData != null) {
                wordsPracticeData.nextPractice?.let { nextPractice = it }
                theoryId = wordsPracticeData.theoryId

                val wordsPracticeMainData = wordsPracticeData.data.filter { it.data != null }
                val wordsPracticeRepeatData = wordsPracticeData.repeatData
                    ?.filter { it.data != null }
                    ?: emptyList()

                if (wordsPracticeMainData.isNotEmpty()) {
                    wordsLearnedBeforePractice = wordsPracticeData.wordsLearnedTotal
                    wordsInProgressBeforePractice = wordsPracticeData.wordsInProgressTotal

                    if (wordsPracticeRepeatData.isNotEmpty()) {
                        repetitionStartIndex = wordsPracticeMainData.size
                    }

                    val translationsEnabled =
                        if (localStorage.currentLanguage == "en") {
                            localStorage.secondLanguage.isNotEmpty()
                        } else {
                            true
                        }

                    practiceItems = (wordsPracticeMainData + wordsPracticeRepeatData).mapNotNull { item ->
                        val kind = WordsPracticeItemKind.parse(item.type)
                        val data = item.data
                        if (kind != null && data != null) {
                            WordsPracticeItem(item.id, kind, data, translationsEnabled)
                        } else {
                            null
                        }
                    }

                    val permissionNeeded = practiceItems.any {
                        it.kind == WordsPracticeItemKind.READ_SPEAK ||
                            it.kind == WordsPracticeItemKind.TRANSLATE_SPEAK
                    }

                    withContext(Dispatchers.Main) {
                        if (permissionNeeded) {
                            presenter.presentPermissionRequest()
                        } else {
                            startPractice()
                        }
                    }
                } else {
                    close()
                }
            } else {
                close()
            }
        }
    }

    override fun onPermissionResult(granted: Boolean) {
        if (!granted) {
            practiceItems = practiceItems.filter {
                it.kind != WordsPracticeItemKind.READ_SPEAK &&
                    it.kind != WordsPracticeItemKind.TRANSLATE_SPEAK
            }
        }
        startPractice()
    }

    private fun startPractice() {
        presenter.presentTheoryButtonState(theoryId != null)
        presenter.presentWordsPracticeItems(practiceItems)
        launch(Dispatchers.IO) {
            val journeyType = getJourneyWordsTypeForAnalytics()
            if (grammarTopicId != 0) {
                mixpanelAnalytics.GRAMMAR_START_EXERCISES()
            } else {
                mixpanelAnalytics.WORDS_START_DAILY_PRACTICE(difficulty, wordsCount, source, journeyType)
            }
            val topicId = if (packId != 0) packId else null
            val wordsStartSource = when {
                source == Source.JOURNEY -> WordsStartSource.JOURNEY
                grammarTopicId != 0 -> WordsStartSource.GRAMMAR
                wordsCollectionKind == WordsCollectionKind.PACKS -> WordsStartSource.TOPIC
                wordsCollectionKind == WordsCollectionKind.IN_PROGRESS -> WordsStartSource.IN_PROGRESS
                wordsCollectionKind == WordsCollectionKind.COMPLETED -> WordsStartSource.LEARNED
                else -> WordsStartSource.NEW
            }
            internalAnalyticsV2.wordsStart(
                wordsStartSource,
                practiceSessionId,
                packId,
            )
        }
    }

    private fun getJourneyWordsTypeForAnalytics(): String = when (journeyWordsType) {
        JourneyWordsProgressRequest.TYPE_WORDS -> "new"
        JourneyWordsProgressRequest.TYPE_WORDS_IN_PROGRESS -> "review"
        else -> ""
    }

    private fun setRecognizerListener() {
        recognizer.setListener(object : RecognizerInput.Callback {
            override fun onRecognitionStart() = Unit

            override fun onRecognized(index: Int, hypothesis: String) {
                if (currentPracticeItemIndex != index) return
                if (currentPracticeItemIndex in recognizedIndices) return

                lastRecognizedText = hypothesis
                val textForRecognition = getTextForRecognition()
                val recognizedWords = textForRecognition.getRecognizedWordsIndices(hypothesis)
                presenter.presentRecognitionResult(
                    currentPracticeItemIndex,
                    textForRecognition,
                    hypothesis,
                    recognizedWords,
                )
                val expectedWordCount = textForRecognition.trim().split(" ").size
                if (recognizedWords.size == expectedWordCount) {
                    recognizedIndices.add(currentPracticeItemIndex)
                    presenter.presentRecognitionProcessing(currentPracticeItemIndex)
                    stopRecognition()
                }
            }

            override fun onFinalResult(index: Int, hypothesis: String) {
                if (currentPracticeItemIndex == index) {
                    if (currentPracticeItemIndex !in recognizedIndices) {
                        lastRecognizedText = hypothesis
                        val textForRecognition = getTextForRecognition()
                        val recognizedWords =
                            textForRecognition.getRecognizedWordsIndices(hypothesis)
                        presenter.presentRecognitionResult(
                            currentPracticeItemIndex,
                            textForRecognition,
                            hypothesis,
                            recognizedWords,
                        )
                    }
                }
                if (currentPracticeItemIndex == index) {
                    presenter.presentFinalRecognitionResult(currentPracticeItemIndex)
                }
            }

            override fun onFileRecorded(index: Int, filepath: String) {
                presenter.presentRecordingFinished(currentPracticeItemIndex, filepath)
            }

            override fun onError(error: String) {
                presenter.presentRecognitionError(currentPracticeItemIndex)
            }

            override fun onUserIsSpeaking(isSpeaking: Boolean) {
                presenter.presentUserIsSpeaking(currentPracticeItemIndex, isSpeaking)
            }

            override fun onUserSpeechAmplitude(amplitude: Int) {
                presenter.presentUserSpeechAmplitude(currentPracticeItemIndex, amplitude)
            }
        })
    }

    override fun startRecognition() {
        presenter.presentBottomGradient(false, false)
        presenter.presentNextButtonState(false)
        lastRecognizedText = ""
        val textForRecognition = getTextForRecognition()
        recognizer.start(
            currentPracticeItemIndex,
            textForRecognition,
            calculateRecognitionTimeout(textForRecognition),
            pronunciationSettings.endOfSpeechTimeout,
            true,
        )
    }

    override fun stopRecognition() {
        recognizer.stop()
    }

    override fun preformExtraRecognition(filepath: String) {
        lastRecognizedText = ""
        launch(Dispatchers.IO) {
            try {
                val recognizedText = grammarService.recognizeText(filepath, false)
                lastRecognizedText = recognizedText
                withContext(Dispatchers.Main) {
                    presenter.presentExtraRecognitionText(currentPracticeItemIndex, recognizedText)
                }
            } catch (_: Exception) {
                withContext(Dispatchers.Main) {
                    presenter.presentRecognitionError(currentPracticeItemIndex)
                }
            }
        }
    }

    override fun close() {
        initializationJob?.cancel()
        stopPlayingAllAudio()
        presenter.releaseResources()
        if (networkRequestInProgress.get()) {
            closeModuleRequested.set(true)
            presenter.showLoader()
        } else {
            presenter.close()
        }
    }

    private fun stopPlayingAllAudio() {
        presenter.stopAudio()
        presenter.stopCongratulationAudio()
    }

    override fun reportIssue() {
        val item = currentPracticeItem ?: return
        if (grammarTopicId != 0) {
            presenter.presentGrammarIssueReportModal(item.id)
        } else {
            presenter.presentWordsIssueReportModal(
                item.data.correctId,
                item.kind.name,
                item.getContentString(lastRecognizedText),
            )
        }
    }

    override fun notifyItemsReady() {
        presenter.hideLoader()
        itemsAreReady.set(true)
        if (!counterIsVisible.get()) {
            showCurrentPracticeItem()
        }
    }

    override fun notifyCounterClosed() {
        counterIsVisible.set(false)
        if (itemsAreReady.get()) {
            showCurrentPracticeItem()
        }
    }

    override fun checkCurrentItem() {
        presenter.presentPracticeItemCheck(currentPracticeItemIndex)
    }

    override fun requestNextItem() {
        currentPracticeItemIndex++
        lastRecognizedText = ""
        stopPlayingAllAudio()
        presenter.presentBottomGradient(false, false)
        if (currentPracticeItemIndex < practiceItems.size) {
            if (currentPracticeItemIndex == repetitionStartIndex) {
                presenter.presentSpacedRepetitionModal(true)
            } else {
                showCurrentPracticeItem()
            }
        } else {
            finishPractice()
        }
    }

    private fun finishPractice() {
        presenter.presentNextButtonState(false)
        val count = localStorage.getWordsPracticeCount(user.id)
        localStorage.setWordsPracticeCount(user.id, count + 1)
        launch(Dispatchers.IO) {
            if (source == Source.JOURNEY && journeyItemId != 0) {
                wordsPracticeNetworking.saveJourneyWordsState(
                    journeyItemId,
                    JourneyWordsProgressRequest(
                        journeyWordsType,
                        JourneyWordsProgressRequest.ACTION_COMPLETED,
                        null,
                    ),
                )
            }
            withContext(Dispatchers.Main) {
                showRewardScreen()
            }
        }
    }

    private fun showRewardScreen() {
        if (practiceItems.isEmpty()) {
            close()
            return
        }
        val wordIds = practiceItems.map { it.data.correctId }
        if (grammarTopicId != 0) {
            mixpanelAnalytics.GRAMMAR_VIEW_EXERCISES_RESULT()
            val quality = ((correctAnswerIds.size.toFloat() / practiceItems.size) * 100).roundToInt()
            presenter.presentGrammarRewardScreen(quality, nextPractice != null)
        } else {
            presenter.presentRewardScreen(
                wordIds,
                correctAnswerIds.size,
                practiceItems.size,
                wordsLearnedBeforePractice,
                wordsInProgressBeforePractice,
            )
            val typeForAnalytics = getJourneyWordsTypeForAnalytics()
            mixpanelAnalytics.WORDS_VIEW_DAILY_PRACTICE_RESULT(
                difficulty,
                wordIds.distinct().size,
                source,
                typeForAnalytics,
            )
        }
    }

    private fun showCurrentPracticeItem() {
        presenter.presentNextButtonState(false)
        presenter.presentPracticeItem(currentPracticeItemIndex)
    }

    override fun processWordsPracticeResult(result: WordsPracticeItemResult) {
        presenter.presentBottomGradient(true, result.isCorrect)
        if (result.isCorrect) {
            correctAnswerIds.add(currentPracticeItemIndex)
            presenter.playCongratulationAudio()
            launch(Dispatchers.Main) {
                delay(nextItemDelay)
                requestNextItem()
            }
        } else {
            correctAnswerIds.remove(currentPracticeItemIndex)
            presenter.presentNextButtonState(true)
        }
        allAnswerIds.add(currentPracticeItemIndex)
        networkRequestInProgress.set(true)
        launch(Dispatchers.IO) {
            if (grammarTopicId != 0) {
                val request = GrammarTopicResultRequest(
                    exerciseItem = result.itemId,
                    trainTotal = 1,
                    mistakeTotal = if (result.isCorrect) null else 1,
                )
                wordsPracticeNetworking.postGrammarTopicProgress(request)
            } else {
                val request = WordsPracticeResultRequest(
                    word = result.wordId,
                    trainTotal = 1,
                    mistakeTotal = if (result.isCorrect) null else 1,
                )
                wordsPracticeNetworking.saveWordsPracticeResult(request)
            }
            networkRequestInProgress.set(false)
            if (closeModuleRequested.get()) {
                withContext(Dispatchers.Main) {
                    presenter.close()
                }
            }
        }
    }

    override fun requestWordAudio(wordAudioItem: WordAudioItem) {
        val audio = wordAudioItem.audio
        if (OfflineMode.enabled && wordAudioItem.text.isNotBlank()) {
            // offline the recording is a CDN URL: the on-device voice says the word / sentence
            OfflineAudio.speak(SherpaOnnxSpeech.context(), wordAudioItem.text) { file ->
                when {
                    file != null -> presenter.presentVoiceOver(file)
                    audio.isNullOrEmpty() -> presenter.presentTextToSpeech(wordAudioItem.text)
                    else -> presenter.presentWordAudioDone()
                }
            }
            return
        }
        if (audio.isNullOrEmpty()) {
            presenter.presentTextToSpeech(wordAudioItem.text)
        } else {
            presenter.presentVoiceOver(audio)
        }
    }

    override fun requestWordAudioDone() {
        presenter.presentWordAudioDone()
    }

    override fun requestSpacedRepetition() {
        presenter.presentSpacedRepetitionModal(false)
        showCurrentPracticeItem()
    }

    override fun closeAfterReward(completedIds: List<Int>) {
        launch(Dispatchers.IO) {
            val quality = correctAnswerIds.size.toFloat() / practiceItems.size
            internalAnalyticsV2.wordsFinish(practiceSessionId, quality, completedIds)
        }
        presenter.presentActivityPackIdAndWordsResult(packId, words)
        close()
    }

    override fun onDestroy() {
        recognizer.destroy()
    }

    override fun requestCantSpeakHint() {
        presenter.presentCantSpeakHint()
    }

    override fun doNotShowSpeakItems() {
        lastRecognizedText = ""
        stopPlayingAllAudio()
        practiceItems = practiceItems.filterIndexed { index, item ->
            index < currentPracticeItemIndex ||
                (item.kind != WordsPracticeItemKind.READ_SPEAK &&
                    item.kind != WordsPracticeItemKind.TRANSLATE_SPEAK)
        }
        if (currentPracticeItemIndex > practiceItems.size - 1) {
            finishPractice()
        } else {
            presenter.presentWordsPracticeItems(practiceItems)
        }
    }

    override fun requestClose() {
        launch(Dispatchers.IO) {
            val completionRate = allAnswerIds.size.toFloat() / practiceItems.size
            internalAnalyticsV2.wordsClose(practiceSessionId, completionRate)
        }
        close()
    }

    override fun tryAgainFromReward() {
        presenter.showLoader()
        resetPractice()
        initialize()
    }

    override fun requestNextPractice() {
        val grammarNextPractice = nextPractice
        if (grammarNextPractice != null) {
            presenter.presentActivityNextPracticeResult(grammarNextPractice)
            presenter.close()
        } else {
            closeAfterReward(emptyList())
        }
    }

    override fun requestTheory() {
        stopPlayingAllAudio()
        theoryId?.let { presenter.presentTheory(it) }
    }

    private fun resetPractice() {
        itemsAreReady.set(false)
        counterIsVisible.set(true)
        closeModuleRequested.set(false)
        networkRequestInProgress.set(false)
        practiceItems = emptyList()
        currentPracticeItemIndex = 0
        lastRecognizedText = ""
        correctAnswerIds.clear()
        allAnswerIds.clear()
        recognizedIndices.clear()
        presenter.presentEmptyPracticeItems()
    }

    private fun getTextForRecognition(): String {
        val item = currentPracticeItem ?: return ""
        return when (item.kind) {
            WordsPracticeItemKind.READ_SPEAK -> item.data.sentence.orEmpty()
            WordsPracticeItemKind.TRANSLATE_SPEAK -> item.data.word.orEmpty()
            else -> ""
        }
    }

    private fun calculateRecognitionTimeout(text: String): Long {
        return (ceil(text.length.toFloat() / pronunciationSettings.phonemesPerSecond.toFloat()).toLong() * 1000L) + 2000L
    }
}
