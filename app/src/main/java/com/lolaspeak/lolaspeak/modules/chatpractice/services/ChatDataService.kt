package com.lolaspeak.lolaspeak.modules.chatpractice.services

import com.danikula.videocache.HttpProxyCacheServer
import com.lolaspeak.lolaspeak.extensions.cacheUrlAsync
import com.lolaspeak.lolaspeak.extensions.cleaned
import com.lolaspeak.lolaspeak.extensions.getRecognizedWordsIndices
import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatMessageItem
import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatPhraseContentType
import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatProgressResponse
import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatVoiceType
import com.lolaspeak.lolaspeak.modules.chatpractice.model.FreeSpeakingChatProgressRequestParams
import com.lolaspeak.lolaspeak.modules.chatpractice.model.FreeSpeakingChatStartData
import com.lolaspeak.lolaspeak.modules.chatpractice.model.FreeSpeakingTask
import com.lolaspeak.lolaspeak.modules.chatpractice.model.NextPhraseItem
import com.lolaspeak.lolaspeak.modules.chatpractice.model.PartnerMessageTheme
import com.lolaspeak.lolaspeak.modules.chatpractice.model.RegularChatProgressRequestParams
import com.lolaspeak.lolaspeak.modules.chatpractice.model.RegularChatStartData
import com.lolaspeak.lolaspeak.modules.chatpractice.networking.ChatPracticeNetworkingInput
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatDifficulty
import com.lolaspeak.lolaspeak.networking.model.chatpractice.ChatPhrase
import com.lolaspeak.lolaspeak.networking.model.chatpractice.FreeSpeakingHintRequest
import com.lolaspeak.lolaspeak.networking.model.chatpractice.FreeSpeakingTranslateRequest
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import com.lolaspeak.lolaspeak.services.grammar.model.GrammarResult
import com.lolaspeak.lolaspeak.services.pronunciation.PronunciationServiceType
import com.lolaspeak.lolaspeak.services.pronunciation.model.ProcessedPronunciationResult
import com.lolaspeak.lolaspeak.services.remoteconfig.model.FreeSpeakingConfig
import com.lolaspeak.lolaspeak.services.remoteconfig.model.PronunciationSettings
import com.lolaspeak.lolaspeak.services.texttospeech.TextToSpeechServiceInput
import java.io.File
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.joinAll
import kotlinx.coroutines.launch
import com.lolaspeak.lolaspeak.services.texttospeech.OfflineAudio

