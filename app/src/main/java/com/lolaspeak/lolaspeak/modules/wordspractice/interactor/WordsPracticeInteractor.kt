package com.lolaspeak.lolaspeak.modules.wordspractice.interactor

import com.lolaspeak.lolaspeak.extensions.StringExtKt
import com.lolaspeak.lolaspeak.modules.languages.helpers.UserLanguageHelper
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordAudioItem
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordsPracticeItem
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordsPracticeItemKind
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordsPracticeItemResult
import com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworkingInput
import com.lolaspeak.lolaspeak.modules.wordspractice.presenter.WordsPracticePresenterInput
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarNextPractice
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeItemData
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import com.lolaspeak.lolaspeak.services.grammar.GrammarServiceType
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigServiceInput
import com.lolaspeak.lolaspeak.services.remoteconfig.model.PronunciationSettings
import com.lolaspeak.lolaspeak.services.user.User
import com.lolaspeak.lolaspeak.services.user.UserInput
import io.sentry.SentryBaseEvent
import java.util.ArrayList
import java.util.Iterator
import java.util.LinkedHashSet
import java.util.List
import java.util.Set
import java.util.UUID
import java.util.concurrent.CancellationException
import java.util.concurrent.atomic.AtomicBoolean
import kotlin.collections.CollectionsKt
import kotlin.coroutines.CoroutineContext
import kotlin.math.MathKt
import kotlin.text.StringsKt
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
class WordsPracticeInteractor : WordsPracticeInteractorInput, CoroutineScope {
    private var k: ,
    private val allAnswerIds: Set<Integer>
    private val closeModuleRequested: AtomicBoolean
    private val correctAnswerIds: Set<Integer>
    private val counterIsVisible: AtomicBoolean
    private var currentPracticeItemIndex: Int
    private val difficulty: String
    private val grammarProgramId: Int
    private val grammarService: GrammarServiceType
    private val grammarTopicId: Int
    private var initializationJob: Job
    private val internalAnalyticsV2: InternalAnalyticsV2Input
    private val itemsAreReady: AtomicBoolean
    private val journeyItemId: Int
    private val journeyWordsType: String
    private var lastRecognizedText: String
    private val localStorage: LocalStorageInput
    private val mixpanelAnalytics: MixpanelAnalyticsInput
    private val networkRequestInProgress: AtomicBoolean
    private val nextItemDelay: Long
    private var nextPractice: GrammarNextPractice
    private val packId: Int
    private var practiceItems: List<WordsPracticeItem>
    private val practiceSessionId: String
    private val presenter: WordsPracticePresenterInput
    private val pronunciationSettings: PronunciationSettings
    private val recognizedIndices: Set<Integer>
    private val recognizer: RecognizerInput
    private var repetitionStartIndex: Int
    private val source: Source
    private var theoryId: Integer
    private val user: UserInput
    private val words: List<Integer>
    private val wordsCollectionKind: WordsCollectionKind
    private val wordsCount: Int
    private var wordsInProgressBeforePractice: Int
    private var wordsLearnedBeforePractice: Int
    private val wordsPracticeNetworking: WordsPracticeNetworkingInput
    fun startPractice(): Unit {
        presenter.presentTheoryButtonState(theoryId != null)
        presenter.presentWordsPracticeItems(practiceItems)
        launch(this, Dispatchers.getIO(), null, WordsPracticeInteractor$startPractice$1(this, null), 2, null)
    }
    fun getJourneyWordsTypeForAnalytics(): String {
        val str: String = journeyWordsType
        return Intrinsics.areEqual(str, JourneyWordsProgressRequest.TYPE_WORDS) ? "new" : Intrinsics.areEqual(str, JourneyWordsProgressRequest.TYPE_WORDS_IN_PROGRESS) ? "review" : ""
    }
    fun setRecognizerListener(): Unit {
        recognizer.setListener(RecognizerInput.Callback() {             override // com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput.Callback
        void onRecognitionStart() {
        override // com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput.Callback
        void onRecognized(int index, String hypothesis) {
        int i
        Set set
        int i2
        String textForRecognition
        WordsPracticePresenterInput wordsPracticePresenterInput
        int i3
        Set set2
        int i4
        WordsPracticePresenterInput wordsPracticePresenterInput2
        int i5
        i = WordsPracticeInteractor.currentPracticeItemIndex
        if (i == index) {
        set = WordsPracticeInteractor.recognizedIndices
        i2 = WordsPracticeInteractor.currentPracticeItemIndex
        if (set.contains(Integer.valueOf(i2))) {
        return
        WordsPracticeInteractor.lastRecognizedText = hypothesis
        textForRecognition = WordsPracticeInteractor.getTextForRecognition()
        List<WordIndex> recognizedWordsIndices$default = StringExtKt.getRecognizedWordsIndices$default(textForRecognition, hypothesis, null, 2, null)
        wordsPracticePresenterInput = WordsPracticeInteractor.presenter
        i3 = WordsPracticeInteractor.currentPracticeItemIndex
        wordsPracticePresenterInput.presentRecognitionResult(i3, textForRecognition, hypothesis, recognizedWordsIndices$default)
        if (recognizedWordsIndices$default.size() == split$default((CharSequence) trim((CharSequence) textForRecognition).toString(), String[]{" "}, false, 0, 6, (Object) null).toArray(String[0]).length) {
        set2 = WordsPracticeInteractor.recognizedIndices
        i4 = WordsPracticeInteractor.currentPracticeItemIndex
        set2.add(Integer.valueOf(i4))
        wordsPracticePresenterInput2 = WordsPracticeInteractor.presenter
        i5 = WordsPracticeInteractor.currentPracticeItemIndex
        wordsPracticePresenterInput2.presentRecognitionProcessing(i5)
        WordsPracticeInteractor.stopRecognition()
        override // com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput.Callback
        void onFinalResult(int index, String hypothesis) {
        int i
        int i2
        WordsPracticePresenterInput wordsPracticePresenterInput
        int i3
        Set set
        int i4
        String textForRecognition
        WordsPracticePresenterInput wordsPracticePresenterInput2
        int i5
        i = WordsPracticeInteractor.currentPracticeItemIndex
        if (i == index) {
        set = WordsPracticeInteractor.recognizedIndices
        i4 = WordsPracticeInteractor.currentPracticeItemIndex
        if (!set.contains(Integer.valueOf(i4))) {
        WordsPracticeInteractor.lastRecognizedText = hypothesis
        textForRecognition = WordsPracticeInteractor.getTextForRecognition()
        List<WordIndex> recognizedWordsIndices$default = StringExtKt.getRecognizedWordsIndices$default(textForRecognition, hypothesis, null, 2, null)
        wordsPracticePresenterInput2 = WordsPracticeInteractor.presenter
        i5 = WordsPracticeInteractor.currentPracticeItemIndex
        wordsPracticePresenterInput2.presentRecognitionResult(i5, textForRecognition, hypothesis, recognizedWordsIndices$default)
        i2 = WordsPracticeInteractor.currentPracticeItemIndex
        if (i2 == index) {
        wordsPracticePresenterInput = WordsPracticeInteractor.presenter
        i3 = WordsPracticeInteractor.currentPracticeItemIndex
        wordsPracticePresenterInput.presentFinalRecognitionResult(i3)
        override // com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput.Callback
        void onFileRecorded(int index, String filepath) {
        WordsPracticePresenterInput wordsPracticePresenterInput
        int i
        wordsPracticePresenterInput = WordsPracticeInteractor.presenter
        i = WordsPracticeInteractor.currentPracticeItemIndex
        wordsPracticePresenterInput.presentRecordingFinished(i, filepath)
        override // com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput.Callback
        void onError(String error) {
        WordsPracticePresenterInput wordsPracticePresenterInput
        int i
        wordsPracticePresenterInput = WordsPracticeInteractor.presenter
        i = WordsPracticeInteractor.currentPracticeItemIndex
        wordsPracticePresenterInput.presentRecognitionError(i)
        override // com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput.Callback
        void onUserIsSpeaking(boolean isSpeaking) {
        WordsPracticePresenterInput wordsPracticePresenterInput
        int i
        wordsPracticePresenterInput = WordsPracticeInteractor.presenter
        i = WordsPracticeInteractor.currentPracticeItemIndex
        wordsPracticePresenterInput.presentUserIsSpeaking(i, isSpeaking)
        override // com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput.Callback
        void onUserSpeechAmplitude(int amplitude) {
        WordsPracticePresenterInput wordsPracticePresenterInput
        int i
        wordsPracticePresenterInput = WordsPracticeInteractor.presenter
        i = WordsPracticeInteractor.currentPracticeItemIndex
        wordsPracticePresenterInput.presentUserSpeechAmplitude(i, amplitude)
        })
    }
    fun startRecognition(): Unit {
        presenter.presentBottomGradient(false, false)
        presenter.presentNextButtonState(false)
        lastRecognizedText = ""
        val textForRecognition: String = getTextForRecognition()
        recognizer.start(currentPracticeItemIndex, textForRecognition, calculateRecognitionTimeout(textForRecognition), pronunciationSettings.getEndOfSpeechTimeout(), true)
    }
    fun stopRecognition(): Unit {
        recognizer.stop()
    }
    fun preformExtraRecognition(filepath: String): Unit {
        lastRecognizedText = ""
        launch(this, Dispatchers.getIO(), null, WordsPracticeInteractor$preformExtraRecognition$1(this, filepath, null), 2, null)
    }
    fun close(): Unit {
        val job: Job = initializationJob
        if (job != null) {
        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null)
        stopPlayingAllAudio()
        presenter.releaseResources()
        if (networkRequestInProgress.get()) {
        closeModuleRequested.set(true)
        presenter.showLoader()
        } else {
        presenter.close()
    }
    fun stopPlayingAllAudio(): Unit {
        presenter.stopAudio()
        presenter.stopCongratulationAudio()
    }
    fun reportIssue(): Unit {
        val currentPracticeItem: WordsPracticeItem = getCurrentPracticeItem()
        if (currentPracticeItem != null) {
        if (grammarTopicId != 0) {
        presenter.presentGrammarIssueReportModal(currentPracticeItem.getId())
        } else {
        presenter.presentWordsIssueReportModal(currentPracticeItem.getData().getCorrectId(), currentPracticeItem.getKind().name(), currentPracticeItem.getContentString(lastRecognizedText))
    }
    fun notifyItemsReady(): Unit {
        presenter.hideLoader()
        itemsAreReady.set(true)
        if (counterIsVisible.get()) {
        return
        showCurrentPracticeItem()
    }
    fun notifyCounterClosed(): Unit {
        counterIsVisible.set(false)
        if (itemsAreReady.get()) {
        showCurrentPracticeItem()
    }
    fun checkCurrentItem(): Unit {
        presenter.presentPracticeItemCheck(currentPracticeItemIndex)
    }
    fun requestNextItem(): Unit {
        currentPracticeItemIndex++
        lastRecognizedText = ""
        stopPlayingAllAudio()
        presenter.presentBottomGradient(false, false)
        if (currentPracticeItemIndex < practiceItems.size()) {
        if (currentPracticeItemIndex == repetitionStartIndex) {
        presenter.presentSpacedRepetitionModal(true)
        return
        } else {
        showCurrentPracticeItem()
        return
        finishPractice()
    }
    fun finishPractice(): Unit {
        presenter.presentNextButtonState(false)
        localStorage.setWordsPracticeCount(user.getId(), localStorage.getWordsPracticeCount(user.getId()) + 1)
        launch(this, Dispatchers.getIO(), null, WordsPracticeInteractor$finishPractice$1(this, null), 2, null)
    }
    fun showRewardScreen(): Unit {
        if (!practiceItems.isEmpty()) {
        val list: List<WordsPracticeItem> = practiceItems
        val arrayList: ArrayList = ArrayList(collectionSizeOrDefault(list, 10))
        val it: Iterator<T> = list.iterator()
        while (it.hasNext()) {
        arrayList.add(Integer.valueOf(((WordsPracticeItem) it.next()).getData().getCorrectId()))
        val arrayList2: ArrayList = arrayList
        if (grammarTopicId != 0) {
        mixpanelAnalytics.GRAMMAR_VIEW_EXERCISES_RESULT()
        presenter.presentGrammarRewardScreen(MathKt.roundToInt((correctAnswerIds.size() / practiceItems.size()) * 100), nextPractice != null)
        return
        } else {
        presenter.presentRewardScreen(arrayList2, correctAnswerIds.size(), practiceItems.size(), wordsLearnedBeforePractice, wordsInProgressBeforePractice)
        mixpanelAnalytics.WORDS_VIEW_DAILY_PRACTICE_RESULT(difficulty, distinct(arrayList2).size(), source, getJourneyWordsTypeForAnalytics())
        return
        close()
    }
    fun showCurrentPracticeItem(): Unit {
        presenter.presentNextButtonState(false)
        presenter.presentPracticeItem(currentPracticeItemIndex)
    }
    fun processWordsPracticeResult(result: WordsPracticeItemResult): Unit {
        presenter.presentBottomGradient(true, result.isCorrect())
        if (result.isCorrect()) {
        correctAnswerIds.add(Integer.valueOf(currentPracticeItemIndex))
        presenter.playCongratulationAudio()
        launch(this, Dispatchers.getMain(), null, WordsPracticeInteractor$processWordsPracticeResult$1(this, null), 2, null)
        } else {
        correctAnswerIds.remove(Integer.valueOf(currentPracticeItemIndex))
        presenter.presentNextButtonState(true)
        allAnswerIds.add(Integer.valueOf(currentPracticeItemIndex))
        networkRequestInProgress.set(true)
        launch(this, Dispatchers.getIO(), null, WordsPracticeInteractor$processWordsPracticeResult$2(this, result, null), 2, null)
    }
    fun requestWordAudio(wordAudioItem: WordAudioItem): Unit {
        val audio: String = wordAudioItem.getAudio()
        if (audio == null || audio.length() == 0) {
        presenter.presentTextToSpeech(wordAudioItem.getText())
        } else {
        presenter.presentVoiceOver(wordAudioItem.getAudio())
    }
    fun requestWordAudioDone(): Unit {
        presenter.presentWordAudioDone()
    }
    fun requestSpacedRepetition(): Unit {
        presenter.presentSpacedRepetitionModal(false)
        showCurrentPracticeItem()
    }
    fun closeAfterReward(completedIds: List<Integer>): Unit {
        launch(this, Dispatchers.getIO(), null, WordsPracticeInteractor$closeAfterReward$1(this, completedIds, null), 2, null)
        presenter.presentActivityPackIdAndWordsResult(packId, words)
        close()
    }
    fun onDestroy(): Unit {
        recognizer.destroy()
    }
    fun requestCantSpeakHint(): Unit {
        presenter.presentCantSpeakHint()
    }
    fun doNotShowSpeakItems(): Unit {
        lastRecognizedText = ""
        stopPlayingAllAudio()
        val list: List<WordsPracticeItem> = practiceItems
        val arrayList: ArrayList = ArrayList()
        val i: Int = 0
        for (Object obj : list) {
        val i2: Int = i + 1
        if (i < 0) {
        throwIndexOverflow()
        val wordsPracticeItem: WordsPracticeItem = (WordsPracticeItem) obj
        if (i < currentPracticeItemIndex || (wordsPracticeItem.getKind() != WordsPracticeItemKind.READ_SPEAK && wordsPracticeItem.getKind() != WordsPracticeItemKind.TRANSLATE_SPEAK)) {
        arrayList.add(obj)
        i = i2
        practiceItems = arrayList
        if (currentPracticeItemIndex > r1.size() - 1) {
        finishPractice()
        } else {
        presenter.presentWordsPracticeItems(practiceItems)
    }
    fun requestClose(): Unit {
        launch(this, Dispatchers.getIO(), null, WordsPracticeInteractor$requestClose$1(this, null), 2, null)
        close()
    }
    fun tryAgainFromReward(): Unit {
        presenter.showLoader()
        resetPractice()
        initialize()
    }
    fun requestNextPractice(): Unit {
        val grammarNextPractice: GrammarNextPractice = nextPractice
        if (grammarNextPractice != null) {
        val wordsPracticePresenterInput: WordsPracticePresenterInput = presenter
        Intrinsics.checkNotNull(grammarNextPractice)
        wordsPracticePresenterInput.presentActivityNextPracticeResult(grammarNextPractice)
        presenter.close()
        return
        closeAfterReward(emptyList())
    }
    fun requestTheory(): Unit {
        stopPlayingAllAudio()
        val num: Integer = theoryId
        if (num != null) {
        presenter.presentTheory(num.intValue())
    }
    fun resetPractice(): Unit {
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
    fun getTextForRecognition(): String {
        WordsPracticeItemData data
        String sentence
        WordsPracticeItem currentPracticeItem
        WordsPracticeItemData data2
        String word
        val currentPracticeItem2: WordsPracticeItem = getCurrentPracticeItem()
        val kind: WordsPracticeItemKind = currentPracticeItem2 != null ? currentPracticeItem2.getKind() : null
        val i: Int = kind == null ? -1 : WhenMappings.$EnumSwitchMapping$0[kind.ordinal()]
        if (i != 1) {
        return (i != 2 || (currentPracticeItem = getCurrentPracticeItem()) == null || (data2 = currentPracticeItem.getData()) == null || (word = data2.getWord()) == null) ? "" : word
        val currentPracticeItem3: WordsPracticeItem = getCurrentPracticeItem()
        return (currentPracticeItem3 == null || (data = currentPracticeItem3.getData()) == null || (sentence = data.getSentence()) == null) ? "" : sentence
    }
    fun calculateRecognitionTimeout(text: String): Long {
        return (((long) Math.ceil(text.length() / pronunciationSettings.getPhonemesPerSecond())) * 1000) + 2000
    }
}
