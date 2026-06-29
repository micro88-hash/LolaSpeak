package com.lolaspeak.lolaspeak.modules.chatpractice.interactor

import android.media.AudioAttributes
import android.media.MediaPlayer
import com.danikula.videocache.HttpProxyCacheServer
import com.lolaspeak.lolaspeak.extensions.StringExtKt
import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatFavoritesSource
import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatMessageItem
import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatMessagePlaybackSpeed
import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatPhraseContentType
import com.lolaspeak.lolaspeak.modules.chatpractice.model.FreeSpeakingTask
import com.lolaspeak.lolaspeak.modules.chatpractice.model.NextPhraseItem
import com.lolaspeak.lolaspeak.modules.chatpractice.networking.ChatPracticeNetworkingInput
import com.lolaspeak.lolaspeak.modules.chatpractice.presenter.ChatPracticePresenterInput
import com.lolaspeak.lolaspeak.modules.chatpractice.services.ChatDataService
import com.lolaspeak.lolaspeak.modules.englishlevel.networking.EnglishLevelNetworkingInput
import com.lolaspeak.lolaspeak.modules.languages.helpers.UserLanguageHelper
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatDifficulty
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.networking.model.chatpractice.FreeSpeakingHintRequest
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationResult
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import com.lolaspeak.lolaspeak.services.grammar.GrammarService
import com.lolaspeak.lolaspeak.services.grammar.GrammarServiceType
import com.lolaspeak.lolaspeak.services.grammar.model.GrammarResult
import com.lolaspeak.lolaspeak.services.intonation.IntonationServiceType
import com.lolaspeak.lolaspeak.services.linking.LinkingServiceType
import com.lolaspeak.lolaspeak.services.linking.model.LinkingResponse
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import com.lolaspeak.lolaspeak.services.pronunciation.PronunciationServiceType
import com.lolaspeak.lolaspeak.services.pronunciation.model.ProcessedPronunciationResult
import com.lolaspeak.lolaspeak.services.pronunciation.model.PronunciationResponse
import com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigServiceInput
import com.lolaspeak.lolaspeak.services.remoteconfig.model.FreeSpeakingConfig
import com.lolaspeak.lolaspeak.services.remoteconfig.model.GuidedSpeakingConfig
import com.lolaspeak.lolaspeak.services.remoteconfig.model.PronunciationSettings
import com.lolaspeak.lolaspeak.services.texttospeech.TextToSpeechServiceInput
import com.lolaspeak.lolaspeak.services.user.User
import com.lolaspeak.lolaspeak.services.user.UserInput
import io.sentry.SentryBaseEvent
import java.io.IOException
import java.util.ArrayList
import java.util.Collection
import java.util.Iterator
import java.util.LinkedList
import java.util.List
import java.util.ListIterator
import java.util.Queue
import java.util.UUID
import java.util.concurrent.atomic.AtomicBoolean
import kotlin.NoWhenBranchMatchedException
import kotlin.collections.CollectionsKt
import kotlin.coroutines.CoroutineContext
import kotlin.math.MathKt
import kotlin.random.Random
import kotlin.text.Regex
import kotlin.text.StringsKt
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
class ChatPracticeInteractor : ChatPracticeInteractorInput, CoroutineScope {
    private var d2: ,
    private var k: ,
    private var aiSpeakingRecognitionTestSent: Boolean
    private var availableVoiceNames: List<String>
    private val challengeId: Integer
    private val chatDataService: ChatDataService
    private var chatDifficulty: String
    private val chatId: Int
    private var chatMessages: List<ChatMessageItem>
    private var chatQuality: Float
    private var chatTitle: String
    private var currentFreeSpeakingTask: FreeSpeakingTask
    private var currentGrammarResult: GrammarResult
    private var currentIntonationResult: String
    private var currentPhonemesProbabilities: List<Float>
    private var currentPronunciationResult: List<PronunciationResult>
    private var currentQualityFromService: Float
    private val englishLevelNetworking: EnglishLevelNetworkingInput
    private var freeSpeakingAvailable: Boolean
    private var freeSpeakingChatId: Int
    private var freeSpeakingCompleted: Boolean
    private var freeSpeakingCompletedTasks: Int
    private val freeSpeakingConfig: FreeSpeakingConfig
    private var freeSpeakingHintExpanded: AtomicBoolean
    private var freeSpeakingLevel: String
    private var freeSpeakingNativeness: Float
    private var freeSpeakingTotalTasks: Int
    private var freeSpeakingWordsSpoken: Int
    private val grammarService: GrammarServiceType
    private val guidedSpeakingConfig: GuidedSpeakingConfig
    private val internalAnalytics: InternalAnalyticsInput
    private val internalAnalyticsV2: InternalAnalyticsV2Input
    private val intonationService: IntonationServiceType
    private val isDevBackend: Boolean
    private val isFreeSpeaking: Boolean
    private val isLolaSpeakApp: Boolean
    private var isNativeAudioPlayingNormally: Boolean
    private var isNativeAudioPlayingSlowly: Boolean
    private var isNewRecognition: Boolean
    private var isUserAudioPlaying: Boolean
    private val isUserGenerated: Boolean
    private var isUserPhraseMap: List<Boolean>
    private var lastChatFavoritesIndex: Int
    private var lastChatFavoritesSource: ChatFavoritesSource
    private var lastCongratulatedIndex: Integer
    private val linkingService: LinkingServiceType
    private val localStorage: LocalStorageInput
    private var maxRecognitionDurationSeconds: Float
    private var maxUsersPhraseCount: Int
    private val mixpanelAnalytics: MixpanelAnalyticsInput
    private var nativeMediaPlayer: MediaPlayer
    private var nextPhrase: NextPhraseItem
    private var partnerMessageQueue: Queue<ChatMessageItem>
    private var partnerName: String
    private var phraseAttemptsCount: Int
    private var phrasesSentCount: Int
    private var practiceSessionId: String
    private val presenter: ChatPracticePresenterInput
    private val pronunciationService: PronunciationServiceType
    private val pronunciationSettings: PronunciationSettings
    private val recognitionTestEnabled: Boolean
    private var recognizedText: String
    private val recognizer: RecognizerInput
    private var recordedAudioPath: String
    private var recordingStartTime: Long
    private val remoteConfigService: RemoteConfigServiceInput
    private val source: Source
    private var totalPhrasesCount: Int
    private var totalRecognitionDurationSeconds: Float
    private var totalUserRecordedAudioTimeSeconds: Float
    private var tryAgainTooltipCounter: Int
    private val user: UserInput
    private var userMediaPlayer: MediaPlayer
    private var userPerformedAnyActivityInChat: Boolean
    fun getFreeSpeakingHintKey(): FreeSpeakingHintRequest {
        String str
        String text
        val i: Int = chatId
        val chatMessageItem: ChatMessageItem = (ChatMessageItem) firstOrNull((List) chatMessages)
        val str2: String = ""
        if (chatMessageItem == null || (str = chatMessageItem.getText()) == null) {
        str = ""
        val freeSpeakingTask: FreeSpeakingTask = currentFreeSpeakingTask
        if (freeSpeakingTask != null && (text = freeSpeakingTask.getText()) != null) {
        str2 = text
        return FreeSpeakingHintRequest(i, str, str2)
    }
    fun checkSecondLanguage(): Unit {
        if (Intrinsics.areEqual(localStorage.getCurrentLanguage(), UserLanguageHelper.ENG_LANG_CODE)) {
        val secondLanguage: String = localStorage.getSecondLanguage()
        Intrinsics.checkNotNullExpressionValue(secondLanguage, "getSecondLanguage(...)")
        if (secondLanguage.length() == 0 && Intrinsics.areEqual(chatDifficulty, ChatDifficulty.GUIDED_SPEAKING.toString()) && !localStorage.getSecondLanguageGuidedSpeakingShown(user.getId())) {
        localStorage.setSecondLanguageGuidedSpeakingShown(user.getId(), true)
        presenter.presentLanguagesScreen()
        return
        initialize()
    }
    fun initialize(): Unit {
        presenter.presentLoaderState(true)
        chatDataService.setTranslationsEnabled(getTranslationsEnabled())
        setRecognizerListener()
        setPronunciationListener()
        setLinkingListener()
        setIntonationListener()
        setGrammarListener()
        if (isFreeSpeaking) {
        presenter.presentTextToSpeechInitialization()
        } else {
        startChat()
    }
    fun textToSpeechInitializationComplete(availableVoiceNames: List<String>): Unit {
        availableVoiceNames = availableVoiceNames
        startChat()
    }
    fun startChat(): Unit {
        val uuid: String = UUID.randomUUID().toString()
        Intrinsics.checkNotNullExpressionValue(uuid, "toString(...)")
        practiceSessionId = uuid
        isNewRecognition = recognitionTestEnabled && Random.INSTANCE.nextBoolean()
        totalRecognitionDurationSeconds = 0.0f
        totalUserRecordedAudioTimeSeconds = 0.0f
        maxRecognitionDurationSeconds = 0.0f
        phraseAttemptsCount = 0
        phrasesSentCount = 0
        aiSpeakingRecognitionTestSent = false
        freeSpeakingHintExpanded.set(false)
        launch(this, Dispatchers.getIO(), null, ChatPracticeInteractor$startChat$1(this, null), 2, null)
    }
    fun createPartnerMessageQueue(messages: List<ChatMessageItem>): Unit {
        val linkedList: LinkedList = LinkedList()
        partnerMessageQueue = linkedList
        linkedList.addAll(messages)
    }
    fun processPartnerMessageQueue(): Unit {
        val poll: ChatMessageItem = partnerMessageQueue.poll()
        if (poll != null) {
        userPerformedAnyActivityInChat = true
        poll.setAutoplay(true)
        val mutableList: List<ChatMessageItem> = toMutableList((Collection) chatMessages)
        chatMessages = mutableList
        mutableList.add(0, poll)
        presenter.presentMessagesEnabledState(true)
        presenter.presentMessages(chatMessages)
        return
        presenter.presentUserInputControlsView()
    }
    fun getRegularChatProgress(): Int {
        if (totalPhrasesCount > 0) {
        return MathKt.roundToInt((chatMessages.size() / totalPhrasesCount) * 100)
        return 0
    }
    fun getFreeSpeakingChatCompletionRate(): Float {
        if (maxUsersPhraseCount > 0) {
        val list: List<ChatMessageItem> = chatMessages
        val arrayList: ArrayList = ArrayList()
        for (Object obj : list) {
        if (((ChatMessageItem) obj).isUserPhrase()) {
        arrayList.add(obj)
        return arrayList.size() / maxUsersPhraseCount
        val i: Int = freeSpeakingTotalTasks
        if (i > 0) {
        return freeSpeakingCompletedTasks / i
        return 0.0f
    }
    fun isChatCompleted(): Boolean {
        return isFreeSpeaking ? freeSpeakingCompleted : getRegularChatProgress() >= 100
    }
    fun setRecognizerListener(): Unit {
        recognizer.setListener(RecognizerInput.Callback() {             override // com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput.Callback
        void onFinalResult(int index, String hypothesis) {
        override // com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput.Callback
        void onRecognized(int index, String hypothesis) {
        NextPhraseItem nextPhraseItem
        NextPhraseItem nextPhraseItem2
        NextPhraseItem nextPhraseItem3
        Integer num
        NextPhraseItem nextPhraseItem4
        ChatPracticePresenterInput chatPracticePresenterInput
        nextPhraseItem = ChatPracticeInteractor.nextPhrase
        if (nextPhraseItem.getId() == index) {
        nextPhraseItem2 = ChatPracticeInteractor.nextPhrase
        val text: String = nextPhraseItem2.getText()
        List<WordIndex> recognizedWordsIndices$default = StringExtKt.getRecognizedWordsIndices$default(text, hypothesis, null, 2, null)
        ChatPracticeInteractor.recognizedText = hypothesis
        nextPhraseItem3 = ChatPracticeInteractor.nextPhrase
        if (nextPhraseItem3.isSpeechRecognition()) {
        chatPracticePresenterInput = ChatPracticeInteractor.presenter
        chatPracticePresenterInput.presentRecognitionPhrase(text, recognizedWordsIndices$default)
        if (recognizedWordsIndices$default.size() == split$default((CharSequence) trim((CharSequence) text).toString(), String[]{" "}, false, 0, 6, (Object) null).size()) {
        num = ChatPracticeInteractor.lastCongratulatedIndex
        if (num != null && num.intValue() == index) {
        return
        ChatPracticeInteractor.lastCongratulatedIndex = Integer.valueOf(index)
        nextPhraseItem4 = ChatPracticeInteractor.nextPhrase
        if (nextPhraseItem4.isSpeechRecognition()) {
        ChatPracticeInteractor.finishUserAnswer()
        override // com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput.Callback
        void onFileRecorded(int index, String filepath) {
        boolean z
        ChatPracticePresenterInput chatPracticePresenterInput
        ChatPracticePresenterInput chatPracticePresenterInput2
        NextPhraseItem nextPhraseItem
        boolean checkRecognitionIsCorrect
        ChatPracticePresenterInput chatPracticePresenterInput3
        ChatPracticePresenterInput chatPracticePresenterInput4
        long j
        long j2
        float f
        ChatPracticeInteractor.recordedAudioPath = filepath
        z = ChatPracticeInteractor.isFreeSpeaking
        if (z) {
        j = ChatPracticeInteractor.recordingStartTime
        if (j > 0) {
        val currentTimeMillis: Long = System.currentTimeMillis()
        j2 = ChatPracticeInteractor.recordingStartTime
        val f2: Float = (currentTimeMillis - j2) / 1000.0f
        val chatPracticeInteractor: ChatPracticeInteractor = ChatPracticeInteractor.this
        f = chatPracticeInteractor.totalUserRecordedAudioTimeSeconds
        chatPracticeInteractor.totalUserRecordedAudioTimeSeconds = f + f2
        ChatPracticeInteractor.recordingStartTime = 0L
        chatPracticePresenterInput = ChatPracticeInteractor.presenter
        chatPracticePresenterInput.presentRecordingFinished()
        chatPracticePresenterInput2 = ChatPracticeInteractor.presenter
        chatPracticePresenterInput2.presentRecordingProgressStop()
        ChatPracticeInteractor.requestPhraseButtonsState(true)
        nextPhraseItem = ChatPracticeInteractor.nextPhrase
        if (nextPhraseItem.isSpeechRecognition()) {
        checkRecognitionIsCorrect = ChatPracticeInteractor.checkRecognitionIsCorrect()
        if (checkRecognitionIsCorrect) {
        chatPracticePresenterInput4 = ChatPracticeInteractor.presenter
        chatPracticePresenterInput4.presentCongratulation()
        launch(ChatPracticeInteractor.this, Dispatchers.getMain(), null, ChatPracticeInteractor$setRecognizerListener$1$onFileRecorded$1(ChatPracticeInteractor.this, null), 2, null)
        return
        } else {
        chatPracticePresenterInput3 = ChatPracticeInteractor.presenter
        chatPracticePresenterInput3.presentUserAudioPreview(filepath, true)
        ChatPracticeInteractor.checkRecognitionLessThanHalf()
        return
        ChatPracticeInteractor.startServiceForContentType()
        override // com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput.Callback
        void onError(String error) {
        ChatPracticePresenterInput chatPracticePresenterInput
        chatPracticePresenterInput = ChatPracticeInteractor.presenter
        chatPracticePresenterInput.presentRecognitionError()
        override // com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput.Callback
        void onUserIsSpeaking(boolean isSpeaking) {
        ChatPracticePresenterInput chatPracticePresenterInput
        chatPracticePresenterInput = ChatPracticeInteractor.presenter
        chatPracticePresenterInput.presentUserIsSpeaking(isSpeaking)
        override // com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput.Callback
        void onUserSpeechAmplitude(int amplitude) {
        ChatPracticePresenterInput chatPracticePresenterInput
        chatPracticePresenterInput = ChatPracticeInteractor.presenter
        chatPracticePresenterInput.presentUserSpeechAmplitude(amplitude)
        override // com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput.Callback
        void onRecognitionStart() {
        boolean z
        ChatPracticeInteractor.lastCongratulatedIndex = null
        z = ChatPracticeInteractor.isFreeSpeaking
        if (z) {
        ChatPracticeInteractor.recordingStartTime = System.currentTimeMillis()
        ChatPracticeInteractor.recordedAudioPath = ""
        ChatPracticeInteractor.recognizedText = ""
        ChatPracticeInteractor.currentPronunciationResult = null
        ChatPracticeInteractor.currentPhonemesProbabilities = null
        ChatPracticeInteractor.currentQualityFromService = 0.0f
        ChatPracticeInteractor.currentIntonationResult = ""
        ChatPracticeInteractor.currentGrammarResult = null
        })
    }
    fun checkRecognitionIsCorrect(): Boolean {
        return StringExtKt.getRecognizedWordsIndices$default(nextPhrase.getText(), recognizedText, null, 2, null).size() == split$default((CharSequence) trim((CharSequence) nextPhrase.getText()).toString(), String[]{" "}, false, 0, 6, (Object) null).size()
    }
    fun checkRecognitionLessThanHalf(): Unit {
        int i
        if (StringExtKt.getRecognizedWordsIndices$default(nextPhrase.getText(), recognizedText, null, 2, null).size() * 2 >= split$default((CharSequence) trim((CharSequence) nextPhrase.getText()).toString(), String[]{" "}, false, 0, 6, (Object) null).size() || (i = tryAgainTooltipCounter) >= 2) {
        return
        tryAgainTooltipCounter = i + 1
        presenter.presentRecognitionError()
        presenter.presentTryAgainTooltip(true)
    }
    fun setPronunciationListener(): Unit {
        String str
        val androidPronunciationServers: List<String> = remoteConfigService.getAndroidPronunciationServers()
        val pronunciationServiceType: PronunciationServiceType = pronunciationService
        val list: List<String> = androidPronunciationServers
        if (!list.isEmpty()) {
        str = (String) random(list, Random.INSTANCE)
        } else {
        str = ""
        pronunciationServiceType.setServerUrl(str)
        pronunciationService.setListener(PronunciationServiceType.PronunciationListener() {             override // com.lolaspeak.lolaspeak.services.pronunciation.PronunciationServiceType.PronunciationListener
        void pronunciationOnRecognized(PronunciationResponse response, String filePath) {
        NextPhraseItem nextPhraseItem
        PronunciationSettings pronunciationSettings
        NextPhraseItem nextPhraseItem2
        ChatPracticePresenterInput chatPracticePresenterInput
        ChatPracticePresenterInput chatPracticePresenterInput2
        String str2
        ChatPracticePresenterInput chatPracticePresenterInput3
        ChatPracticeInteractor.currentPronunciationResult = response.getResult()
        ChatPracticeInteractor.currentPhonemesProbabilities = response.getCharLevelsProbs()
        val companion: Companion = PronunciationServiceType.INSTANCE
        nextPhraseItem = ChatPracticeInteractor.nextPhrase
        val transcription: String = nextPhraseItem.getTranscription()
        pronunciationSettings = ChatPracticeInteractor.pronunciationSettings
        val beginnerSensitivity: Int = pronunciationSettings.getBeginnerSensitivity()
        val charLevelsProbs: List<Float> = response.getCharLevelsProbs()
        nextPhraseItem2 = ChatPracticeInteractor.nextPhrase
        val processRecognitionResult: ProcessedPronunciationResult = companion.processRecognitionResult(transcription, beginnerSensitivity, charLevelsProbs, nextPhraseItem2.getTargetSymbols())
        ChatPracticeInteractor.currentQualityFromService = processRecognitionResult.getScore()
        if (processRecognitionResult.getScore() == 100.0f) {
        chatPracticePresenterInput3 = ChatPracticeInteractor.presenter
        chatPracticePresenterInput3.presentCongratulation()
        chatPracticePresenterInput = ChatPracticeInteractor.presenter
        chatPracticePresenterInput.presentTranscriptionResult(processRecognitionResult)
        chatPracticePresenterInput2 = ChatPracticeInteractor.presenter
        str2 = ChatPracticeInteractor.recordedAudioPath
        chatPracticePresenterInput2.presentUserAudioPreview(str2, true)
        override // com.lolaspeak.lolaspeak.services.pronunciation.PronunciationServiceType.PronunciationListener
        void pronunciationOnError(Exception exception) {
        ChatPracticePresenterInput chatPracticePresenterInput
        String str2
        chatPracticePresenterInput = ChatPracticeInteractor.presenter
        str2 = ChatPracticeInteractor.recordedAudioPath
        chatPracticePresenterInput.presentUserAudioPreview(str2, true)
        })
    }
    fun setLinkingListener(): Unit {
        linkingService.setListener(LinkingServiceType.LinkingListener() {             override // com.lolaspeak.lolaspeak.services.linking.LinkingServiceType.LinkingListener
        void onRecognized(LinkingResponse response) {
        NextPhraseItem nextPhraseItem
        ChatPracticePresenterInput chatPracticePresenterInput
        ChatPracticePresenterInput chatPracticePresenterInput2
        String str
        ChatPracticePresenterInput chatPracticePresenterInput3
        val label: String = response.getLabel()
        nextPhraseItem = ChatPracticeInteractor.nextPhrase
        val z: Boolean = Intrinsics.areEqual(label, nextPhraseItem.getLinkingType()) && response.getResult()
        ChatPracticeInteractor.currentQualityFromService = z ? 100.0f : 0.0f
        if (z) {
        chatPracticePresenterInput3 = ChatPracticeInteractor.presenter
        chatPracticePresenterInput3.presentCongratulation()
        chatPracticePresenterInput = ChatPracticeInteractor.presenter
        chatPracticePresenterInput.presentLinkingResult(z)
        chatPracticePresenterInput2 = ChatPracticeInteractor.presenter
        str = ChatPracticeInteractor.recordedAudioPath
        chatPracticePresenterInput2.presentUserAudioPreview(str, true)
        override // com.lolaspeak.lolaspeak.services.linking.LinkingServiceType.LinkingListener
        void onError(Exception exception) {
        ChatPracticePresenterInput chatPracticePresenterInput
        String str
        chatPracticePresenterInput = ChatPracticeInteractor.presenter
        str = ChatPracticeInteractor.recordedAudioPath
        chatPracticePresenterInput.presentUserAudioPreview(str, true)
        })
    }
    fun setIntonationListener(): Unit {
        intonationService.setListener(IntonationServiceType.IntonationListener() {             override // com.lolaspeak.lolaspeak.services.intonation.IntonationServiceType.IntonationListener
        void onRecognized(String resultFilePath) {
        ChatPracticePresenterInput chatPracticePresenterInput
        ChatPracticePresenterInput chatPracticePresenterInput2
        String str
        String str2
        ChatPracticePresenterInput chatPracticePresenterInput3
        String str3
        ChatPracticeInteractor.currentIntonationResult = resultFilePath
        ChatPracticeInteractor.currentQualityFromService = 100.0f
        chatPracticePresenterInput = ChatPracticeInteractor.presenter
        chatPracticePresenterInput.presentUserIntonationPlayer(true)
        chatPracticePresenterInput2 = ChatPracticeInteractor.presenter
        str = ChatPracticeInteractor.recordedAudioPath
        str2 = ChatPracticeInteractor.currentIntonationResult
        chatPracticePresenterInput2.presentIntonationResult(str, str2)
        chatPracticePresenterInput3 = ChatPracticeInteractor.presenter
        str3 = ChatPracticeInteractor.recordedAudioPath
        chatPracticePresenterInput3.presentUserAudioPreview(str3, false)
        override // com.lolaspeak.lolaspeak.services.intonation.IntonationServiceType.IntonationListener
        void onError(Exception exception) {
        ChatPracticePresenterInput chatPracticePresenterInput
        chatPracticePresenterInput = ChatPracticeInteractor.presenter
        chatPracticePresenterInput.presentRecognitionError()
        ChatPracticeInteractor.cancelUserAnswer()
        })
    }
    fun setGrammarListener(): Unit {
        grammarService.setListener(GrammarServiceType.GrammarListener() {             /* JADX WARN: Removed duplicated region for block: B:19:0x00ff  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x010e  */
        override // com.lolaspeak.lolaspeak.services.grammar.GrammarServiceType.GrammarListener
        /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
        */
        void onRecognized(java.lang.String r13, com.lolaspeak.lolaspeak.services.grammar.model.GrammarResult r14, float r15) {
        /*
        Method dump skipped, instructions count: 286
        To view this dump add '--comments-level debug' option
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor$setGrammarListener$1.onRecognized(java.lang.String, com.lolaspeak.lolaspeak.services.grammar.model.GrammarResult, float):void")
        override // com.lolaspeak.lolaspeak.services.grammar.GrammarServiceType.GrammarListener
        void onError(Exception exception) {
        ChatPracticePresenterInput chatPracticePresenterInput
        ChatPracticePresenterInput chatPracticePresenterInput2
        chatPracticePresenterInput = ChatPracticeInteractor.presenter
        chatPracticePresenterInput.presentRecognitionError()
        ChatPracticeInteractor.cancelUserAnswer()
        if (exception instanceof GrammarService.TextLengthLimitException) {
        chatPracticePresenterInput2 = ChatPracticeInteractor.presenter
        chatPracticePresenterInput2.presentTextLengthLimitWarning()
        })
    }
    fun toggleNativeAudio(slowMode: Boolean): Unit {
        if ((isNativeAudioPlayingNormally && !slowMode) || (isNativeAudioPlayingSlowly && slowMode)) {
        stopNativeAudio()
        return
        stopNativeAudio()
        stopUserAudio()
        requestStopPlayingAllRecordings()
        playNativeAudio(slowMode)
    }
    fun requestStopPlayingAllRecordings(): Unit {
        presenter.presentStopPlayingAllRecordings()
    }
    fun requestStopPlayingAllRecordingsExcluding(excludingIndex: Int): Unit {
        presenter.presentStopPlayingAllRecordingsExcluding(excludingIndex)
    }
    fun requestStopIntonationAudio(): Unit {
        presenter.presentStopIntonationAudio()
    }
    fun onUserAnswerGrammarClicked(): Unit {
        val grammarResult: GrammarResult = currentGrammarResult
        if (grammarResult != null) {
        stopNativeAudio()
        stopUserAudio()
        requestStopIntonationAudio()
        showGrammarSuggestions(recognizedText, grammarResult)
    }
    fun onChatMessageGrammarClicked(itemIndex: Int): Unit {
        GrammarResult grammarResult
        val chatMessageItem: ChatMessageItem = (ChatMessageItem) getOrNull(chatMessages, itemIndex)
        if (chatMessageItem == null || (grammarResult = chatMessageItem.getGrammarResult()) == null) {
        return
        stopNativeAudio()
        requestStopIntonationAudio()
        requestStopPlayingAllRecordings()
        showGrammarSuggestions(chatMessageItem.getText(), grammarResult)
    }
    fun showGrammarSuggestions(recognizedSentence: String, grammarResult: GrammarResult): Unit {
        presenter.presentGrammarSuggestions(recognizedSentence, grammarResult.getCorrectedSentence(), grammarResult.getMistakeIndices(recognizedSentence), grammarResult.getImprovedIndices())
    }
    fun onFreeSpeakingHintClicked(): Unit {
        if (freeSpeakingHintExpanded.get()) {
        freeSpeakingHintExpanded.set(false)
        presenter.presentFreeSpeakingHint(false, "")
        presenter.presentFreeSpeakingHintSkeleton(false)
        return
        freeSpeakingHintExpanded.set(true)
        val cachedFreeSpeakingHint: String = chatDataService.getCachedFreeSpeakingHint(getFreeSpeakingHintKey())
        val str: String = cachedFreeSpeakingHint
        if (str == null || str.length() == 0) {
        presenter.presentFreeSpeakingHint(true, "")
        presenter.presentFreeSpeakingHintSkeleton(true)
        launch(this, Dispatchers.getIO(), null, ChatPracticeInteractor$onFreeSpeakingHintClicked$1(this, null), 2, null)
        return
        presenter.presentFreeSpeakingHint(true, cachedFreeSpeakingHint)
    }
    fun onTranslationRequested(itemIndex: Int): Unit {
        val chatMessageItem: ChatMessageItem = (ChatMessageItem) getOrNull(chatMessages, itemIndex)
        if (chatMessageItem == null) {
        return
        launch(this, Dispatchers.getIO(), null, ChatPracticeInteractor$onTranslationRequested$1(this, chatMessageItem, itemIndex, null), 2, null)
    }
    fun requestShowAudioOnlyChange(): Unit {
        val chatsShowAudioOnly: Boolean = localStorage.getChatsShowAudioOnly(user.getId())
        val z: Boolean = !chatsShowAudioOnly
        localStorage.setChatsShowAudioOnly(user.getId(), z)
        chatDataService.setShowAudioOnly(z)
        val it: Iterator<T> = chatMessages.iterator()
        while (it.hasNext()) {
        ((ChatMessageItem) it.next()).setShowAudioOnly(z)
        presenter.presentShowAudioOnlyButton(z)
        presenter.presentItemsShowAudioOnlyState()
        if (!chatsShowAudioOnly) {
        mixpanelAnalytics.CHATS_TAPPED_LISTEN_MODE()
        } else {
        mixpanelAnalytics.CHATS_TAPPED_READ_MODE()
    }
    fun checkFreeSpeakingTooltips(): Unit {
        if (localStorage.getFreeSpeakingTooltipsShown(user.getId())) {
        return
        localStorage.setFreeSpeakingTooltipsShown(user.getId(), true)
        presenter.presentFreeSpeakingTooltips()
    }
    fun requestTtsCompleted(): Unit {
        presenter.presentTtsCompleted()
    }
    fun requestTextToSpeechPlay(text: String): Unit {
        launch(this, Dispatchers.getIO(), null, ChatPracticeInteractor$requestTextToSpeechPlay$1(this, text, null), 2, null)
    }
    fun requestTextToSpeechStop(): Unit {
        presenter.presentTextToSpeechStop()
    }
    fun playNativeAudio(slowMode: Boolean): Unit {
        mixpanelAnalytics.CHATS_TAPPED_NATIVE_PHRASE(partnerName, chatTitle, chatDifficulty, nextPhrase.getText())
        isNativeAudioPlayingNormally = !slowMode
        isNativeAudioPlayingSlowly = slowMode
        presenter.presentNativeAudioAnimationPlay(slowMode)
        val mediaPlayer: MediaPlayer = MediaPlayer()
        nativeMediaPlayer = mediaPlayer
        Intrinsics.checkNotNull(mediaPlayer)
        mediaPlayer.setOnCompletionListener(MediaPlayer.OnCompletionListener() {             override // android.media.MediaPlayer.OnCompletionListener
        void onCompletion(MediaPlayer mediaPlayer2) {
        ChatPracticeInteractor.playNativeAudio$lambda$0(ChatPracticeInteractor.this, mediaPlayer2)
        })
        val mediaPlayer2: MediaPlayer = nativeMediaPlayer
        Intrinsics.checkNotNull(mediaPlayer2)
        mediaPlayer2.setOnErrorListener(MediaPlayer.OnErrorListener() {             override // android.media.MediaPlayer.OnErrorListener
        boolean onError(MediaPlayer mediaPlayer3, int i, int i2) {
        boolean playNativeAudio$lambda$1
        playNativeAudio$lambda$1 = ChatPracticeInteractor.playNativeAudio$lambda$1(ChatPracticeInteractor.this, mediaPlayer3, i, i2)
        return playNativeAudio$lambda$1
        })
        val mediaPlayer3: MediaPlayer = nativeMediaPlayer
        Intrinsics.checkNotNull(mediaPlayer3)
        mediaPlayer3.setAudioAttributes(AudioAttributes.Builder().setContentType(2).setUsage(1).build())
        try {
        val mediaPlayer4: MediaPlayer = nativeMediaPlayer
        Intrinsics.checkNotNull(mediaPlayer4)
        mediaPlayer4.setDataSource(nextPhrase.getAudioSource())
        val mediaPlayer5: MediaPlayer = nativeMediaPlayer
        Intrinsics.checkNotNull(mediaPlayer5)
        mediaPlayer5.setOnPreparedListener(MediaPlayer.OnPreparedListener() {                 override // android.media.MediaPlayer.OnPreparedListener
        void onPrepared(MediaPlayer mediaPlayer6) {
        ChatPracticeInteractor.playNativeAudio$lambda$2(slowMode, mediaPlayer6)
        })
        val mediaPlayer6: MediaPlayer = nativeMediaPlayer
        Intrinsics.checkNotNull(mediaPlayer6)
        mediaPlayer6.prepareAsync()
        } catch (IOException unused) {
    }
    fun sendAiSpeakingRecognitionTestEvent(): Unit {
        if (!aiSpeakingRecognitionTestSent && isFreeSpeaking && recognitionTestEnabled) {
        val str: String = isNewRecognition ? "New" : "Old"
        val i: Int = phrasesSentCount
        val f: Float = i > 0 ? phraseAttemptsCount / i : 0.0f
        val i2: Int = phraseAttemptsCount
        mixpanelAnalytics.AI_SPEAKING_RECOGNITION_TEST(str, totalRecognitionDurationSeconds, totalUserRecordedAudioTimeSeconds, f, maxRecognitionDurationSeconds, i2, i, i2 > 0 ? totalRecognitionDurationSeconds / i2 : 0.0f)
        aiSpeakingRecognitionTestSent = true
    }
    override suspend fun trackChatFinishedEvents(): Any {
        /*
        r12 = this
        val r0: Boolean = r13 instanceof com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor$trackChatFinishedEvents$1
        if (r0 == 0) goto L14
        r0 = r13
        val r0: ChatPracticeInteractor$trackChatFinishedEvents$1 = (com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor$trackChatFinishedEvents$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r13: Int = r0.label
        val r13: Int = r13 - r2
        r0.label = r13
        goto L19
        L14:
        val r0: ChatPracticeInteractor$trackChatFinishedEvents$1 = com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor$trackChatFinishedEvents$1
        r0.<init>(r12, r13)
        L19:
        val r13: Any = r0.result
        val r1: Any = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
        val r2: Int = r0.label
        r3 = 3
        r4 = 2
        r5 = 1
        if (r2 == 0) goto L40
        if (r2 == r5) goto L3c
        if (r2 == r4) goto L38
        if (r2 != r3) goto L30
        kotlin.ResultKt.throwOnFailure(r13)
        goto L8d
        L30:
        val r12: IllegalStateException = java.lang.IllegalStateException
        val r13: String = "call to 'resume' before 'invoke' with coroutine"
        r12.<init>(r13)
        throw r12
        L38:
        kotlin.ResultKt.throwOnFailure(r13)
        goto L79
        L3c:
        kotlin.ResultKt.throwOnFailure(r13)
        goto L5f
        L40:
        kotlin.ResultKt.throwOnFailure(r13)
        val r6: MixpanelAnalyticsInput = r12.mixpanelAnalytics
        val r7: String = r12.partnerName
        val r8: String = r12.chatTitle
        val r9: String = r12.chatDifficulty
        val r10: Float = r12.chatQuality
        val r11: Source = r12.source
        r6.CHATS_FINISHED_TOPIC(r7, r8, r9, r10, r11)
        val r13: InternalAnalyticsInput = r12.internalAnalytics
        val r2: Float = r12.chatQuality
        r0.label = r5
        val r13: Any = r13.eventChatFinished(r2, r0)
        if (r13 != r1) goto L5f
        goto L8c
        L5f:
        val r13: Boolean = r12.isFreeSpeaking
        r2 = 100
        if (r13 == 0) goto L7c
        r12.sendAiSpeakingRecognitionTestEvent()
        val r13: InternalAnalyticsV2Input = r12.internalAnalyticsV2
        val r3: String = r12.practiceSessionId
        val r12: Float = r12.chatQuality
        val r2: Float = (float) r2
        val r12: Float = r12 / r2
        r0.label = r4
        val r12: Any = r13.freeSpeakingChatFinish(r3, r12, r0)
        if (r12 != r1) goto L79
        goto L8c
        L79:
        val r12: Unit = kotlin.Unit
        return r12
        L7c:
        val r13: InternalAnalyticsV2Input = r12.internalAnalyticsV2
        val r4: String = r12.practiceSessionId
        val r12: Float = r12.chatQuality
        val r2: Float = (float) r2
        val r12: Float = r12 / r2
        r0.label = r3
        val r12: Any = r13.chatFinish(r4, r12, r0)
        if (r12 != r1) goto L8d
        L8c:
        return r1
        L8d:
        val r12: Unit = kotlin.Unit
        return r12
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor.trackChatFinishedEvents(kotlin.coroutines.Continuation):java.lang.Object")
    }
    fun onDestroy(): Unit {
        stopNativeAudio()
        stopUserAudio()
        requestStopIntonationAudio()
        requestStopPlayingAllRecordings()
        recognizer.destroy()
    }
    fun startServiceForContentType(): Unit {
        val i: Int = WhenMappings.$EnumSwitchMapping$0[nextPhrase.getContentType().ordinal()]
        if (i == 1) {
        pronunciationService.recognize(recordedAudioPath, nextPhrase.getServiceTargetText())
        return
        if (i == 2) {
        linkingService.recognize(recordedAudioPath)
        return
        if (i == 3) {
        intonationService.recognize(recordedAudioPath, nextPhrase.getServiceTargetText())
        return
        if (i == 4) {
        val grammarServiceType: GrammarServiceType = grammarService
        val str: String = recordedAudioPath
        val freeSpeakingTask: FreeSpeakingTask = currentFreeSpeakingTask
        grammarServiceType.recognizeWithCallback(str, null, true, freeSpeakingTask != null ? freeSpeakingTask.getText() : null, isNewRecognition)
        return
        if (nextPhrase.isGuidedSpeaking()) {
        grammarService.recognizeWithCallback(recordedAudioPath, nextPhrase.getServiceTargetText(), false, null, false)
    }
    fun startOverFromReward(): Unit {
        mixpanelAnalytics.CHATS_TAPPED_TRY_AGAIN_REWARD(partnerName, chatTitle, chatDifficulty, chatQuality)
        startOverCurrentChat()
    }
    fun startGuidedSpeakingFromReward(): Unit {
        clearScreenBeforeStartOver()
        localStorage.setSelectedChatDifficulty(ChatDifficulty.GUIDED_SPEAKING)
        chatDifficulty = ChatDifficulty.GUIDED_SPEAKING.toString()
        chatDataService.setChatDifficulty(ChatDifficulty.GUIDED_SPEAKING)
        launch(this, Dispatchers.getIO(), null, ChatPracticeInteractor$startGuidedSpeakingFromReward$1(this, null), 2, null)
    }
    fun startOverClicked(): Unit {
        mixpanelAnalytics.CHATS_TAPPED_START_OVER(partnerName, chatTitle, chatDifficulty)
        startOverCurrentChat()
    }
    fun startOverCurrentChat(): Unit {
        clearScreenBeforeStartOver()
        launch(this, Dispatchers.getIO(), null, ChatPracticeInteractor$startOverCurrentChat$1(this, null), 2, null)
    }
    fun clearScreenBeforeStartOver(): Unit {
        chatMessages = ArrayList()
        requestStopPlayingAllRecordings()
        presenter.presentMessages(chatMessages)
        requestBottomPanelsHidden(true)
        if (isFreeSpeaking) {
        presenter.presentLoaderState(true)
    }
    fun requestContinueChat(): Unit {
        mixpanelAnalytics.CHATS_TAPPED_CONTINUE(partnerName, chatTitle, chatDifficulty)
        presenter.presentContinueChat()
    }
    fun requireRewardScreen(): Unit {
        int i
        int i2
        mixpanelAnalytics.CHATS_TAPPED_FINISH(partnerName, chatTitle, chatDifficulty, chatQuality)
        requestStopPlayingAllRecordings()
        if (isFreeSpeaking) {
        presenter.presentFreeSpeakingRewardScreen(MathKt.roundToInt(chatQuality), freeSpeakingTotalTasks, freeSpeakingCompletedTasks, freeSpeakingWordsSpoken, MathKt.roundToInt(freeSpeakingNativeness), freeSpeakingLevel, freeSpeakingAvailable)
        return
        r1 = 0
        val i3: Int = 0
        if (Intrinsics.areEqual(chatDifficulty, ChatDifficulty.GUIDED_SPEAKING.toString())) {
        val list: List<ChatMessageItem> = chatMessages
        if ((list instanceof Collection) && list.isEmpty()) {
        i = 0
        } else {
        i = 0
        for (ChatMessageItem chatMessageItem : list) {
        if (chatMessageItem.isUserPhrase() && chatMessageItem.getGrammarResult() != null && (i = i + 1) < 0) {
        throwCountOverflow()
        val list2: List<ChatMessageItem> = chatMessages
        if ((list2 instanceof Collection) && list2.isEmpty()) {
        i2 = 0
        } else {
        i2 = 0
        for (ChatMessageItem chatMessageItem2 : list2) {
        if (chatMessageItem2.isUserPhrase() && chatMessageItem2.getGrammarResult() != null) {
        val grammarResult: GrammarResult = chatMessageItem2.getGrammarResult()
        Intrinsics.checkNotNull(grammarResult)
        if (grammarResult.getSimilarity() >= guidedSpeakingConfig.getSimilaritySensitivity() && (i2 = i2 + 1) < 0) {
        throwCountOverflow()
        val list3: List<ChatMessageItem> = chatMessages
        if (!(list3 instanceof Collection) || !list3.isEmpty()) {
        for (ChatMessageItem chatMessageItem3 : list3) {
        if (chatMessageItem3.isUserPhrase() && chatMessageItem3.getGrammarResult() != null) {
        val grammarResult2: GrammarResult = chatMessageItem3.getGrammarResult()
        Intrinsics.checkNotNull(grammarResult2)
        if (grammarResult2.isCorrectGrammar() && (i3 = i3 + 1) < 0) {
        throwCountOverflow()
        presenter.presentGuidedSpeakingRewardScreen(MathKt.roundToInt(chatQuality), i, i2, i3)
        return
        presenter.presentReadingChatRewardScreen(MathKt.roundToInt(chatQuality), chatId, challengeId, source != Source.JOURNEY)
    }
    fun reportIssue(): Unit {
        val z: Boolean = isFreeSpeaking
        presenter.presentIssueReportModal(z ? freeSpeakingChatId : chatId, chatDifficulty, z)
    }
    fun onMessageVideoPlay(itemIndex: Int): Unit {
        requestBottomPanelsHidden(true)
    }
    fun closeClicked(): Unit {
        launch(this, Dispatchers.getIO(), null, ChatPracticeInteractor$closeClicked$1(this, null), 2, null)
        close()
    }
    fun onNextPhraseTranslationClicked(): Unit {
        mixpanelAnalytics.CHATS_TAPPED_EXERCISE_TRANSLATE(partnerName, chatTitle, chatDifficulty, nextPhrase.getText())
    }
    fun checkAutoplayItem(): Unit {
        val list: List<ChatMessageItem> = chatMessages
        if ((list instanceof Collection) && list.isEmpty()) {
        return
        val it: Iterator<T> = list.iterator()
        while (it.hasNext()) {
        if (((ChatMessageItem) it.next()).getAutoplay()) {
        presenter.presentMessagesEnabledState(false)
        return
    }
    fun openWatchVideo(watchVideoId: Int): Unit {
        requestStopPlayingAllRecordings()
        presenter.presentWatchVideo(watchVideoId, isLolaSpeakApp)
    }
    fun saveMessagePlaybackSpeed(speed: ChatMessagePlaybackSpeed): Unit {
        localStorage.setChatMessagePlaybackSpeed(speed)
    }
    fun onUserAnswerFavoritesClicked(): Unit {
        stopNativeAudio()
        stopUserAudio()
        requestStopIntonationAudio()
        lastChatFavoritesSource = ChatFavoritesSource.USER_ANSWER
        lastChatFavoritesIndex = -1
        presenter.presentWordsCollectionSelector()
    }
    fun onChatMessageFavoritesClicked(itemIndex: Int): Unit {
        stopNativeAudio()
        requestStopIntonationAudio()
        requestStopPlayingAllRecordings()
        lastChatFavoritesSource = ChatFavoritesSource.CHAT_MESSAGE
        lastChatFavoritesIndex = itemIndex
        presenter.presentWordsCollectionSelector()
    }
    fun requestFavoritesAdd(wordsCollectionKind: WordsCollectionKind, wordsUserPackId: Int): Unit {
        String text
        val chatFavoritesSource: ChatFavoritesSource = lastChatFavoritesSource
        if (chatFavoritesSource == null) {
        return
        val i: Int = WhenMappings.$EnumSwitchMapping$1[chatFavoritesSource.ordinal()]
        if (i == 1) {
        val chatMessageItem: ChatMessageItem = (ChatMessageItem) getOrNull(chatMessages, lastChatFavoritesIndex)
        if (chatMessageItem != null) {
        if (chatMessageItem.isUserPhrase() && Intrinsics.areEqual(chatDifficulty, ChatDifficulty.GUIDED_SPEAKING.toString())) {
        text = chatMessageItem.getGuidedSpeakingHintText()
        } else {
        text = chatMessageItem.getText()
        presenter.presentFavoritesScreen(chatMessageItem.getPhraseId(), text, chatMessageItem.getTranslation(), chatDifficulty, chatId, partnerName, wordsCollectionKind, wordsUserPackId)
        } else {
        if (i != 2) {
        throw NoWhenBranchMatchedException()
        presenter.presentFavoritesScreen(nextPhrase.getPhraseId(), nextPhrase.getText(), nextPhrase.getTranslation(), chatDifficulty, chatId, partnerName, wordsCollectionKind, wordsUserPackId)
        lastChatFavoritesSource = null
        lastChatFavoritesIndex = -1
    }
    fun getQuality(text: String, recognizedIndices: List<WordIndex>): Float {
        List emptyList
        val str: String = text
        if (str.length() == 0 || recognizedIndices.isEmpty()) {
        return 0.0f
        val split: List<String> = Regex(" ").split(str, 0)
        if (!split.isEmpty()) {
        val listIterator: ListIterator<String> = split.listIterator(split.size())
        while (listIterator.hasPrevious()) {
        if (listIterator.previous().length() != 0) {
        emptyList = take(split, listIterator.nextIndex() + 1)
        break
        emptyList = emptyList()
        val length: Int = emptyList.toArray(String[0]).length
        val size: Int = recognizedIndices.size()
        if (size >= length) {
        return 100.0f
        return (size * 100.0f) / length
    }
    fun close(): Unit {
        presenter.close()
    }
}