class ChatDataService(
    private val chatPracticeNetworking: ChatPracticeNetworkingInput,
    private val textToSpeechService: TextToSpeechServiceInput,
    private val proxy: HttpProxyCacheServer,
    private val pronunciationSettings: PronunciationSettings,
    private val freeSpeakingConfig: FreeSpeakingConfig,
    private val isLolaSpeakApp: Boolean,
    private var chatDifficulty: ChatDifficulty,
    private val isFreeSpeaking: Boolean,
    private val isUserGenerated: Boolean,
    private val chatId: Int,
    private var showAudioOnly: Boolean
) {
    private var partnerMessageTheme = PartnerMessageTheme.DEFAULT
    private var freeSpeakingPartnerImage = ""
    private var freeSpeakingPartnerVoice = ""
    private var translationsEnabled = true
    private var partnerVoice = "MALE"

    fun setTranslationsEnabled(enabled: Boolean) {
        translationsEnabled = enabled
    }

    fun setChatDifficulty(difficulty: ChatDifficulty) {
        chatDifficulty = difficulty
    }

    fun setShowAudioOnly(showAudioOnly: Boolean) {
        this.showAudioOnly = showAudioOnly
    }

    suspend fun getRegularChatStartData(): RegularChatStartData? {
        val chatDetails = chatPracticeNetworking.getChatDetails(chatId, chatDifficulty.toString())
            ?: return null
        partnerMessageTheme = PartnerMessageTheme.parse(chatDetails.theme)
        partnerVoice = OfflineAudio.partnerVoice(chatDetails.partner.name)

        val userPhrases = chatDetails.phrases.filter { it.isUserPhrase }
        val audioUrls = userPhrases.mapNotNull { it.progress?.audioSource }
        val videoUrls = userPhrases.mapNotNull { it.progress?.videoSource }
        precacheUsersMediaData(audioUrls + videoUrls)

        val messages = chatDetails.phrases.map { phrase ->
            val message = ChatMessageItem(
                id = phrase.id,
                phraseId = phrase.pronunciation.id,
                isUserPhrase = phrase.isUserPhrase,
                chatDifficulty = chatDifficulty,
                contentType = ChatPhraseContentType.parse(phrase.contentType),
                quality = phrase.progress?.quality ?: 0f,
                showFavorites = showFavorites,
                partnerMessageTheme = partnerMessageTheme,
                translationsEnabled = translationsEnabled,
                showAudioOnly = showAudioOnly,
            )
            if (phrase.isUserPhrase) {
                if (chatDifficulty == ChatDifficulty.GUIDED_SPEAKING) {
                    message.text = phrase.progress?.recognizedText ?: ""
                    message.guidedSpeakingHintText = phrase.content.textSource ?: ""
                } else {
                    message.text = phrase.content.textSource ?: ""
                }
                message.translation = if (translationsEnabled) {
                    phrase.content.textLocalized ?: ""
                } else {
                    ""
                }
                val audioSource = phrase.progress?.audioSource
                message.audioSource = if (!audioSource.isNullOrEmpty()) {
                    proxy.getProxyUrl(phrase.progress.audioSource)
                } else {
                    ""
                }
                val videoSource = phrase.progress?.videoSource
                message.videoSource = if (!videoSource.isNullOrEmpty()) {
                    proxy.getProxyUrl(phrase.progress.videoSource)
                } else {
                    ""
                }
                message.coverImage = phrase.progress?.preview ?: ""
                val textSource = phrase.content.textSource
                message.recognizedIndices = textSource?.getRecognizedWordsIndices(
                    phrase.progress?.recognizedText ?: "",
                ) ?: emptyList()
                if (message.contentType == ChatPhraseContentType.PRONUNCIATION) {
                    val transcription = phrase.content.transcription?.cleaned ?: ""
                    val phonemesProbabilities = phrase.progress?.phonemesProbabilities ?: emptyList()
                    message.pronunciationResult = PronunciationServiceType.processRecognitionResult(
                        transcription,
                        pronunciationSettings.beginnerSensitivity,
                        phonemesProbabilities,
                        phrase.content.targetSymbols,
                    )
                }
                val progress = phrase.progress
                message.grammarResult = GrammarResult(
                    similarity = progress?.guidedSpeakingSimilarity ?: 0f,
                    correctedSentence = progress?.guidedSpeakingCorrectedText ?: "",
                    inserts = progress?.guidedSpeakingInserts ?: emptyList(),
                    deletions = progress?.guidedSpeakingDeletions ?: emptyList(),
                    replaces = progress?.guidedSpeakingReplaces ?: emptyList(),
                    equals = progress?.guidedSpeakingEquals ?: emptyList(),
                    recognizedSentenceList = progress?.guidedSpeakingRecognizedSentenceList ?: emptyList(),
                    improvedSentenceList = progress?.guidedSpeakingImprovedSentenceList ?: emptyList(),
                    nativeness = null,
                    goalCompleted = null,
                )
            } else {
                setPartnerMessageFields(message, phrase)
            }
            message
        }

        val nextPhrase = chatDetails.next?.let { next ->
            NextPhraseItem(
                next,
                translationsEnabled,
                showFavorites,
                chatDifficulty,
            )
        } ?: NextPhraseItem.EMPTY

        val isUserPhraseMap = chatDetails.isUserPhraseMap ?: emptyList()

        return RegularChatStartData(
            chatTitle = chatDetails.title,
            partnerName = chatDetails.partner.name,
            totalPhrasesCount = chatDetails.totalPhrasesCount,
            started = chatDetails.started,
            isUserPhraseMap = isUserPhraseMap,
            messages = messages,
            nextPhrase = nextPhrase,
        )
    }

    suspend fun getFreeSpeakingChatStartData(): FreeSpeakingChatStartData? {
        val chatDetails = chatPracticeNetworking.getFreeSpeakingChatDetails(chatId, isUserGenerated)
            ?: return null

        freeSpeakingPartnerImage = chatDetails.smallestImage ?: ""
        freeSpeakingPartnerVoice = chatDetails.voiceType ?: ""

        val userPhrases = chatDetails.messages.filter { it.isUserPhrase }
        val audioUrls = userPhrases.mapNotNull { it.audio }
        val videoUrls = userPhrases.mapNotNull { it.video }
        precacheUsersMediaData(audioUrls + videoUrls)

        val messages = mutableListOf<ChatMessageItem>()
        for (freeSpeakingMessage in chatDetails.messages) {
            val audioSource = freeSpeakingMessage.audio
            val proxiedAudio = if (!audioSource.isNullOrEmpty()) {
                proxy.getProxyUrl(freeSpeakingMessage.audio)
            } else {
                ""
            }
            val videoSource = freeSpeakingMessage.video
            val proxiedVideo = if (!videoSource.isNullOrEmpty()) {
                proxy.getProxyUrl(freeSpeakingMessage.video)
            } else {
                ""
            }
            val message = ChatMessageItem(
                id = freeSpeakingMessage.id,
                phraseId = 0,
                isUserPhrase = freeSpeakingMessage.isUserPhrase,
                chatDifficulty = chatDifficulty,
                audioSource = proxiedAudio,
                videoSource = proxiedVideo,
                coverImage = freeSpeakingMessage.preview ?: "",
                text = freeSpeakingMessage.message,
                translation = getCachedFreeSpeakingTranslation(freeSpeakingMessage.message) ?: "",
                translationsEnabled = translationsEnabled,
                contentType = ChatPhraseContentType.FREE_SPEAKING,
                quality = freeSpeakingMessage.quality ?: 0f,
                showFavorites = showFavorites,
                partnerMessageTheme = partnerMessageTheme,
                freeSpeakingPartnerImage = freeSpeakingPartnerImage,
                showAudioOnly = showAudioOnly,
            )
            if (freeSpeakingMessage.isUserPhrase) {
                message.grammarResult = GrammarResult(
                    similarity = freeSpeakingMessage.similarity ?: 0f,
                    correctedSentence = freeSpeakingMessage.correctedText ?: "",
                    inserts = freeSpeakingMessage.inserts ?: emptyList(),
                    deletions = freeSpeakingMessage.deletions ?: emptyList(),
                    replaces = freeSpeakingMessage.replaces ?: emptyList(),
                    equals = freeSpeakingMessage.equals ?: emptyList(),
                    recognizedSentenceList = freeSpeakingMessage.recognizedSentenceList ?: emptyList(),
                    improvedSentenceList = freeSpeakingMessage.improvedSentenceList ?: emptyList(),
                    nativeness = freeSpeakingMessage.nativeness,
                    goalCompleted = null,
                )
            }
            messages.add(message)
        }

        if (chatDetails.isNew && freeSpeakingPartnerVoice.isNotEmpty()) {
            coroutineScope {
                messages.map { message ->
                    launch { getTtsAudioFile(message.text) }
                }.joinAll()
            }
        }

        if (chatDetails.completed &&
            chatDetails.totalTasks == chatDetails.totalTasksCompleted
        ) {
            val goalsMessage = ChatMessageItem.createNewMessage(
                ChatPhraseContentType.GOALS_ACHIEVED,
                chatDifficulty,
                translationsEnabled,
            )
            goalsMessage.freeSpeakingCompletedTasksCount = chatDetails.totalTasks
            val insertIndex = messages.size - 1
            if (insertIndex > 0) {
                messages.add(insertIndex, goalsMessage)
            } else {
                messages.add(goalsMessage)
            }
        }

        val task = chatDetails.task ?: ""
        val taskTranslation = chatDetails.taskTranslation ?: ""
        val freeSpeakingTask = FreeSpeakingTask(
            task,
            if (translationsEnabled) taskTranslation else task,
        )

        return FreeSpeakingChatStartData(
            chatId = chatDetails.chatId,
            partnerName = FREE_SPEAKING_PARTNER_NAME,
            isNew = chatDetails.isNew,
            completed = chatDetails.completed,
            messages = messages,
            nextPhrase = NextPhraseItem.createFreeSpeakingNextPhrase(freeSpeakingConfig.maxRecordingDurationMs),
            localTTSVoiceType = ChatVoiceType.parse(freeSpeakingPartnerVoice),
            description = chatDetails.description ?: "",
            maxUsersPhraseCount = chatDetails.maxUsersPhraseCount ?: 0,
            task = freeSpeakingTask,
            totalTasks = chatDetails.totalTasks,
            completedTasks = chatDetails.totalTasksCompleted,
        )
    }

    fun createUserAnswerMessage(
        nextPhrase: NextPhraseItem,
        recordedAudioPath: String,
        recordedVideoPath: String,
        recordedImagePath: String,
        recognizedText: String,
        recognizedIndices: List<WordIndex>,
        processedRecognitionResult: ProcessedPronunciationResult,
        grammarResult: GrammarResult?,
        quality: Float,
    ): ChatMessageItem {
        val displayText = if (isFreeSpeaking || chatDifficulty == ChatDifficulty.GUIDED_SPEAKING) {
            recognizedText
        } else {
            nextPhrase.text
        }
        return ChatMessageItem(
            id = nextPhrase.id,
            phraseId = nextPhrase.phraseId,
            isUserPhrase = true,
            chatDifficulty = chatDifficulty,
            videoSource = recordedVideoPath,
            audioSource = recordedAudioPath,
            coverImage = recordedImagePath,
            text = displayText,
            guidedSpeakingHintText = nextPhrase.text,
            translation = nextPhrase.translation,
            translationsEnabled = translationsEnabled,
            recognizedIndices = recognizedIndices,
            pronunciationResult = processedRecognitionResult,
            grammarResult = grammarResult,
            contentType = nextPhrase.contentType,
            quality = quality,
            showFavorites = nextPhrase.showFavorites,
            partnerMessageTheme = partnerMessageTheme,
            showAudioOnly = showAudioOnly,
        )
    }

    suspend fun deleteChat() {
        if (isFreeSpeaking) {
            chatPracticeNetworking.deleteFreeSpeakingChat(chatId, isUserGenerated)
        } else {
            chatPracticeNetworking.deleteChat(chatId, chatDifficulty.toString())
        }
    }

    suspend fun sendRegularChatProgress(
        progressParams: RegularChatProgressRequestParams,
    ): ChatProgressResponse? {
        val response = chatPracticeNetworking.saveChatPhraseProgress(progressParams) ?: return null

        val nextPhrase = response.nextAnswer?.let { nextAnswer ->
            NextPhraseItem(
                nextAnswer,
                translationsEnabled,
                showFavorites,
                chatDifficulty,
            )
        } ?: NextPhraseItem.EMPTY

        val messages = response.nextPhrases?.map { phrase ->
            val message = ChatMessageItem(
                id = phrase.id,
                phraseId = phrase.pronunciation.id,
                isUserPhrase = phrase.isUserPhrase,
                chatDifficulty = chatDifficulty,
                contentType = ChatPhraseContentType.parse(phrase.contentType),
                showFavorites = showFavorites,
                partnerMessageTheme = partnerMessageTheme,
                translationsEnabled = translationsEnabled,
                showAudioOnly = showAudioOnly,
            )
            setPartnerMessageFields(message, phrase)
            message
        } ?: emptyList()

        return ChatProgressResponse(
            chatQuality = response.chatQuality ?: 0f,
            nextPhrase = nextPhrase,
            messages = messages,
        )
    }

    suspend fun sendFreeSpeakingProgress(
        progressParams: FreeSpeakingChatProgressRequestParams,
    ): ChatProgressResponse? {
        val response = chatPracticeNetworking.saveFreeSpeakingProgress(progressParams) ?: return null

        val messages = mutableListOf<ChatMessageItem>()

        if (response.completed && response.totalTasks == response.totalTasksCompleted) {
            val goalsMessage = ChatMessageItem.createNewMessage(
                ChatPhraseContentType.GOALS_ACHIEVED,
                chatDifficulty,
                translationsEnabled,
            )
            goalsMessage.freeSpeakingCompletedTasksCount = response.totalTasks
            messages.add(goalsMessage)
        }

        val freeSpeakingMessage = response.message
        if (freeSpeakingMessage != null) {
            val audioSource = freeSpeakingMessage.audio
            val proxiedAudio = if (!audioSource.isNullOrEmpty()) {
                proxy.getProxyUrl(freeSpeakingMessage.audio)
            } else {
                ""
            }
            val videoSource = freeSpeakingMessage.video
            val proxiedVideo = if (!videoSource.isNullOrEmpty()) {
                proxy.getProxyUrl(freeSpeakingMessage.video)
            } else {
                ""
            }
            val message = ChatMessageItem(
                id = freeSpeakingMessage.id,
                phraseId = 0,
                isUserPhrase = freeSpeakingMessage.isUserPhrase,
                chatDifficulty = chatDifficulty,
                audioSource = proxiedAudio,
                videoSource = proxiedVideo,
                coverImage = freeSpeakingMessage.preview ?: "",
                text = freeSpeakingMessage.message,
                translation = getCachedFreeSpeakingTranslation(freeSpeakingMessage.message) ?: "",
                translationsEnabled = translationsEnabled,
                contentType = ChatPhraseContentType.FREE_SPEAKING,
                quality = freeSpeakingMessage.quality ?: 0f,
                showFavorites = showFavorites,
                partnerMessageTheme = partnerMessageTheme,
                freeSpeakingPartnerImage = freeSpeakingPartnerImage,
                showAudioOnly = showAudioOnly,
            )
            messages.add(message)
            getTtsAudioFile(freeSpeakingMessage.message)
        }

        val task = response.task ?: ""
        val taskTranslation = response.taskTranslation ?: ""
        val freeSpeakingTask = FreeSpeakingTask(
            task,
            if (translationsEnabled) taskTranslation else task,
        )

        return ChatProgressResponse(
            chatQuality = response.quality ?: 0f,
            nextPhrase = NextPhraseItem.createFreeSpeakingNextPhrase(freeSpeakingConfig.maxRecordingDurationMs),
            messages = messages,
            freeSpeakingTask = freeSpeakingTask,
            currentFreeSpeakingTaskCompleted = response.aiTaskCompleted,
            freeSpeakingCompleted = response.completed,
            freeSpeakingTotalTasks = response.totalTasks,
            freeSpeakingCompletedTasks = response.totalTasksCompleted,
            freeSpeakingWordsSpoken = response.wordsSpoken ?: 0,
            freeSpeakingAvailable = response.available ?: true,
            freeSpeakingNativeness = response.nativeness ?: 0f,
            freeSpeakingLevel = response.averageLevel ?: "A1"
        )
    }

    fun getCachedFreeSpeakingHint(request: FreeSpeakingHintRequest): String? =
        freeSpeakingHints[request]

    suspend fun cacheFreeSpeakingHint(request: FreeSpeakingHintRequest) {
        val response = chatPracticeNetworking.freeSpeakingHint(request, isUserGenerated)
        val result = response?.result
        if (!result.isNullOrEmpty()) {
            freeSpeakingHints[request] = result
        }
    }

    fun getCachedFreeSpeakingTranslation(text: String): String? =
        freeSpeakingTranslations[text]

    suspend fun cacheFreeSpeakingTranslation(text: String) {
        val response = chatPracticeNetworking.freeSpeakingTranslate(
            FreeSpeakingTranslateRequest(text),
        )
        val result = response?.result
        if (!result.isNullOrEmpty()) {
            freeSpeakingTranslations[text] = result
        }
    }

    suspend fun getTtsAudioFile(text: String): File? =
        textToSpeechService.getAudioFile(text, freeSpeakingPartnerVoice)

    private val showFavorites: Boolean
        get() = isLolaSpeakApp

    private suspend fun precacheUsersMediaData(urls: List<String>) {
        for (url in urls) {
            // the learner's own recordings are local files here (offline build): the proxy only knows http(s) sources,
            // asking it for a file path just fails (MalformedURLException) after a slow round trip per phrase
            if (!url.startsWith("http", ignoreCase = true)) continue
            if (!proxy.isCached(url)) {
                coroutineScope {
                    launch(Dispatchers.IO) {
                        proxy.cacheUrlAsync(url)
                    }
                }
            }
        }
    }

    private fun setPartnerMessageFields(message: ChatMessageItem, phrase: ChatPhrase) {
        message.voice = partnerVoice
        when (message.contentType) {
            ChatPhraseContentType.WATCH_VIDEO -> {
                message.watchVideoId = phrase.content.id ?: 0
                message.watchVideoDuration = phrase.content.duration ?: 0f
                message.text = phrase.content.name ?: ""
                message.coverImage = phrase.content.preview ?: ""
            }
            ChatPhraseContentType.PICTURE -> {
                message.coverImage = phrase.content.fileSource ?: ""
            }
            ChatPhraseContentType.VIDEO_LOOP -> {
                message.coverImage = phrase.content.coverSource ?: ""
                message.videoSource = if (!phrase.content.fileSource.isNullOrEmpty()) {
                    proxy.getProxyUrl(phrase.content.fileSource)
                } else {
                    ""
                }
            }
            else -> {
                message.text = phrase.content.textSource ?: ""
                message.translation = if (translationsEnabled) {
                    phrase.content.textLocalized ?: ""
                } else {
                    ""
                }
                message.audioSource = if (!phrase.content.audioSource.isNullOrEmpty()) {
                    proxy.getProxyUrl(phrase.content.audioSource)
                } else {
                    ""
                }
                message.videoSource = if (!phrase.content.fileSource.isNullOrEmpty()) {
                    proxy.getProxyUrl(phrase.content.fileSource)
                } else {
                    ""
                }
                message.alignedTextItems = phrase.content.alignedText ?: emptyList()
                message.coverImage = phrase.content.coverSource ?: ""
            }
        }
    }

    private companion object {
        private const val FREE_SPEAKING_PARTNER_NAME = "Free Speaking"
        private val freeSpeakingHints = LinkedHashMap<FreeSpeakingHintRequest, String>()
        private val freeSpeakingTranslations = LinkedHashMap<String, String>()
    }
}
