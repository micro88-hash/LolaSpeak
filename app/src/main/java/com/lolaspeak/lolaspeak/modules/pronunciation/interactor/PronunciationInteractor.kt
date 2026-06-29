package com.lolaspeak.lolaspeak.modules.pronunciation.interactor

import android.media.AudioAttributes
import android.media.MediaPlayer
import com.danikula.videocache.HttpProxyCacheServer
import com.lolaspeak.lolaspeak.extensions.StringExtKt
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.FavoritesWordsAddedSource
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel
import com.lolaspeak.lolaspeak.modules.languages.helpers.UserLanguageHelper
import com.lolaspeak.lolaspeak.modules.pronunciation.model.PronunciationPhraseItem
import com.lolaspeak.lolaspeak.modules.pronunciation.model.PronunciationState
import com.lolaspeak.lolaspeak.modules.pronunciation.networking.PronunciationNetworkingInput
import com.lolaspeak.lolaspeak.modules.pronunciation.presenter.PronunciationPresenterInput
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationPhrase
import com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationProgressRequestData
import com.lolaspeak.lolaspeak.networking.model.pronunciation.TranscriptionElement
import com.lolaspeak.lolaspeak.notifications.ScheduledNotificationContentHelper
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import com.lolaspeak.lolaspeak.services.pronunciation.PronunciationServiceType
import com.lolaspeak.lolaspeak.services.pronunciation.model.ProcessedPronunciationResult
import com.lolaspeak.lolaspeak.services.pronunciation.model.PronunciationResponse
import com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigServiceInput
import com.lolaspeak.lolaspeak.services.remoteconfig.model.PronunciationSettings
import com.lolaspeak.lolaspeak.services.user.User
import com.lolaspeak.lolaspeak.services.user.UserInput
import io.sentry.SentryBaseEvent
import java.io.IOException
import java.util.ArrayList
import java.util.Iterator
import java.util.LinkedHashMap
import java.util.List
import java.util.Map
import java.util.UUID
import java.util.concurrent.atomic.AtomicBoolean
import kotlin.NoWhenBranchMatchedException
import kotlin.Unit
import kotlin.collections.CollectionsKt
import kotlin.coroutines.CoroutineContext
import kotlin.jvm.functions.Function0
import kotlin.math.MathKt
import kotlin.random.Random
import kotlin.text.StringsKt
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
class PronunciationInteractor : PronunciationInteractorInput, CoroutineScope {
    private var k: ,
    private var analyticsResults: Integer>
    private var closeModuleRequested: AtomicBoolean
    private var currentPhraseIndex: Int
    private val episodeId: Int
    private var globalTranscriptionElements: List<TranscriptionElement>
    private val internalAnalytics: InternalAnalyticsInput
    private val internalAnalyticsV2: InternalAnalyticsV2Input
    private val isAiContent: Boolean
    private var lastFullyRecognizedIndex: Integer
    private val localStorage: LocalStorageInput
    private var mediaPlayer: MediaPlayer
    private val mixpanelAnalytics: MixpanelAnalyticsInput
    private var networkRequestInProgress: AtomicBoolean
    private val packId: Int
    private var phrases: List<PronunciationPhraseItem>
    private val practiceSessionId: String
    private val presenter: PronunciationPresenterInput
    private val pronunciationNetworking: PronunciationNetworkingInput
    private val pronunciationService: PronunciationServiceType
    private val pronunciationSettings: PronunciationSettings
    private val proxy: HttpProxyCacheServer
    private val recognizer: RecognizerInput
    private var recordedFileUploadSuccessCallback: Function0<Unit>
    private val remoteConfigService: RemoteConfigServiceInput
    private var results: PronunciationProgressRequestData>
    private var resultsBelow100Count: Int
    private val source: Source
    private var state: PronunciationState
    private val translationsEnabled: Boolean
    private val unitId: Integer
    private val user: UserInput
    fun getCurrentPhrase(): PronunciationPhraseItem {
        return (PronunciationPhraseItem) getOrNull(phrases, currentPhraseIndex)
    }
    fun setState(state: PronunciationState): Unit {
        state = state
        presenter.presentState(state)
    }
    fun initialize(): Unit {
        String str
        presenter.presentDifficulty(localStorage.getIsBeginnerModel())
        val androidPronunciationServers: List<String> = remoteConfigService.getAndroidPronunciationServers()
        val pronunciationServiceType: PronunciationServiceType = pronunciationService
        val list: List<String> = androidPronunciationServers
        if (!list.isEmpty()) {
        str = (String) random(list, Random.INSTANCE)
        } else {
        str = ""
        pronunciationServiceType.setServerUrl(str)
        launch(this, Dispatchers.getIO(), null, PronunciationInteractor$initialize$1(this, null), 2, null)
    }
    fun setRecognizerListener(): Unit {
        recognizer.setListener(RecognizerInput.Callback() {             override // com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput.Callback
        void onFinalResult(int index, String hypothesis) {
        override // com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput.Callback
        void onRecognized(int index, String hypothesis) {
        PronunciationPhraseItem currentPhrase
        PronunciationPhraseItem currentPhrase2
        PronunciationPhraseItem currentPhrase3
        PronunciationPresenterInput pronunciationPresenterInput
        Integer num
        currentPhrase = PronunciationInteractor.getCurrentPhrase()
        if (currentPhrase != null) {
        currentPhrase2 = PronunciationInteractor.getCurrentPhrase()
        Intrinsics.checkNotNull(currentPhrase2)
        if (currentPhrase2.getModel().getId() == index) {
        currentPhrase3 = PronunciationInteractor.getCurrentPhrase()
        Intrinsics.checkNotNull(currentPhrase3)
        val text: String = currentPhrase3.getModel().getText()
        List<WordIndex> recognizedWordsIndices$default = StringExtKt.getRecognizedWordsIndices$default(text, hypothesis, null, 2, null)
        pronunciationPresenterInput = PronunciationInteractor.presenter
        pronunciationPresenterInput.presentRecognitionPhrase(text, recognizedWordsIndices$default)
        if (recognizedWordsIndices$default.size() == split$default((CharSequence) trim((CharSequence) text).toString(), String[]{" "}, false, 0, 6, (Object) null).toArray(String[0]).length) {
        num = PronunciationInteractor.lastFullyRecognizedIndex
        if (num != null && num.intValue() == index) {
        return
        PronunciationInteractor.lastFullyRecognizedIndex = Integer.valueOf(index)
        override // com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput.Callback
        void onFileRecorded(int index, String filepath) {
        PronunciationPhraseItem currentPhrase
        PronunciationPhrase model
        PronunciationPhraseItem currentPhrase2
        String str
        PronunciationServiceType pronunciationServiceType
        PronunciationPhrase model2
        String transcription
        currentPhrase = PronunciationInteractor.getCurrentPhrase()
        if (currentPhrase == null || (model = currentPhrase.getModel()) == null || index != model.getId()) {
        return
        PronunciationInteractor.setState(PronunciationState.RECOGNITION)
        currentPhrase2 = PronunciationInteractor.getCurrentPhrase()
        if (currentPhrase2 == null || (model2 = currentPhrase2.getModel()) == null || (transcription = model2.getTranscription()) == null || (str = StringExtKt.getCleaned(transcription)) == null) {
        str = ""
        pronunciationServiceType = PronunciationInteractor.pronunciationService
        pronunciationServiceType.recognize(filepath, str)
        override // com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput.Callback
        void onError(String error) {
        PronunciationInteractor.setStoppedOrInitialState()
        override // com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput.Callback
        void onUserIsSpeaking(boolean isSpeaking) {
        PronunciationPresenterInput pronunciationPresenterInput
        pronunciationPresenterInput = PronunciationInteractor.presenter
        pronunciationPresenterInput.presentUserIsSpeaking(isSpeaking)
        override // com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput.Callback
        void onUserSpeechAmplitude(int amplitude) {
        PronunciationPresenterInput pronunciationPresenterInput
        pronunciationPresenterInput = PronunciationInteractor.presenter
        pronunciationPresenterInput.presentUserSpeechAmplitude(amplitude)
        override // com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput.Callback
        void onRecognitionStart() {
        PronunciationInteractor.lastFullyRecognizedIndex = null
        })
    }
    fun setPronunciationListener(): Unit {
        pronunciationService.setListener(PronunciationServiceType.PronunciationListener() {             override // com.lolaspeak.lolaspeak.services.pronunciation.PronunciationServiceType.PronunciationListener
        void pronunciationOnRecognized(PronunciationResponse response, String filePath) {
        PronunciationPhraseItem currentPhrase
        LocalStorageInput localStorageInput
        EnglishLevel englishLevel
        Map map
        LocalStorageInput localStorageInput2
        PronunciationSettings pronunciationSettings
        int sensitivity
        Map map2
        Map map3
        Map map4
        Map map5
        Map map6
        Map map7
        Map map8
        PronunciationPresenterInput pronunciationPresenterInput
        PronunciationPresenterInput pronunciationPresenterInput2
        PronunciationPresenterInput pronunciationPresenterInput3
        int i
        Map map9
        LocalStorageInput localStorageInput3
        int i2
        int i3
        LocalStorageInput localStorageInput4
        UserInput userInput
        LocalStorageInput localStorageInput5
        UserInput userInput2
        Map map10
        LocalStorageInput localStorageInput6
        Map map11
        Map map12
        PronunciationPresenterInput pronunciationPresenterInput4
        LocalStorageInput localStorageInput7
        UserInput userInput3
        LocalStorageInput localStorageInput8
        UserInput userInput4
        PronunciationPresenterInput pronunciationPresenterInput5
        PronunciationSettings pronunciationSettings2
        Map map13
        Integer num
        PronunciationInteractor.setState(PronunciationState.STOPPED)
        currentPhrase = PronunciationInteractor.getCurrentPhrase()
        if (currentPhrase == null) {
        return
        localStorageInput = PronunciationInteractor.localStorage
        if (localStorageInput.getIsBeginnerModel()) {
        englishLevel = EnglishLevel.INTERMEDIATE
        } else {
        englishLevel = EnglishLevel.ADVANCED
        val englishLevel2: String = englishLevel.toString()
        map = PronunciationInteractor.results
        if (map.get(Integer.valueOf(currentPhrase.getModel().getId())) == null) {
        map13 = PronunciationInteractor.results
        val valueOf: Integer = Integer.valueOf(currentPhrase.getModel().getId())
        val id: Int = currentPhrase.getModel().getId()
        num = PronunciationInteractor.unitId
        map13.put(valueOf, PronunciationProgressRequestData(null, id, 0.0f, 0.0f, 0.0f, 0.0f, num, null, null, englishLevel2, 445, null))
        val companion: Companion = PronunciationServiceType.INSTANCE
        val cleaned: String = StringExtKt.getCleaned(currentPhrase.getModel().getTranscription())
        localStorageInput2 = PronunciationInteractor.localStorage
        if (localStorageInput2.getIsBeginnerModel()) {
        pronunciationSettings2 = PronunciationInteractor.pronunciationSettings
        sensitivity = pronunciationSettings2.getBeginnerSensitivity()
        } else {
        pronunciationSettings = PronunciationInteractor.pronunciationSettings
        sensitivity = pronunciationSettings.getSensitivity()
        ProcessedPronunciationResult processRecognitionResult$default = PronunciationServiceType.Companion.processRecognitionResult$default(companion, cleaned, sensitivity, response.getCharLevelsProbs(), null, 8, null)
        val processedResult: ProcessedPronunciationResult = currentPhrase.getProcessedResult()
        val score: Float = processedResult != null ? processedResult.getScore() : 0.0f
        val score2: Float = processRecognitionResult$default.getScore()
        map2 = PronunciationInteractor.results
        val pronunciationProgressRequestData: PronunciationProgressRequestData = (PronunciationProgressRequestData) map2.get(Integer.valueOf(currentPhrase.getModel().getId()))
        if (pronunciationProgressRequestData != null) {
        pronunciationProgressRequestData.setQuality(score2)
        map3 = PronunciationInteractor.results
        val pronunciationProgressRequestData2: PronunciationProgressRequestData = (PronunciationProgressRequestData) map3.get(Integer.valueOf(currentPhrase.getModel().getId()))
        if (pronunciationProgressRequestData2 != null) {
        pronunciationProgressRequestData2.setEnglishLevel(englishLevel2)
        map4 = PronunciationInteractor.results
        val pronunciationProgressRequestData3: PronunciationProgressRequestData = (PronunciationProgressRequestData) map4.get(Integer.valueOf(currentPhrase.getModel().getId()))
        if (pronunciationProgressRequestData3 != null) {
        pronunciationProgressRequestData3.setResults(response.getResult())
        map5 = PronunciationInteractor.results
        val pronunciationProgressRequestData4: PronunciationProgressRequestData = (PronunciationProgressRequestData) map5.get(Integer.valueOf(currentPhrase.getModel().getId()))
        if (pronunciationProgressRequestData4 != null) {
        pronunciationProgressRequestData4.setPhonemesProbabilities(response.getCharLevelsProbs())
        map6 = PronunciationInteractor.results
        val pronunciationProgressRequestData5: PronunciationProgressRequestData = (PronunciationProgressRequestData) map6.get(Integer.valueOf(currentPhrase.getModel().getId()))
        if (pronunciationProgressRequestData5 != null) {
        pronunciationProgressRequestData5.setFluencyQuality(response.getFluency())
        map7 = PronunciationInteractor.results
        val pronunciationProgressRequestData6: PronunciationProgressRequestData = (PronunciationProgressRequestData) map7.get(Integer.valueOf(currentPhrase.getModel().getId()))
        if (pronunciationProgressRequestData6 != null) {
        pronunciationProgressRequestData6.setIntonationQuality(response.getIntonation())
        map8 = PronunciationInteractor.results
        val pronunciationProgressRequestData7: PronunciationProgressRequestData = (PronunciationProgressRequestData) map8.get(Integer.valueOf(currentPhrase.getModel().getId()))
        if (pronunciationProgressRequestData7 != null) {
        pronunciationProgressRequestData7.setCharsPerSecond(response.getCharsPerSecond())
        PronunciationInteractor.updateDetailsButton(processRecognitionResult$default)
        pronunciationPresenterInput = PronunciationInteractor.presenter
        pronunciationPresenterInput.presentRecognitionResult(processRecognitionResult$default)
        pronunciationPresenterInput2 = PronunciationInteractor.presenter
        pronunciationPresenterInput2.presentScoreResult(MathKt.roundToInt(score2), MathKt.roundToInt(score))
        pronunciationPresenterInput3 = PronunciationInteractor.presenter
        pronunciationPresenterInput3.stopVideo()
        i = PronunciationInteractor.currentPhraseIndex
        if (i == 0) {
        localStorageInput7 = PronunciationInteractor.localStorage
        userInput3 = PronunciationInteractor.user
        if (!localStorageInput7.getPhrasesFirstResultTooltipsShown(userInput3.getId())) {
        localStorageInput8 = PronunciationInteractor.localStorage
        userInput4 = PronunciationInteractor.user
        localStorageInput8.setPhrasesFirstResultTooltipsShown(userInput4.getId(), true)
        pronunciationPresenterInput5 = PronunciationInteractor.presenter
        pronunciationPresenterInput5.presentFirstResultTooltips()
        currentPhrase.setProcessedResult(processRecognitionResult$default)
        map9 = PronunciationInteractor.results
        val pronunciationProgressRequestData8: PronunciationProgressRequestData = (PronunciationProgressRequestData) map9.get(Integer.valueOf(currentPhrase.getModel().getId()))
        if (Intrinsics.areEqual(pronunciationProgressRequestData8 != null ? Float.valueOf(pronunciationProgressRequestData8.getQuality()) : null, 100.0f)) {
        pronunciationPresenterInput4 = PronunciationInteractor.presenter
        pronunciationPresenterInput4.presentCongratulation(MathKt.roundToInt(100.0f - score))
        } else {
        localStorageInput3 = PronunciationInteractor.localStorage
        if (!localStorageInput3.getIsBeginnerModel()) {
        val pronunciationInteractor: PronunciationInteractor = PronunciationInteractor.this
        i2 = pronunciationInteractor.resultsBelow100Count
        pronunciationInteractor.resultsBelow100Count = i2 + 1
        i3 = PronunciationInteractor.resultsBelow100Count
        if (i3 >= 3) {
        localStorageInput4 = PronunciationInteractor.localStorage
        userInput = PronunciationInteractor.user
        if (!localStorageInput4.getPronunciationDifficultyWizardShown(userInput.getId())) {
        localStorageInput5 = PronunciationInteractor.localStorage
        userInput2 = PronunciationInteractor.user
        localStorageInput5.setPronunciationDifficultyWizardShown(userInput2.getId(), true)
        PronunciationInteractor.showPronunciationDifficultyWizard()
        val pronunciationInteractor2: PronunciationInteractor = PronunciationInteractor.this
        map10 = pronunciationInteractor2.results
        val obj: Any = map10.get(Integer.valueOf(currentPhrase.getModel().getId()))
        Intrinsics.checkNotNull(obj)
        pronunciationInteractor2.saveRecognitionResult((PronunciationProgressRequestData) obj, filePath)
        val scheduledNotificationContentHelper: ScheduledNotificationContentHelper = ScheduledNotificationContentHelper.INSTANCE
        localStorageInput6 = PronunciationInteractor.localStorage
        scheduledNotificationContentHelper.updateLastActivity(localStorageInput6)
        map11 = PronunciationInteractor.results
        val pronunciationProgressRequestData9: PronunciationProgressRequestData = (PronunciationProgressRequestData) map11.get(Integer.valueOf(currentPhrase.getModel().getId()))
        if (pronunciationProgressRequestData9 != null) {
        val pronunciationInteractor3: PronunciationInteractor = PronunciationInteractor.this
        map12 = pronunciationInteractor3.analyticsResults
        map12.put(currentPhrase.getModel().getText(), Integer.valueOf(MathKt.roundToInt(pronunciationProgressRequestData9.getQuality())))
        launch(pronunciationInteractor3, Dispatchers.getIO(), null, PronunciationInteractor$setPronunciationListener$1$pronunciationOnRecognized$1$1(pronunciationInteractor3, pronunciationProgressRequestData9, null), 2, null)
        override // com.lolaspeak.lolaspeak.services.pronunciation.PronunciationServiceType.PronunciationListener
        void pronunciationOnError(Exception exception) {
        PronunciationInteractor.setStoppedOrInitialState()
        })
    }
    fun setActivityResult(): Unit {
        if (results.isEmpty()) {
        return
        Map<Integer, PronunciationProgressRequestData> map = results
        val arrayList: ArrayList = ArrayList(map.size())
        Iterator<Map.Entry<Integer, PronunciationProgressRequestData>> it = map.entrySet().iterator()
        while (it.hasNext()) {
        arrayList.add(Float.valueOf(it.next().getValue().getQuality()))
        val averageOfFloat: Double = averageOfFloat(arrayList)
        presenter.setActivityResult(Double.isNaN(averageOfFloat) ? 0 : MathKt.roundToInt(averageOfFloat), analyticsResults.size())
    }
    fun toggleRecording(): Unit {
        val i: Int = WhenMappings.$EnumSwitchMapping$0[state.ordinal()]
        if (i == 1 || i == 2) {
        startNewRecording()
        } else if (i == 3) {
        recognizer.stop()
        } else if (i != 4) {
        throw NoWhenBranchMatchedException()
    }
    fun startRecording(): Unit {
        if (state == PronunciationState.STOPPED || state == PronunciationState.INITIAL) {
        startNewRecording()
    }
    fun startNewRecording(): Unit {
        recordedFileUploadSuccessCallback = null
        stopPlayingAllAudio()
        val currentPhrase: PronunciationPhraseItem = getCurrentPhrase()
        if (currentPhrase == null) {
        return
        setState(PronunciationState.RECORDING)
        recognizer.start(currentPhrase.getModel().getId(), currentPhrase.getModel().getText(), calculatePhraseTimeout(), pronunciationSettings.getEndOfSpeechTimeout(), false)
    }
    fun stopCurrentRecording(): Unit {
        if (state == PronunciationState.RECORDING) {
        recognizer.stop()
    }
    fun calculatePhraseTimeout(): Long {
        if (getCurrentPhrase() == null) {
        return 0L
        return (((long) Math.ceil(StringExtKt.getCleaned(r0.getModel().getTranscription()).length() / pronunciationSettings.getPhonemesPerSecond())) * 1000) + 2000
    }
    fun close(): Unit {
        setActivityResult()
        stopPlayingAllAudio()
        pronunciationService.cancel()
        recognizer.destroy()
        presenter.releaseResources()
        if (networkRequestInProgress.get()) {
        closeModuleRequested.set(true)
        presenter.showLoader()
        } else {
        presenter.close()
        if (analyticsResults.isEmpty()) {
        return
        mixpanelAnalytics.PRONUNCIATION_CLOSED(analyticsResults, source)
    }
    fun setCurrentPhraseIndex(index: Int): Unit {
        String str
        currentPhraseIndex = index
        stopPlayingAllAudio()
        pronunciationService.cancel()
        launch(this, Dispatchers.getIO(), null, PronunciationInteractor$setCurrentPhraseIndex$1(this, null), 2, null)
        recordedFileUploadSuccessCallback = null
        setStoppedOrInitialState()
        val currentPhrase: PronunciationPhraseItem = getCurrentPhrase()
        if (currentPhrase == null) {
        return
        val pronunciationProgressRequestData: PronunciationProgressRequestData = results.get(Integer.valueOf(currentPhrase.getModel().getId()))
        if (pronunciationProgressRequestData == null || (str = pronunciationProgressRequestData.getAudioFile()) == null) {
        str = ""
        if (str.length() == 0) {
        presenter.hideReplayButton()
        } else {
        presenter.presentReplayButtonPlay()
        updateDetailsButton(currentPhrase.getProcessedResult())
        presenter.presentScrollProgress(currentPhraseIndex + 1)
        presenter.presentNextButtonText(currentPhraseIndex == phrases.size() - 1)
        presenter.presentBottomButtons(currentPhraseIndex == 0)
        presenter.stopVideo()
        if (currentPhrase.getProcessedResult() == null) {
        val coverVideo: String = currentPhrase.getModel().getCoverVideo()
        if (coverVideo != null && coverVideo.length() != 0) {
        presenter.playVideo(currentPhrase.getModel().getCoverVideo())
        } else {
        val coverImage: String = currentPhrase.getModel().getCoverImage()
        if (coverImage == null || coverImage.length() == 0) {
        presenter.playLocalVideo(index)
        if (currentPhraseIndex == 0 && !localStorage.getPhrasesTapAndSpeakTooltipShown(user.getId())) {
        localStorage.setPhrasesTapAndSpeakTooltipShown(user.getId(), true)
        presenter.presentTapAndSpeakTooltip()
        if (currentPhraseIndex != 1 || localStorage.getPhrasesSecondPhraseTooltipsShown(user.getId())) {
        return
        localStorage.setPhrasesSecondPhraseTooltipsShown(user.getId(), true)
        presenter.presentSecondPhraseTooltips(translationsEnabled)
    }
    fun setStoppedOrInitialState(): Unit {
        val currentPhrase: PronunciationPhraseItem = getCurrentPhrase()
        if ((currentPhrase != null ? currentPhrase.getProcessedResult() : null) != null) {
        setState(PronunciationState.STOPPED)
        } else {
        setState(PronunciationState.INITIAL)
    }
    fun stopPlayingAllAudio(): Unit {
        presenter.stopNativeSpeakerPlayer()
        presenter.stopCongratulation()
        stopRecordedAudio()
    }
    fun updateDetailsButton(result: ProcessedPronunciationResult): Unit {
        if (result == null) {
        presenter.presentDetailsButton(false, false)
        } else if (result.getScore() == 100.0f) {
        presenter.presentDetailsButton(true, false)
        } else {
        presenter.presentDetailsButton(true, true)
    }
    fun showPronunciationDifficultyWizard(): Unit {
        presenter.presentTooDifficultWizard(true)
    }
    fun saveRecognitionResult(phraseProgress: PronunciationProgressRequestData, filePath: String): Unit {
        recordedFileUploadSuccessCallback = PronunciationInteractor$saveRecognitionResult$1(this)
        networkRequestInProgress.set(true)
        launch(this, Dispatchers.getIO(), null, PronunciationInteractor$saveRecognitionResult$2(filePath, phraseProgress, this, null), 2, null)
    }
    fun onRecordedFileUploadSuccess(): Unit {
        presenter.presentReplayButtonPlay()
        if (currentPhraseIndex <= 0 || localStorage.getPhrasesReplayButtonTooltipShown(user.getId())) {
        return
        localStorage.setPhrasesReplayButtonTooltipShown(user.getId(), true)
        presenter.presentReplayButtonTooltip()
    }
    fun playRecordedAudio(): Unit {
        String str
        val currentPhrase: PronunciationPhraseItem = getCurrentPhrase()
        if (currentPhrase == null) {
        return
        presenter.stopNativeSpeakerPlayer()
        presenter.setPronunciationCardSoundsEnabled(false)
        presenter.presentReplayButtonStop()
        val pronunciationProgressRequestData: PronunciationProgressRequestData = results.get(Integer.valueOf(currentPhrase.getModel().getId()))
        if (pronunciationProgressRequestData == null || (str = pronunciationProgressRequestData.getAudioFile()) == null) {
        str = ""
        val mediaPlayer: MediaPlayer = MediaPlayer()
        mediaPlayer = mediaPlayer
        Intrinsics.checkNotNull(mediaPlayer)
        mediaPlayer.setOnCompletionListener(MediaPlayer.OnCompletionListener() {             override // android.media.MediaPlayer.OnCompletionListener
        void onCompletion(MediaPlayer mediaPlayer2) {
        PronunciationInteractor.playRecordedAudio$lambda$0(PronunciationInteractor.this, mediaPlayer2)
        })
        val mediaPlayer2: MediaPlayer = mediaPlayer
        Intrinsics.checkNotNull(mediaPlayer2)
        mediaPlayer2.setOnErrorListener(MediaPlayer.OnErrorListener() {             override // android.media.MediaPlayer.OnErrorListener
        boolean onError(MediaPlayer mediaPlayer3, int i, int i2) {
        boolean playRecordedAudio$lambda$1
        playRecordedAudio$lambda$1 = PronunciationInteractor.playRecordedAudio$lambda$1(PronunciationInteractor.this, mediaPlayer3, i, i2)
        return playRecordedAudio$lambda$1
        })
        val mediaPlayer3: MediaPlayer = mediaPlayer
        Intrinsics.checkNotNull(mediaPlayer3)
        mediaPlayer3.setAudioAttributes(AudioAttributes.Builder().setContentType(2).setUsage(1).build())
        try {
        val mediaPlayer4: MediaPlayer = mediaPlayer
        Intrinsics.checkNotNull(mediaPlayer4)
        mediaPlayer4.setDataSource(str)
        val mediaPlayer5: MediaPlayer = mediaPlayer
        Intrinsics.checkNotNull(mediaPlayer5)
        mediaPlayer5.setOnPreparedListener(MediaPlayer.OnPreparedListener() {                 override // android.media.MediaPlayer.OnPreparedListener
        void onPrepared(MediaPlayer mediaPlayer6) {
        mediaPlayer6.start()
        })
        val mediaPlayer6: MediaPlayer = mediaPlayer
        Intrinsics.checkNotNull(mediaPlayer6)
        mediaPlayer6.prepareAsync()
        } catch (IOException unused) {
        mixpanelAnalytics.PRONUNCIATION_RECORD_LISTENED(currentPhrase.getModel().getText())
    }
    fun stopRecordedAudio(): Unit {
        /*
        r4 = this
        val r0: String = ""
        val r1: PronunciationPresenterInput = r4.presenter
        r2 = 1
        r1.setPronunciationCardSoundsEnabled(r2)
        r1 = 0
        val r3: MediaPlayer = r4.mediaPlayer     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L31
        if (r3 == 0) goto L1a
        val r3: Boolean = r3.isPlaying()     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L31
        if (r3 != r2) goto L1a
        val r2: MediaPlayer = r4.mediaPlayer     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L31
        if (r2 == 0) goto L1a
        r2.stop()     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L31
        L1a:
        val r2: MediaPlayer = r4.mediaPlayer     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L31
        if (r2 == 0) goto L21
        r2.reset()     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L31
        L21:
        val r2: MediaPlayer = r4.mediaPlayer
        if (r2 == 0) goto L38
        goto L35
        L26:
        r0 = move-exception
        val r2: MediaPlayer = r4.mediaPlayer
        if (r2 == 0) goto L2e
        r2.release()
        L2e:
        r4.mediaPlayer = r1
        throw r0
        L31:
        val r2: MediaPlayer = r4.mediaPlayer
        if (r2 == 0) goto L38
        L35:
        r2.release()
        L38:
        r4.mediaPlayer = r1
        java.util.Map<java.lang.Integer, com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationProgressRequestData> r2 = r4.results     // Catch: java.lang.Exception -> L60
        val r3: PronunciationPhraseItem = r4.getCurrentPhrase()     // Catch: java.lang.Exception -> L60
        if (r3 == 0) goto L50
        val r3: PronunciationPhrase = r3.getModel()     // Catch: java.lang.Exception -> L60
        if (r3 == 0) goto L50
        val r1: Int = r3.getId()     // Catch: java.lang.Exception -> L60
        val r1: Integer = java.lang.Integer.valueOf(r1)     // Catch: java.lang.Exception -> L60
        L50:
        val r1: Any = r2.get(r1)     // Catch: java.lang.Exception -> L60
        val r1: PronunciationProgressRequestData = (com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationProgressRequestData) r1     // Catch: java.lang.Exception -> L60
        if (r1 == 0) goto L60
        val r1: String = r1.getAudioFile()     // Catch: java.lang.Exception -> L60
        if (r1 != 0) goto L5f
        goto L60
        L5f:
        r0 = r1
        L60:
        val r0: CharSequence = (java.lang.CharSequence) r0
        val r0: Int = r0.length()
        if (r0 != 0) goto L6e
        val r4: PronunciationPresenterInput = r4.presenter
        r4.hideReplayButton()
        goto L73
        L6e:
        val r4: PronunciationPresenterInput = r4.presenter
        r4.presentReplayButtonPlay()
        L73:
        return
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.pronunciation.interactor.PronunciationInteractor.stopRecordedAudio():void")
    }
    fun onTranslationViewed(): Unit {
        PronunciationPhrase model
        val mixpanelAnalyticsInput: MixpanelAnalyticsInput = mixpanelAnalytics
        val currentPhrase: PronunciationPhraseItem = getCurrentPhrase()
        mixpanelAnalyticsInput.PRONUNCIATION_TRANSLATION_VIEWED((currentPhrase == null || (model = currentPhrase.getModel()) == null) ? null : model.getText())
    }
    fun requestNextPhrase(): Unit {
        if (currentPhraseIndex == phrases.size() - 1) {
        requestClose()
        } else {
        presenter.presentNextPhrase()
    }
    fun requestPrevPhrase(): Unit {
        if (currentPhraseIndex > 0) {
        presenter.presentPrevPhrase()
    }
    fun requestClose(): Unit {
        launch(this, Dispatchers.getIO(), null, PronunciationInteractor$requestClose$1(this, null), 2, null)
        close()
    }
    fun onWordClicked(word: String): Unit {
        presenter.presentTextToSpeech(word)
    }
    fun reportIssue(): Unit {
        PronunciationPhrase model
        val pronunciationPresenterInput: PronunciationPresenterInput = presenter
        val currentPhrase: PronunciationPhraseItem = getCurrentPhrase()
        pronunciationPresenterInput.presentIssueReportModal((currentPhrase == null || (model = currentPhrase.getModel()) == null) ? 0 : model.getId())
    }
    fun requestDifficulty(isBeginnerModel: Boolean): Unit {
        localStorage.setIsBeginnerModel(isBeginnerModel)
        pronunciationService.setIsBeginnerModel(isBeginnerModel)
        presenter.presentDifficulty(localStorage.getIsBeginnerModel())
    }
    fun requestDifficultyWizardClose(): Unit {
        presenter.presentTooDifficultWizard(false)
    }
    fun requestNormalDifficultyWizard(): Unit {
        requestDifficultyWizardClose()
        requestDifficulty(true)
    }
    fun requestPronunciationDetails(): Unit {
        List<Float> emptyList
        int sensitivity
        val currentPhrase: PronunciationPhraseItem = getCurrentPhrase()
        if (currentPhrase == null) {
        return
        val pronunciationProgressRequestData: PronunciationProgressRequestData = results.get(Integer.valueOf(currentPhrase.getModel().getId()))
        if (pronunciationProgressRequestData == null || (emptyList = pronunciationProgressRequestData.getPhonemesProbabilities()) == null) {
        emptyList = emptyList()
        val list: List<Float> = emptyList
        if (Intrinsics.areEqual(pronunciationProgressRequestData != null ? pronunciationProgressRequestData.getEnglishLevel() : null, EnglishLevel.INTERMEDIATE.toString())) {
        sensitivity = pronunciationSettings.getBeginnerSensitivity()
        } else {
        sensitivity = pronunciationSettings.getSensitivity()
        presenter.presentPronunciationDetails(currentPhrase.getModel().getText(), currentPhrase.getModel().getId(), StringExtKt.getCleaned(currentPhrase.getModel().getTranscription()), list, sensitivity, ArrayList<>(globalTranscriptionElements))
    }
    fun requestFavoritesAdd(wordsCollectionKind: WordsCollectionKind, wordsUserPackId: Int): Unit {
        FavoritesWordsAddedSource favoritesWordsAddedSource
        val currentPhrase: PronunciationPhraseItem = getCurrentPhrase()
        if (currentPhrase == null) {
        return
        val i: Int = WhenMappings.$EnumSwitchMapping$1[source.ordinal()]
        if (i == 1) {
        favoritesWordsAddedSource = FavoritesWordsAddedSource.JOURNEY_PRONUNCIATION
        } else if (i == 2 || i == 3 || i == 4) {
        favoritesWordsAddedSource = FavoritesWordsAddedSource.SPEAK_PRONUNCIATION
        } else {
        favoritesWordsAddedSource = FavoritesWordsAddedSource.SPEAK_EPISODE_PRONUNCIATION
        presenter.presentFavoritesAdd(currentPhrase.getModel().getId(), currentPhrase.getModel().getText(), currentPhrase.getModel().getTranslation(), favoritesWordsAddedSource, packId, episodeId, wordsCollectionKind, wordsUserPackId)
    }
    fun requestWordsCollectionSelector(): Unit {
        presenter.presentWordsCollectionSelector()
    }
}
