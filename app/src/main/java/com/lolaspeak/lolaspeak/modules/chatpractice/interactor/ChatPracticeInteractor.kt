package com.lolaspeak.lolaspeak.modules.chatpractice.interactor

import com.lolaspeak.lolaspeak.services.offlinespeech.SherpaOnnxSpeech
import com.lolaspeak.lolaspeak.services.texttospeech.OfflineAudio
import android.media.AudioAttributes
import android.media.MediaPlayer
import com.danikula.videocache.HttpProxyCacheServer
import com.lolaspeak.lolaspeak.extensions.getRecognizedWordsIndices
import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatFavoritesSource
import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatMessageItem
import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatMessagePlaybackSpeed
import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatPhraseContentType
import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatVoiceType
import com.lolaspeak.lolaspeak.modules.chatpractice.model.FreeSpeakingChatProgressRequestParams
import com.lolaspeak.lolaspeak.modules.chatpractice.model.FreeSpeakingTask
import com.lolaspeak.lolaspeak.modules.chatpractice.model.NextPhraseItem
import com.lolaspeak.lolaspeak.modules.chatpractice.model.RegularChatProgressRequestParams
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
import java.io.IOException
import java.util.LinkedList
import java.util.Queue
import java.util.UUID
import java.util.concurrent.atomic.AtomicBoolean
import kotlin.math.roundToInt
import kotlin.random.Random
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class ChatPracticeInteractor(
    private val presenter: ChatPracticePresenterInput,
    private val localStorage: LocalStorageInput,
    chatPracticeNetworking: ChatPracticeNetworkingInput,
    private val englishLevelNetworking: EnglishLevelNetworkingInput,
    private val recognizer: RecognizerInput,
    private val pronunciationService: PronunciationServiceType,
    private val linkingService: LinkingServiceType,
    private val intonationService: IntonationServiceType,
    private val grammarService: GrammarServiceType,
    private val remoteConfigService: RemoteConfigServiceInput,
    textToSpeechService: TextToSpeechServiceInput,
    proxy: HttpProxyCacheServer,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val internalAnalytics: InternalAnalyticsInput,
    private val internalAnalyticsV2: InternalAnalyticsV2Input,
    private val chatId: Int,
    private var chatDifficulty: String,
    private val challengeId: Int?,
    private val isFreeSpeaking: Boolean,
    private val isUserGenerated: Boolean,
    private val source: Source,
) : ChatPracticeInteractorInput, CoroutineScope by MainScope() {

    private val user: UserInput = User()
    private var chatTitle = ""
    private var partnerName = ""
    private var isUserPhraseMap: List<Boolean> = emptyList()
    private var chatMessages = mutableListOf<ChatMessageItem>()
    private var nextPhrase: NextPhraseItem = NextPhraseItem.EMPTY
    private var totalPhrasesCount = 0
    private var freeSpeakingChatId = 0
    private var freeSpeakingCompleted = false
    private var freeSpeakingTotalTasks = 0
    private var freeSpeakingCompletedTasks = 0
    private var freeSpeakingWordsSpoken = 0
    private var freeSpeakingNativeness = 0f
    private var freeSpeakingLevel = "A1"
    private var freeSpeakingAvailable = false
    private var currentFreeSpeakingTask: FreeSpeakingTask? = null
    private var maxUsersPhraseCount = 0
    private var nativeMediaPlayer: MediaPlayer? = null
    private var isNativeAudioPlayingNormally = false
    private var isNativeAudioPlayingSlowly = false
    private var userMediaPlayer: MediaPlayer? = null
    private var isUserAudioPlaying = false
    private val pronunciationSettings: PronunciationSettings = remoteConfigService.getPronunciationSettings()
    private val guidedSpeakingConfig: GuidedSpeakingConfig = remoteConfigService.getGuidedSpeakingConfig()
    private val freeSpeakingConfig: FreeSpeakingConfig = remoteConfigService.getFreeSpeakingConfig()
    private val recognitionTestEnabled: Boolean = remoteConfigService.androidRecognitionTestEnabled()
    private var recordedAudioPath = ""
    private var recognizedText = ""
    private var currentPronunciationResult: List<PronunciationResult>? = null
    private var currentPhonemesProbabilities: List<Float>? = null
    private var currentGrammarResult: GrammarResult? = null
    private var currentQualityFromService = 0f
    private var currentIntonationResult = ""
    private var chatQuality = 0f
    private var lastCongratulatedIndex: Int? = null
    private var userPerformedAnyActivityInChat = false
    private var partnerMessageQueue: Queue<ChatMessageItem> = LinkedList()
    private var tryAgainTooltipCounter = 0
    private var practiceSessionId = ""
    private var lastChatFavoritesSource: ChatFavoritesSource? = null
    private var lastChatFavoritesIndex = -1
    private var isNewRecognition = false
    private var totalRecognitionDurationSeconds = 0f
    private var totalUserRecordedAudioTimeSeconds = 0f
    private var maxRecognitionDurationSeconds = 0f
    private var phraseAttemptsCount = 0
    private var phrasesSentCount = 0
    private var aiSpeakingRecognitionTestSent = false
    private var recordingStartTime = 0L
    private val freeSpeakingHintExpanded = AtomicBoolean(false)
    private val isLolaSpeakApp = true
    private val isDevBackend = false
    private val chatDataService: ChatDataService
    private var availableVoiceNames: List<String> = emptyList()

    init {
        chatDataService = ChatDataService(
            chatPracticeNetworking,
            textToSpeechService,
            proxy,
            pronunciationSettings,
            freeSpeakingConfig,
            isLolaSpeakApp,
            ChatDifficulty.parse(chatDifficulty),
            isFreeSpeaking,
            isUserGenerated,
            chatId,
            localStorage.getChatsShowAudioOnly(user.id),
        )
    }

    private val translationsEnabled: Boolean
        get() {
            if (localStorage.currentLanguage != UserLanguageHelper.ENG_LANG_CODE) return true
            val secondLanguage = localStorage.secondLanguage
            return secondLanguage.isNotEmpty() && !isFreeSpeaking
        }

    private val freeSpeakingHintKey: FreeSpeakingHintRequest
        get() {
            val lastMessageText = chatMessages.firstOrNull()?.text.orEmpty()
            val taskText = currentFreeSpeakingTask?.text.orEmpty()
            return FreeSpeakingHintRequest(
                topicId = chatId,
                message = lastMessageText,
                task = taskText,
            )
        }

    override fun initialize() {
        presenter.presentLoaderState(true)
        chatDataService.setTranslationsEnabled(translationsEnabled)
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
    }

    override fun textToSpeechInitializationComplete(availableVoiceNames: List<String>) {
        this.availableVoiceNames = availableVoiceNames
        startChat()
    }

    private fun startChat() {
        practiceSessionId = UUID.randomUUID().toString()
        isNewRecognition = recognitionTestEnabled && Random.nextBoolean()
        totalRecognitionDurationSeconds = 0f
        totalUserRecordedAudioTimeSeconds = 0f
        maxRecognitionDurationSeconds = 0f
        phraseAttemptsCount = 0
        phrasesSentCount = 0
        aiSpeakingRecognitionTestSent = false
        freeSpeakingHintExpanded.set(false)
        launch(Dispatchers.IO) {
            var localTTSVoiceType = ChatVoiceType.MALE
            val fromJourney = source == Source.JOURNEY
            val messages: List<ChatMessageItem>
            val isNewChat: Boolean
            if (isFreeSpeaking) {
                val englishLevelResponse = englishLevelNetworking.getUsersLevel()
                englishLevelResponse?.level?.let { level ->
                    chatDifficulty = level
                    chatDataService.setChatDifficulty(ChatDifficulty.parse(chatDifficulty))
                }
                val startData = chatDataService.getFreeSpeakingChatStartData()
                if (startData == null) {
                    close()
                    return@launch
                }
                partnerName = startData.partnerName
                chatTitle = startData.description
                freeSpeakingChatId = startData.chatId
                freeSpeakingCompleted = startData.completed
                freeSpeakingTotalTasks = startData.totalTasks
                freeSpeakingCompletedTasks = startData.completedTasks
                currentFreeSpeakingTask = startData.task
                nextPhrase = startData.nextPhrase
                maxUsersPhraseCount = startData.maxUsersPhraseCount
                isNewChat = startData.isNew
                messages = startData.messages.toMutableList()
                localTTSVoiceType = startData.localTTSVoiceType
                if (!localStorage.getFreeSpeakingTooltipsShown(user.id)) {
                    val lastMessageText = messages.lastOrNull()?.text
                    if (!lastMessageText.isNullOrEmpty()) {
                        val hintKey = FreeSpeakingHintRequest(
                            topicId = chatId,
                            message = lastMessageText,
                            task = currentFreeSpeakingTask?.text.orEmpty(),
                        )
                        if (chatDataService.getCachedFreeSpeakingHint(hintKey).isNullOrEmpty()) {
                            chatDataService.cacheFreeSpeakingHint(hintKey)
                        }
                    }
                }
                mixpanelAnalytics.CHATS_STARTED_TOPIC(
                    partnerName,
                    chatTitle,
                    localStorage.selectedChatDifficulty.toString(),
                    source,
                )
                internalAnalyticsV2.freeSpeakingChatStart(chatId, practiceSessionId, fromJourney)
                if (isNewChat) {
                    val matchingVoices = localTTSVoiceType.getVoiceNames()
                        .filter { availableVoiceNames.contains(it) }
                    if (matchingVoices.isNotEmpty()) {
                        localStorage.setFreeSpeakingVoiceName(
                            freeSpeakingChatId,
                            matchingVoices.random(Random.Default),
                        )
                    } else {
                        localStorage.setFreeSpeakingVoiceName(freeSpeakingChatId, "en-US-language")
                    }
                }
            } else {
                val startData = chatDataService.getRegularChatStartData()
                if (startData == null) {
                    close()
                    return@launch
                }
                totalPhrasesCount = startData.totalPhrasesCount
                chatTitle = startData.chatTitle
                partnerName = startData.partnerName
                isUserPhraseMap = startData.isUserPhraseMap
                nextPhrase = startData.nextPhrase
                isNewChat = !startData.started
                messages = startData.messages.toMutableList()
                mixpanelAnalytics.CHATS_STARTED_TOPIC(
                    partnerName,
                    chatTitle,
                    localStorage.selectedChatDifficulty.toString(),
                    source,
                )
                internalAnalyticsV2.chatStart(chatId, practiceSessionId, chatDifficulty, fromJourney)
            }
            withContext(Dispatchers.Main) {
                presenter.presentRecognitionModel(
                    isFreeSpeaking && isLolaSpeakApp && isDevBackend,
                    if (isNewRecognition) "New" else "Old",
                )
                if (isFreeSpeaking) {
                    presenter.presentFreeSpeakingHeader(freeSpeakingTotalTasks, freeSpeakingCompletedTasks)
                    presenter.presentFreeSpeakingVoice(localStorage.getFreeSpeakingVoiceName(freeSpeakingChatId))
                } else {
                    presenter.presentNormalHeader(partnerName, chatTitle, totalPhrasesCount)
                    presenter.presentProgressUpdate(messages.size)
                }
                if (isNewChat) {
                    createPartnerMessageQueue(messages)
                    processPartnerMessageQueue()
                } else {
                    chatMessages = messages.asReversed().toMutableList()
                    presenter.presentMessages(chatMessages)
                }
                presenter.presentShowAudioOnlyButton(localStorage.getChatsShowAudioOnly(user.id))
                presenter.presentCurrentPlaybackSpeed(localStorage.chatMessagePlaybackSpeed)
                presenter.bindUserInputControlsView(nextPhrase, currentFreeSpeakingTask)
                presenter.presentLoaderState(false)
                if (!isNewChat) {
                    if (isChatCompleted()) {
                        presenter.presentTryAgainView()
                    } else {
                        presenter.presentStartOverView()
                    }
                }
            }
        }
    }

    private fun createPartnerMessageQueue(messages: List<ChatMessageItem>) {
        partnerMessageQueue = LinkedList()
        partnerMessageQueue.addAll(messages)
    }

    private fun processPartnerMessageQueue() {
        val message = partnerMessageQueue.poll()
        if (message != null) {
            userPerformedAnyActivityInChat = true
            message.autoplay = true
            chatMessages = chatMessages.toMutableList()
            chatMessages.add(0, message)
            presenter.presentMessagesEnabledState(true)
            presenter.presentMessages(chatMessages)
        } else {
            presenter.presentUserInputControlsView()
        }
    }

    private fun regularChatProgress(): Int {
        if (totalPhrasesCount <= 0) return 0
        return ((chatMessages.size / totalPhrasesCount.toFloat()) * 100).roundToInt()
    }

    private fun freeSpeakingChatCompletionRate(): Float {
        if (maxUsersPhraseCount > 0) {
            val userPhraseCount = chatMessages.count { it.isUserPhrase }
            return userPhraseCount / maxUsersPhraseCount.toFloat()
        }
        if (freeSpeakingTotalTasks > 0) {
            return freeSpeakingCompletedTasks / freeSpeakingTotalTasks.toFloat()
        }
        return 0f
    }

    private fun isChatCompleted(): Boolean {
        return if (isFreeSpeaking) freeSpeakingCompleted else regularChatProgress() >= 100
    }

    private fun setRecognizerListener() {
        recognizer.setListener(object : RecognizerInput.Callback {
            override fun onFinalResult(index: Int, hypothesis: String) = Unit

            override fun onRecognized(index: Int, hypothesis: String) {
                if (nextPhrase.id != index) return
                val text = nextPhrase.text
                val recognizedIndices = text.getRecognizedWordsIndices(hypothesis)
                recognizedText = hypothesis
                if (nextPhrase.isSpeechRecognition()) {
                    presenter.presentRecognitionPhrase(text, recognizedIndices)
                }
                val wordCount = text.trim().split(" ").size
                if (recognizedIndices.size == wordCount) {
                    if (lastCongratulatedIndex == index) return
                    lastCongratulatedIndex = index
                    if (nextPhrase.isSpeechRecognition()) {
                        finishUserAnswer()
                    }
                }
            }

            override fun onFileRecorded(index: Int, filepath: String) {
                recordedAudioPath = filepath
                if (isFreeSpeaking && recordingStartTime > 0) {
                    val duration = (System.currentTimeMillis() - recordingStartTime) / 1000f
                    totalUserRecordedAudioTimeSeconds += duration
                    recordingStartTime = 0L
                }
                presenter.presentRecordingFinished()
                presenter.presentRecordingProgressStop()
                requestPhraseButtonsState(true)
                if (nextPhrase.isSpeechRecognition()) {
                    if (checkRecognitionIsCorrect()) {
                        presenter.presentCongratulation()
                        launch(Dispatchers.Main) {
                            delay(750)
                            sendUserAnswer()
                        }
                    } else {
                        presenter.presentUserAudioPreview(filepath, showAudioButton = true)
                        checkRecognitionLessThanHalf()
                    }
                } else {
                    startServiceForContentType()
                }
            }

            override fun onError(error: String) {
                presenter.presentRecognitionError()
            }

            override fun onUserIsSpeaking(isSpeaking: Boolean) {
                presenter.presentUserIsSpeaking(isSpeaking)
            }

            override fun onUserSpeechAmplitude(amplitude: Int) {
                presenter.presentUserSpeechAmplitude(amplitude)
            }

            override fun onRecognitionStart() {
                lastCongratulatedIndex = null
                if (isFreeSpeaking) {
                    recordingStartTime = System.currentTimeMillis()
                }
                recordedAudioPath = ""
                recognizedText = ""
                currentPronunciationResult = null
                currentPhonemesProbabilities = null
                currentQualityFromService = 0f
                currentIntonationResult = ""
                currentGrammarResult = null
            }
        })
    }

    private fun checkRecognitionIsCorrect(): Boolean {
        val text = nextPhrase.text
        val recognizedIndices = text.getRecognizedWordsIndices(recognizedText)
        val wordCount = text.trim().split(" ").size
        return recognizedIndices.size == wordCount
    }

    private fun checkRecognitionLessThanHalf() {
        val text = nextPhrase.text
        val recognizedIndices = text.getRecognizedWordsIndices(recognizedText)
        val wordCount = text.trim().split(" ").size
        if (recognizedIndices.size * 2 >= wordCount || tryAgainTooltipCounter >= 2) return
        tryAgainTooltipCounter++
        presenter.presentRecognitionError()
        presenter.presentTryAgainTooltip(true)
    }

    private fun setPronunciationListener() {
        val servers = remoteConfigService.getAndroidPronunciationServers()
        val serverUrl = if (servers.isNotEmpty()) {
            servers.random(Random.Default)
        } else {
            ""
        }
        pronunciationService.setServerUrl(serverUrl)
        pronunciationService.setListener(object : PronunciationServiceType.PronunciationListener {
            override fun pronunciationOnRecognized(response: PronunciationResponse, filePath: String) {
                currentPronunciationResult = response.result
                currentPhonemesProbabilities = response.charLevelsProbs
                val processed = PronunciationServiceType.processRecognitionResult(
                    nextPhrase.transcription,
                    pronunciationSettings.beginnerSensitivity,
                    response.charLevelsProbs,
                    nextPhrase.targetSymbols,
                )
                currentQualityFromService = processed.score
                if (processed.score == 100f) {
                    presenter.presentCongratulation()
                }
                presenter.presentTranscriptionResult(processed)
                presenter.presentUserAudioPreview(recordedAudioPath, showAudioButton = true)
            }

            override fun pronunciationOnError(exception: Exception) {
                presenter.presentUserAudioPreview(recordedAudioPath, showAudioButton = true)
            }
        })
    }

    private fun setLinkingListener() {
        linkingService.setListener(object : LinkingServiceType.LinkingListener {
            override fun onRecognized(response: LinkingResponse) {
                val success = response.label == nextPhrase.linkingType && response.result
                currentQualityFromService = if (success) 100f else 0f
                if (success) presenter.presentCongratulation()
                presenter.presentLinkingResult(success)
                presenter.presentUserAudioPreview(recordedAudioPath, showAudioButton = true)
            }

            override fun onError(exception: Exception) {
                presenter.presentUserAudioPreview(recordedAudioPath, showAudioButton = true)
            }
        })
    }

    private fun setIntonationListener() {
        intonationService.setListener(object : IntonationServiceType.IntonationListener {
            override fun onRecognized(resultFilePath: String) {
                currentIntonationResult = resultFilePath
                currentQualityFromService = 100f
                presenter.presentUserIntonationPlayer(true)
                presenter.presentIntonationResult(recordedAudioPath, resultFilePath)
                presenter.presentUserAudioPreview(recordedAudioPath, showAudioButton = false)
            }

            override fun onError(exception: Exception) {
                presenter.presentRecognitionError()
                cancelUserAnswer()
            }
        })
    }

    private fun setGrammarListener() {
        grammarService.setListener(object : GrammarServiceType.GrammarListener {
            override fun onRecognized(
                textResult: String,
                grammarResult: GrammarResult,
                recognitionDurationSeconds: Float
            ) {
                recognizedText = textResult
                currentGrammarResult = grammarResult
                if (isFreeSpeaking) {
                    totalRecognitionDurationSeconds += recognitionDurationSeconds
                    if (recognitionDurationSeconds > maxRecognitionDurationSeconds) {
                        maxRecognitionDurationSeconds = recognitionDurationSeconds
                    }
                    phraseAttemptsCount++
                }
                var isPerfect = false
                if (isFreeSpeaking) {
                    currentQualityFromService = if (grammarResult.isCorrectGrammar) 100f else 0f
                    isPerfect = currentQualityFromService == 100f
                    if (isPerfect) {
                        presenter.presentFreeSpeakingResult(
                            recognizedText,
                            grammarResult.correctedSentence,
                            grammarResult.getImprovedIndices(),
                            grammarResult.getMistakeIndices(recognizedText),
                            grammarResult.nativeness!!,
                            grammarResult.goalCompleted == true,
                        )
                    }
                } else if (nextPhrase.isGuidedSpeaking()) {
                    val correctMeaning =
                        grammarResult.similarity >= guidedSpeakingConfig.similaritySensitivity
                    var quality = if (correctMeaning) 50f else 0f
                    if (grammarResult.isCorrectGrammar) {
                        quality += 50f
                    }
                    currentQualityFromService = quality
                    isPerfect = currentQualityFromService == 100f
                    if (isPerfect) {
                        presenter.presentGuidedSpeakingResult(
                            nextPhrase.text,
                            correctMeaning,
                            recognizedText,
                            grammarResult.correctedSentence,
                            grammarResult.getImprovedIndices(),
                            grammarResult.getMistakeIndices(recognizedText),
                        )
                    }
                }
                if (isPerfect) {
                    presenter.presentCongratulation()
                    sendUserAnswer()
                    return
                }
                presenter.presentUserAudioPreview(recordedAudioPath, showAudioButton = true)
            }

            override fun onError(exception: Exception) {
                presenter.presentRecognitionError()
                cancelUserAnswer()
                if (exception is GrammarService.TextLengthLimitException) {
                    presenter.presentTextLengthLimitWarning()
                }
            }
        })
    }

    override fun toggleNativeAudio(slowMode: Boolean) {
        if ((isNativeAudioPlayingNormally && !slowMode) || (isNativeAudioPlayingSlowly && slowMode)) {
            stopNativeAudio()
            return
        }
        stopNativeAudio()
        stopUserAudio()
        requestStopPlayingAllRecordings()
        playNativeAudio(slowMode)
    }

    override fun requestStopPlayingAllRecordings() {
        presenter.presentStopPlayingAllRecordings()
    }

    override fun requestStopPlayingAllRecordingsExcluding(excludingIndex: Int) {
        presenter.presentStopPlayingAllRecordingsExcluding(excludingIndex)
    }

    override fun requestStopIntonationAudio() {
        presenter.presentStopIntonationAudio()
    }

    override fun onUserAnswerGrammarClicked() {
        val grammarResult = currentGrammarResult ?: return
        stopNativeAudio()
        stopUserAudio()
        requestStopIntonationAudio()
        showGrammarSuggestions(recognizedText, grammarResult)
    }

    override fun onChatMessageGrammarClicked(itemIndex: Int) {
        val item = chatMessages.getOrNull(itemIndex) ?: return
        val grammarResult = item.grammarResult ?: return
        stopNativeAudio()
        requestStopIntonationAudio()
        requestStopPlayingAllRecordings()
        showGrammarSuggestions(item.text, grammarResult)
    }

    private fun showGrammarSuggestions(recognizedSentence: String, grammarResult: GrammarResult) {
        presenter.presentGrammarSuggestions(
            recognizedSentence,
            grammarResult.correctedSentence,
            grammarResult.getMistakeIndices(recognizedSentence),
            grammarResult.getImprovedIndices(),
        )
    }

    override fun onFreeSpeakingHintClicked() {
        if (freeSpeakingHintExpanded.get()) {
            freeSpeakingHintExpanded.set(false)
            presenter.presentFreeSpeakingHint(false, "")
            presenter.presentFreeSpeakingHintSkeleton(false)
            return
        }
        freeSpeakingHintExpanded.set(true)
        val cachedHint = chatDataService.getCachedFreeSpeakingHint(freeSpeakingHintKey)
        if (cachedHint.isNullOrEmpty()) {
            presenter.presentFreeSpeakingHint(true, "")
            presenter.presentFreeSpeakingHintSkeleton(true)
            launch(Dispatchers.IO) {
                chatDataService.cacheFreeSpeakingHint(freeSpeakingHintKey)
                withContext(Dispatchers.Main) {
                    presenter.presentFreeSpeakingHintSkeleton(false)
                    val hint = chatDataService.getCachedFreeSpeakingHint(freeSpeakingHintKey)
                    if (freeSpeakingHintExpanded.get() && !hint.isNullOrEmpty()) {
                        presenter.presentFreeSpeakingHint(true, hint)
                    }
                }
            }
        } else {
            presenter.presentFreeSpeakingHint(true, cachedHint)
        }
    }

    override fun onTranslationRequested(itemIndex: Int) {
        val message = chatMessages.getOrNull(itemIndex) ?: return
        launch(Dispatchers.IO) {
            chatDataService.cacheFreeSpeakingTranslation(message.text)
            withContext(Dispatchers.Main) {
                val translation = chatDataService.getCachedFreeSpeakingTranslation(message.text).orEmpty()
                message.translation = translation
                presenter.presentFreeSpeakingTranslationReady(itemIndex)
            }
        }
    }

    override fun requestShowAudioOnlyChange() {
        val wasAudioOnly = localStorage.getChatsShowAudioOnly(user.id)
        val showAudioOnly = !wasAudioOnly
        localStorage.setChatsShowAudioOnly(user.id, showAudioOnly)
        chatDataService.setShowAudioOnly(showAudioOnly)
        chatMessages.forEach { it.showAudioOnly = showAudioOnly }
        presenter.presentShowAudioOnlyButton(showAudioOnly)
        presenter.presentItemsShowAudioOnlyState()
        if (!wasAudioOnly) {
            mixpanelAnalytics.CHATS_TAPPED_LISTEN_MODE()
        } else {
            mixpanelAnalytics.CHATS_TAPPED_READ_MODE()
        }
    }

    override fun checkFreeSpeakingTooltips() {
        if (localStorage.getFreeSpeakingTooltipsShown(user.id)) return
        localStorage.setFreeSpeakingTooltipsShown(user.id, true)
        presenter.presentFreeSpeakingTooltips()
    }

    override fun requestTtsCompleted() {
        presenter.presentTtsCompleted()
    }

    override fun requestTextToSpeechPlay(text: String) {
        launch(Dispatchers.IO) {
            val ttsFile = chatDataService.getTtsAudioFile(text)
            withContext(Dispatchers.Main) {
                if (ttsFile != null) {
                    presenter.presentRemoteTextToSpeech(ttsFile)
                } else {
                    presenter.presentLocalTextToSpeech(text)
                }
            }
        }
    }

    override fun requestTextToSpeechStop() {
        presenter.presentTextToSpeechStop()
    }

    private fun playNativeAudio(slowMode: Boolean) {
        mixpanelAnalytics.CHATS_TAPPED_NATIVE_PHRASE(partnerName, chatTitle, chatDifficulty, nextPhrase.text)
        isNativeAudioPlayingNormally = !slowMode
        isNativeAudioPlayingSlowly = slowMode
        presenter.presentNativeAudioAnimationPlay(slowMode)
        val player = MediaPlayer()
        nativeMediaPlayer = player
        player.setOnCompletionListener {
            isNativeAudioPlayingNormally = false
            isNativeAudioPlayingSlowly = false
            presenter.presentNativeAudioAnimationStop()
        }
        player.setOnErrorListener { _, _, _ ->
            isNativeAudioPlayingNormally = false
            isNativeAudioPlayingSlowly = false
            presenter.presentNativeAudioAnimationStop()
            false
        }
        player.setAudioAttributes(
            AudioAttributes.Builder().setContentType(AudioAttributes.CONTENT_TYPE_SPEECH)
                .setUsage(AudioAttributes.USAGE_MEDIA).build(),
        )
        // offline the recording (CDN URL) is replaced by the on-device voice saying the phrase
        OfflineAudio.resolve(SherpaOnnxSpeech.context(), nextPhrase.audioSource, nextPhrase.text) { source ->
            if (nativeMediaPlayer !== player) return@resolve
            try {
                player.setDataSource(source)
                player.setOnPreparedListener { prepared ->
                    prepared.start()
                    prepared.playbackParams = prepared.playbackParams.setSpeed(if (slowMode) 0.5f else 1f)
                }
                player.prepareAsync()
            } catch (_: IOException) {
            }
        }
    }

    override fun stopNativeAudio() {
        isNativeAudioPlayingNormally = false
        isNativeAudioPlayingSlowly = false
        presenter.presentNativeAudioAnimationStop()
        try {
            if (nativeMediaPlayer?.isPlaying == true) {
                nativeMediaPlayer?.stop()
            }
            nativeMediaPlayer?.reset()
            nativeMediaPlayer?.release()
        } catch (_: Exception) {
            nativeMediaPlayer?.release()
        } finally {
            nativeMediaPlayer = null
        }
    }

    override fun toggleUserAudio() {
        if (isUserAudioPlaying) stopUserAudio() else {
            stopNativeAudio()
            playUserAudio()
        }
    }

    private fun playUserAudio() {
        if (recordedAudioPath.isEmpty()) return
        isUserAudioPlaying = true
        presenter.presentReplayUserAudioButtonState(true)
        val player = MediaPlayer()
        userMediaPlayer = player
        player.setOnCompletionListener {
            isUserAudioPlaying = false
            presenter.presentReplayUserAudioButtonState(false)
        }
        player.setOnErrorListener { _, _, _ ->
            isUserAudioPlaying = false
            presenter.presentReplayUserAudioButtonState(false)
            false
        }
        player.setAudioAttributes(
            AudioAttributes.Builder().setContentType(AudioAttributes.CONTENT_TYPE_SPEECH)
                .setUsage(AudioAttributes.USAGE_MEDIA).build(),
        )
        try {
            player.setDataSource(recordedAudioPath)
            player.setOnPreparedListener { it.start() }
            player.prepareAsync()
        } catch (_: IOException) {
        }
    }

    override fun stopUserAudio() {
        isUserAudioPlaying = false
        presenter.presentReplayUserAudioButtonState(false)
        try {
            if (userMediaPlayer?.isPlaying == true) {
                userMediaPlayer?.stop()
            }
            userMediaPlayer?.reset()
            userMediaPlayer?.release()
        } catch (_: Exception) {
            userMediaPlayer?.release()
        } finally {
            userMediaPlayer = null
        }
    }

    override fun requestPhraseButtonsState(enabled: Boolean) {
        presenter.presentPhraseButtonsState(enabled)
    }

    override fun requestBottomPanelsHidden(withAnimation: Boolean) {
        presenter.presentBottomPanelsHidden(withAnimation)
    }

    override fun requestContinueMessage() {
        processPartnerMessageQueue()
    }

    override fun notifyMessagePlaybackCompleted() {
        chatMessages.firstOrNull()?.autoplay = false
        presenter.presentMessagesEnabledState(true)
        if (isChatCompleted() && partnerMessageQueue.isEmpty()) {
            if (userPerformedAnyActivityInChat) {
                presenter.presentFinishView()
                launch(Dispatchers.IO) { trackChatFinishedEvents() }
            } else {
                presenter.presentTryAgainView()
            }
            return
        }
        processPartnerMessageQueue()
    }

    override fun startUserAnswer() {
        stopNativeAudio()
        requestStopIntonationAudio()
        requestStopPlayingAllRecordings()
        presenter.presentTryAgainTooltip(false)
        presenter.showUserAnswerInProgressOverlay()
        if (nextPhrase.isGuidedSpeaking()) {
            presenter.updateGuidedSpeakingHintsAndButtons(translationsEnabled)
        }
        requestPhraseButtonsState(false)
        val timeout = nextPhrase.calculatePhraseTimeout(pronunciationSettings.phonemesPerSecond)
        recognizer.start(
            nextPhrase.id,
            nextPhrase.text,
            timeout,
            nextPhrase.calculateEndOfSpeechTimeout(pronunciationSettings.endOfSpeechTimeout),
            nextPhrase.isSpeechRecognition(),
        )
        if (nextPhrase.isFreeSpeaking()) {
            presenter.presentRecordingProgressStart(timeout)
        }
    }

    override fun finishUserAnswer() {
        recognizer.stop()
    }

    override fun cancelUserAnswer() {
        presenter.hideUserAnswerInProgressOverlay()
        stopUserAudio()
        requestPhraseButtonsState(true)
        if (isFreeSpeaking) {
            presenter.presentEmptyFreeSpeakingResult()
        } else if (nextPhrase.isGuidedSpeaking()) {
            presenter.presentEmptyGuidedSpeakingResult(translationsEnabled)
        } else {
            presenter.presentCleanText()
            presenter.presentCleanTranscription(nextPhrase.targetSymbols)
            presenter.presentUserIntonationPlayer(false)
        }
    }

    override fun sendUserAnswer() {
        userPerformedAnyActivityInChat = true
        tryAgainTooltipCounter = 0
        freeSpeakingHintExpanded.set(false)
        if (isFreeSpeaking) phrasesSentCount++
        presenter.hideUserAnswerInProgressOverlay()
        requestPhraseButtonsState(true)
        if (isFreeSpeaking) {
            presenter.presentEmptyFreeSpeakingResult()
        } else if (nextPhrase.isGuidedSpeaking()) {
            presenter.presentEmptyGuidedSpeakingResult(translationsEnabled)
        } else {
            presenter.presentCleanText()
            presenter.presentEmptyIntonationPlayers()
            presenter.presentCleanTranscription(nextPhrase.targetSymbols)
        }
        stopNativeAudio()
        stopUserAudio()
        requestStopIntonationAudio()
        chatMessages = chatMessages.toMutableList().onEach { it.autoplay = false }
        val recognizedIndices = nextPhrase.text.getRecognizedWordsIndices(recognizedText)
        val processed = PronunciationServiceType.processRecognitionResult(
            nextPhrase.transcription,
            pronunciationSettings.beginnerSensitivity,
            currentPhonemesProbabilities.orEmpty(),
            nextPhrase.targetSymbols,
        )
        val quality = if (nextPhrase.isSpeechRecognition()) {
            getQuality(nextPhrase.text, recognizedIndices)
        } else {
            currentQualityFromService
        }
        chatMessages.add(
            0,
            chatDataService.createUserAnswerMessage(
                nextPhrase,
                recordedAudioPath,
                "",
                "",
                recognizedText,
                recognizedIndices,
                processed,
                currentGrammarResult,
                quality,
            ),
        )
        requestBottomPanelsHidden(false)
        val isUserPhraseAtIndex = isUserPhraseMap.getOrNull(chatMessages.size) ?: false
        if (isChatCompleted() || isUserPhraseAtIndex || isFreeSpeaking) {
            presenter.presentPartnerIsTyping(false)
        } else {
            presenter.presentPartnerIsTyping(true)
        }
        presenter.presentMessagesEnabledState(false)
        presenter.presentMessages(chatMessages)
        if (!isFreeSpeaking) {
            presenter.presentProgressUpdate(chatMessages.size)
        }
        launch(Dispatchers.IO) {
            val response = if (isFreeSpeaking) {
                val params = FreeSpeakingChatProgressRequestParams(
                    chatId = freeSpeakingChatId,
                    audioPath = recordedAudioPath,
                    previewPath = "",
                    recognizedString = recognizedText,
                    videoPath = "",
                    grammarResult = currentGrammarResult,
                    quality = quality,
                )
                chatDataService.sendFreeSpeakingProgress(params)
            } else {
                val params = RegularChatProgressRequestParams(
                    phraseId = nextPhrase.id,
                    chatDifficulty = chatDifficulty,
                    recognizedString = recognizedText,
                    quality = quality,
                    audioPath = recordedAudioPath,
                    previewPath = "",
                    videoPath = "",
                    intonationImagePath = currentIntonationResult,
                    pronunciationResult = currentPronunciationResult,
                    phonemesProbabilities = currentPhonemesProbabilities,
                    challengeId = this@ChatPracticeInteractor.challengeId,
                    grammarResult = currentGrammarResult,
                )
                chatDataService.sendRegularChatProgress(params)
            }

            if (response == null) return@launch

            chatQuality = response.chatQuality
            nextPhrase = response.nextPhrase
            freeSpeakingCompleted = response.freeSpeakingCompleted
            freeSpeakingWordsSpoken = response.freeSpeakingWordsSpoken
            freeSpeakingNativeness = response.freeSpeakingNativeness
            freeSpeakingLevel = response.freeSpeakingLevel
            freeSpeakingAvailable = response.freeSpeakingAvailable
            freeSpeakingTotalTasks = response.freeSpeakingTotalTasks
            freeSpeakingCompletedTasks = response.freeSpeakingCompletedTasks
            if (response.currentFreeSpeakingTaskCompleted) {
                withContext(Dispatchers.Main) {
                    presenter.presentTasksUpdate(
                        freeSpeakingTotalTasks,
                        freeSpeakingCompletedTasks,
                        currentFreeSpeakingTask?.let { listOf(it) } ?: emptyList()
                    )
                }
            }
            currentFreeSpeakingTask = response.freeSpeakingTask
            val hasNewPartnerPhrases = response.messages.isNotEmpty()
            if (isChatCompleted() && !hasNewPartnerPhrases) {
                withContext(Dispatchers.Main) {
                    requestBottomPanelsHidden(false)
                    presenter.presentMessagesEnabledState(true)
                    presenter.presentFinishView()
                }
                trackChatFinishedEvents()
                return@launch
            }
            if (hasNewPartnerPhrases) {
                withContext(Dispatchers.Main) {
                    requestBottomPanelsHidden(false)
                    createPartnerMessageQueue(response.messages)
                    processPartnerMessageQueue()
                }
            }
            withContext(Dispatchers.Main) {
                requestStopPlayingAllRecordings()
                presenter.bindUserInputControlsView(nextPhrase, currentFreeSpeakingTask)
                if (!isFreeSpeaking) {
                    presenter.presentProgressUpdate(chatMessages.size)
                }
                if (!hasNewPartnerPhrases) {
                    requestBottomPanelsHidden(false)
                    presenter.presentMessagesEnabledState(true)
                    presenter.presentUserInputControlsView()
                }
            }
        }
    }

    private fun sendAiSpeakingRecognitionTestEvent() {
        if (aiSpeakingRecognitionTestSent || !isFreeSpeaking || !recognitionTestEnabled) return
        val variant = if (isNewRecognition) "New" else "Old"
        val avgAttempts = if (phrasesSentCount > 0) phraseAttemptsCount.toFloat() / phrasesSentCount else 0f
        val avgDuration = if (phraseAttemptsCount > 0) {
            totalRecognitionDurationSeconds / phraseAttemptsCount
        } else {
            0f
        }
        mixpanelAnalytics.AI_SPEAKING_RECOGNITION_TEST(
            variant,
            totalRecognitionDurationSeconds,
            totalUserRecordedAudioTimeSeconds,
            avgAttempts,
            maxRecognitionDurationSeconds,
            phraseAttemptsCount,
            phrasesSentCount,
            avgDuration,
        )
        aiSpeakingRecognitionTestSent = true
    }

    private suspend fun trackChatFinishedEvents() {
        mixpanelAnalytics.CHATS_FINISHED_TOPIC(partnerName, chatTitle, chatDifficulty, chatQuality, source)
        internalAnalytics.eventChatFinished(chatQuality)
        if (isFreeSpeaking) {
            sendAiSpeakingRecognitionTestEvent()
            internalAnalyticsV2.freeSpeakingChatFinish(practiceSessionId, chatQuality / 100f)
        } else {
            internalAnalyticsV2.chatFinish(practiceSessionId, chatQuality / 100f)
        }
    }

    override fun onDestroy() {
        stopNativeAudio()
        stopUserAudio()
        requestStopIntonationAudio()
        requestStopPlayingAllRecordings()
        recognizer.destroy()
    }

    private fun startServiceForContentType() {
        when (nextPhrase.contentType) {
            ChatPhraseContentType.PRONUNCIATION ->
                pronunciationService.recognize(recordedAudioPath, nextPhrase.serviceTargetText)
            ChatPhraseContentType.LINKING -> linkingService.recognize(recordedAudioPath)
            ChatPhraseContentType.INTONATION ->
                if (com.lolaspeak.lolaspeak.networking.OfflineMode.enabled) {
                    // the intonation chart comes from a server: offline the recording is just played back
                    presenter.presentUserAudioPreview(recordedAudioPath, showAudioButton = true)
                } else {
                    intonationService.recognize(recordedAudioPath, nextPhrase.serviceTargetText)
                }
            ChatPhraseContentType.FREE_SPEAKING ->
                grammarService.recognizeWithCallback(
                    recordedAudioPath,
                    target = null,
                    withNativeness = true,
                    goalText = currentFreeSpeakingTask?.text,
                    isNewRecognition = isNewRecognition,
                )
            else -> if (nextPhrase.isGuidedSpeaking()) {
                grammarService.recognizeWithCallback(
                    recordedAudioPath,
                    nextPhrase.serviceTargetText,
                    withNativeness = false,
                    goalText = null,
                    isNewRecognition = false,
                )
            }
        }
    }

    override fun startOverFromReward() {
        mixpanelAnalytics.CHATS_TAPPED_TRY_AGAIN_REWARD(partnerName, chatTitle, chatDifficulty, chatQuality)
        startOverCurrentChat()
    }

    override fun startGuidedSpeakingFromReward() {
        clearScreenBeforeStartOver()
        localStorage.selectedChatDifficulty = ChatDifficulty.GUIDED_SPEAKING
        chatDifficulty = ChatDifficulty.GUIDED_SPEAKING.toString()
        chatDataService.setChatDifficulty(ChatDifficulty.GUIDED_SPEAKING)
        launch(Dispatchers.IO) { startChat() }
    }

    override fun startOverClicked() {
        mixpanelAnalytics.CHATS_TAPPED_START_OVER(partnerName, chatTitle, chatDifficulty)
        startOverCurrentChat()
    }

    private fun startOverCurrentChat() {
        clearScreenBeforeStartOver()
        launch(Dispatchers.IO) {
            chatDataService.deleteChat()
            startChat()
        }
    }

    private fun clearScreenBeforeStartOver() {
        chatMessages = mutableListOf()
        requestStopPlayingAllRecordings()
        presenter.presentMessages(chatMessages)
        requestBottomPanelsHidden(true)
        if (isFreeSpeaking) presenter.presentLoaderState(true)
    }

    override fun requestContinueChat() {
        mixpanelAnalytics.CHATS_TAPPED_CONTINUE(partnerName, chatTitle, chatDifficulty)
        presenter.presentContinueChat()
    }

    override fun requireRewardScreen() {
        mixpanelAnalytics.CHATS_TAPPED_FINISH(partnerName, chatTitle, chatDifficulty, chatQuality)
        requestStopPlayingAllRecordings()
        if (isFreeSpeaking) {
            presenter.presentFreeSpeakingRewardScreen(
                chatQuality.roundToInt(),
                freeSpeakingTotalTasks,
                freeSpeakingCompletedTasks,
                freeSpeakingWordsSpoken,
                freeSpeakingNativeness.roundToInt(),
                freeSpeakingLevel,
                freeSpeakingAvailable,
            )
            return
        }
        if (chatDifficulty == ChatDifficulty.GUIDED_SPEAKING.toString()) {
            var phrasesCount = 0
            var correctMeaning = 0
            var correctGrammar = 0
            chatMessages.forEach { item ->
                if (item.isUserPhrase && item.grammarResult != null) {
                    phrasesCount++
                    val grammar = item.grammarResult!!
                    if (grammar.similarity >= guidedSpeakingConfig.similaritySensitivity) correctMeaning++
                    if (grammar.isCorrectGrammar) correctGrammar++
                }
            }
            presenter.presentGuidedSpeakingRewardScreen(
                chatQuality.roundToInt(),
                phrasesCount,
                correctMeaning,
                correctGrammar,
            )
            return
        }
        presenter.presentReadingChatRewardScreen(
            chatQuality.roundToInt(),
            chatId,
            challengeId,
            source != Source.JOURNEY,
        )
    }

    override fun reportIssue() {
        presenter.presentIssueReportModal(
            if (isFreeSpeaking) freeSpeakingChatId else chatId,
            chatDifficulty,
            isFreeSpeaking,
        )
    }

    override fun onMessageVideoPlay(itemIndex: Int) {
        requestBottomPanelsHidden(true)
    }

    override fun closeClicked() {
        launch(Dispatchers.IO) {
            mixpanelAnalytics.CHATS_TAPPED_CLOSE(partnerName, chatTitle, chatDifficulty)
            if (isFreeSpeaking) {
                sendAiSpeakingRecognitionTestEvent()
                internalAnalyticsV2.freeSpeakingChatClose(
                    practiceSessionId,
                    freeSpeakingChatCompletionRate(),
                )
            } else {
                internalAnalyticsV2.chatClose(
                    practiceSessionId,
                    regularChatProgress() / 100f,
                )
            }
        }
        close()
    }

    override fun onNextPhraseTranslationClicked() {
        mixpanelAnalytics.CHATS_TAPPED_EXERCISE_TRANSLATE(
            partnerName,
            chatTitle,
            chatDifficulty,
            nextPhrase.text,
        )
    }

    override fun checkAutoplayItem() {
        if (chatMessages.any { it.autoplay }) {
            presenter.presentMessagesEnabledState(false)
        }
    }

    override fun openWatchVideo(watchVideoId: Int) {
        requestStopPlayingAllRecordings()
        presenter.presentWatchVideo(watchVideoId, isLolaSpeakApp)
    }

    override fun saveMessagePlaybackSpeed(speed: ChatMessagePlaybackSpeed) {
        localStorage.chatMessagePlaybackSpeed = speed
    }

    override fun onUserAnswerFavoritesClicked() {
        stopNativeAudio()
        stopUserAudio()
        requestStopIntonationAudio()
        lastChatFavoritesSource = ChatFavoritesSource.USER_ANSWER
        lastChatFavoritesIndex = -1
        presenter.presentWordsCollectionSelector()
    }

    override fun onChatMessageFavoritesClicked(itemIndex: Int) {
        stopNativeAudio()
        requestStopIntonationAudio()
        requestStopPlayingAllRecordings()
        lastChatFavoritesSource = ChatFavoritesSource.CHAT_MESSAGE
        lastChatFavoritesIndex = itemIndex
        presenter.presentWordsCollectionSelector()
    }

    override fun requestFavoritesAdd(wordsCollectionKind: WordsCollectionKind, wordsUserPackId: Int) {
        val favoritesSource = lastChatFavoritesSource ?: return
        when (favoritesSource) {
            ChatFavoritesSource.CHAT_MESSAGE -> {
                val item = chatMessages.getOrNull(lastChatFavoritesIndex) ?: return
                val text = if (item.isUserPhrase &&
                    chatDifficulty == ChatDifficulty.GUIDED_SPEAKING.toString()
                ) {
                    item.guidedSpeakingHintText
                } else {
                    item.text
                }
                presenter.presentFavoritesScreen(
                    item.phraseId,
                    text,
                    item.translation,
                    chatDifficulty,
                    chatId,
                    partnerName,
                    wordsCollectionKind,
                    wordsUserPackId,
                )
            }
            ChatFavoritesSource.USER_ANSWER -> {
                presenter.presentFavoritesScreen(
                    nextPhrase.phraseId,
                    nextPhrase.text,
                    nextPhrase.translation,
                    chatDifficulty,
                    chatId,
                    partnerName,
                    wordsCollectionKind,
                    wordsUserPackId,
                )
            }
        }
        lastChatFavoritesSource = null
        lastChatFavoritesIndex = -1
    }

    private fun getQuality(text: String, recognizedIndices: List<WordIndex>): Float {
        if (text.isEmpty() || recognizedIndices.isEmpty()) return 0f
        val words = text.split(" ").dropLastWhile { it.isEmpty() }
        val wordCount = words.size
        if (wordCount == 0) return 0f
        return if (recognizedIndices.size >= wordCount) {
            100f
        } else {
            recognizedIndices.size * 100f / wordCount
        }
    }

    override fun close() {
        presenter.close()
    }
}
