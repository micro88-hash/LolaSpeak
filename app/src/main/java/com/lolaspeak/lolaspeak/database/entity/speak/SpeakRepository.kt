package com.lolaspeak.lolaspeak.database.entity.speak

import com.lolaspeak.lolaspeak.utils.DbLog
import com.google.gson.Gson
import com.lolaspeak.lolaspeak.database.BackendDatabase
import com.lolaspeak.lolaspeak.database.dao.SpeakDataDao
import com.lolaspeak.lolaspeak.database.entity.appstate.AppStateRepository
import com.lolaspeak.lolaspeak.networking.OfflineMode
import com.lolaspeak.lolaspeak.services.offlinespeech.SherpaOnnxSpeech
import com.lolaspeak.lolaspeak.services.tutor.OfflineTutor
import com.lolaspeak.lolaspeak.database.entity.chatpractice.ChatPhraseContent
import com.lolaspeak.lolaspeak.database.entity.chatpractice.ChatPhraseInfo
import com.lolaspeak.lolaspeak.database.entity.chatpractice.ChatPhraseProgress
import com.lolaspeak.lolaspeak.database.entity.chatpractice.FreeSpeakingChatMessage
import com.lolaspeak.lolaspeak.database.entity.chatpractice.FreeSpeakingItemChatMap
import com.lolaspeak.lolaspeak.database.entity.episodeinfo.AlignedTextItemInfo
import com.lolaspeak.lolaspeak.database.entity.episodeinfo.EpisodeDataInfo
import com.lolaspeak.lolaspeak.database.entity.episodeinfo.EpisodeDataInfoInfo
import com.lolaspeak.lolaspeak.database.entity.episodeinfo.EpisodeInfoDataInfo
import com.lolaspeak.lolaspeak.database.entity.episodeinfo.EpisodeInfoProgressInfo
import com.lolaspeak.lolaspeak.database.entity.episodeinfo.PhrasePackEpisodeMap
import com.lolaspeak.lolaspeak.database.entity.episodeinfo.SegmentDataInfoInfo
import com.lolaspeak.lolaspeak.database.entity.episodeinfo.SegmentPronunciationDataInfo
import com.lolaspeak.lolaspeak.database.entity.episodeinfo.toAlignedTextEntity
import com.lolaspeak.lolaspeak.database.entity.episodeinfo.toEpisodeDataInfoEntity
import com.lolaspeak.lolaspeak.database.entity.episodeinfo.toEpisodePreviewProgressEntity
import com.lolaspeak.lolaspeak.database.entity.episodeinfo.toSegmentPronunciationDataInfoEntity
import com.lolaspeak.lolaspeak.database.entity.episodes.Benefits
import com.lolaspeak.lolaspeak.database.entity.episodes.CourseDataEntity
import com.lolaspeak.lolaspeak.database.entity.episodes.CourseDataInfo
import com.lolaspeak.lolaspeak.database.entity.episodes.toBenefitEntity
import com.lolaspeak.lolaspeak.database.entity.episodes.Courses
import com.lolaspeak.lolaspeak.database.entity.episodes.EpisodeInfo
import com.lolaspeak.lolaspeak.database.entity.episodes.EpisodeProgress
import com.lolaspeak.lolaspeak.database.entity.episodes.toCourseDataEntity
import com.lolaspeak.lolaspeak.database.entity.episodes.toCourseEntity
import com.lolaspeak.lolaspeak.database.entity.episodes.toEpisodePreviewEntity
import com.lolaspeak.lolaspeak.database.entity.episodes.toEpisodePreviewProgressEntity
import com.lolaspeak.lolaspeak.database.entity.episodetips.TipAlignedTextItemInfo
import com.lolaspeak.lolaspeak.database.entity.episodetips.TipDataInfoInfo
import com.lolaspeak.lolaspeak.database.entity.episodetips.TipSegmentDataInfoInfo
import com.lolaspeak.lolaspeak.database.entity.episodetips.TipSegmentPronunciationDataInfo
import com.lolaspeak.lolaspeak.database.entity.episodetips.TipsDataInfo
import com.lolaspeak.lolaspeak.database.entity.episodetips.toTipAlignedTextEntity
import com.lolaspeak.lolaspeak.database.entity.episodetips.toTipDataInfoEntity
import com.lolaspeak.lolaspeak.database.entity.episodetips.toTipSegmentPronunciationDataInfoEntity
import com.lolaspeak.lolaspeak.database.entity.journey.JourneySectionInfoInfo
import com.lolaspeak.lolaspeak.database.entity.journey.JourneyUnitInfoInfo
import com.lolaspeak.lolaspeak.database.entity.journey.JourneyUnitItemInfo
import com.lolaspeak.lolaspeak.database.entity.journey.toJourneySectionInfoModel
import com.lolaspeak.lolaspeak.database.entity.journey.toJourneyUnitInfoModel
import com.lolaspeak.lolaspeak.database.entity.journey.toJourneyUnitItemInfoModel
import com.lolaspeak.lolaspeak.database.entity.journey_v4.JourneyNextSectionInfo
import com.lolaspeak.lolaspeak.database.entity.journey_v4.JourneyResponseInfo
import com.lolaspeak.lolaspeak.database.entity.journey_v4.JourneySectionsDataInfoAllowed
import com.lolaspeak.lolaspeak.database.entity.journey_v4.JourneySectionsItemInfoInfo
import com.lolaspeak.lolaspeak.database.entity.journey_v4.JourneySectionsItemInfoProgress
import com.lolaspeak.lolaspeak.database.entity.words.WordsOfflineResponseInfo
import com.lolaspeak.lolaspeak.database.entity.journey_v4.toJourneyNextSectionInfoModel
import com.lolaspeak.lolaspeak.database.entity.journey_v4.toJourneySectionsItemInfoModel
import com.lolaspeak.lolaspeak.database.entity.practice.SegmentProgressInfo
import com.lolaspeak.lolaspeak.database.entity.practice.toSegmentProgressEntity
import com.lolaspeak.lolaspeak.database.entity.pronunciation.PronunciationPhraseInfo
import com.lolaspeak.lolaspeak.database.entity.pronunciation.PronunciationProgress
import com.lolaspeak.lolaspeak.database.entity.pronunciation.TranscriptionElementInfo
import com.lolaspeak.lolaspeak.database.entity.pronunciation.toPronunciationPhraseEntity
import com.lolaspeak.lolaspeak.database.entity.pronunciation.toTranscriptionElementEntity
import com.lolaspeak.lolaspeak.modules.chatpractice.model.FreeSpeakingChatProgressRequestParams
import com.lolaspeak.lolaspeak.modules.chatpractice.model.RegularChatProgressRequestParams
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatDifficulty
import com.lolaspeak.lolaspeak.networking.model.chatpractice.ChatDetails
import com.lolaspeak.lolaspeak.networking.model.chatpractice.ChatPhraseProgressResponse
import com.lolaspeak.lolaspeak.networking.model.chatpractice.FreeSpeakingChatDetails
import com.lolaspeak.lolaspeak.networking.model.chatpractice.FreeSpeakingProgressResponse
import com.lolaspeak.lolaspeak.networking.model.common.AlignedTextItem
import com.lolaspeak.lolaspeak.networking.model.common.OkResponse
import com.lolaspeak.lolaspeak.networking.model.episodeinfo.EpisodeInfoData
import com.lolaspeak.lolaspeak.networking.model.episodeinfo.EpisodeInfoProgress
import com.lolaspeak.lolaspeak.networking.model.episodes.CourseData
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyFlowVersionResponse
import com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneySectionsItemProgress
import com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneySectionsItem
import com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneyNextSection
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyUnit
import com.lolaspeak.lolaspeak.networking.model.journey.JourneySection
import com.lolaspeak.lolaspeak.database.entity.words.WordsRepository
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyItemProgressRequest
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyResponse
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest
import com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneyItemTypeData
import com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneyItemTypesResponse
import com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneySaveItemTypesRequest
import com.lolaspeak.lolaspeak.networking.model.episodetips.TipsData
import com.lolaspeak.lolaspeak.networking.model.episodetips.TipsNextVideo
import com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneyResponseV4
import com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneySectionsData
import com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneySectionsResponse
import com.lolaspeak.lolaspeak.networking.model.practice.EpisodeData
import com.lolaspeak.lolaspeak.networking.model.practice.EpisodeProgressRequest
import com.lolaspeak.lolaspeak.networking.model.practice.SegmentData
import com.lolaspeak.lolaspeak.networking.model.progress.CourseCompletedInfo
import com.lolaspeak.lolaspeak.networking.model.pronunciation.PhrasesPackSource
import com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationPhrasesData
import com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationProgressRequestData
import com.lolaspeak.lolaspeak.networking.model.speak.Course
import com.lolaspeak.lolaspeak.networking.model.speak.CoursesResponse
import com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingByTopicsResponse
import com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingCategoryTopicsResponse
import com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingData
import com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingProgramResponse
import com.lolaspeak.lolaspeak.networking.model.speak.PhrasePacksResponse
import com.lolaspeak.lolaspeak.networking.model.speak.ReadingChatsResponse
import com.lolaspeak.lolaspeak.networking.model.speak.SpeakResponse
import com.lolaspeak.lolaspeak.networking.model.speak.SpeakReadingChatPartner
import com.lolaspeak.lolaspeak.networking.model.speak.SpeakReadingChat
import com.lolaspeak.lolaspeak.networking.model.tips.TipsProgressRequestData
import com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeDataResponse
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.WordsToLearnDataResponse
import kotlin.collections.orEmpty


/** Tasks for the learner after the role play's opening (one per AI message, in turn). */
private val TUTOR_TASKS = listOf(
    "Answer the question in a full sentence.",
    "Add one more detail to your answer.",
    "Give a reason in your answer.",
    "Answer with two sentences.",
    "Use a describing word (adjective) in your answer.",
    "Say how you feel about it.",
)

class SpeakRepository(private val db: BackendDatabase) {
    private val dao: SpeakDataDao by lazy { db.speakDataDao() }
    private val gson = Gson()

    suspend fun getSpeakData(): SpeakResponse {
        return SpeakResponse(
            courses = getCourses().courses,
            // AI Speaking: one topic per category (the one in progress, else the first)
            freeSpeaking = getFreeSpeakingByTopics().freeSpeaking,
            pronunciation = getPhrasePacks().phrasePacks,
            chats = getSpeakReadingChats(),
            position = listOf("free_speaking", "chats", "courses", "pronunciation")
        )
    }

    /**
     * Reading Chats row on the Speak tab: per partner, the next chat that is not completed yet.
     * A chat not started yet gets the mode of the user's level, like the API:
     * BEGINNER -> "BEGINNER", INTERMEDIATE / ADVANCED -> "GUIDED_SPEAKING".
     */
    private suspend fun getSpeakReadingChats(): List<SpeakReadingChat> {
        val newChatLevel = if (userEnglishLevel() == LEVEL_BEGINNER) LEVEL_BEGINNER else "GUIDED_SPEAKING"
        return getReadingChats().data.mapNotNull { partner ->
            val chat = partner.chats.firstOrNull { preview -> preview.progress.none { it.completed } }
                ?: partner.chats.firstOrNull()
                ?: return@mapNotNull null
            val lastProgress = chat.progress.lastOrNull()
            SpeakReadingChat(
                id = chat.id,
                title = chat.title,
                cover = chat.cover ?: partner.cover,
                available = chat.available,
                partner = SpeakReadingChatPartner(partner.id, partner.name, partner.cover),
                completed = chat.progress.any { it.completed },
                level = when {
                    lastProgress == null -> newChatLevel
                    lastProgress.isGuidedSpeaking -> "GUIDED_SPEAKING"
                    else -> lastProgress.englishLevel
                },
            )
        }
    }

    suspend fun getFreeSpeakingByTopics(): FreeSpeakingByTopicsResponse {
        val categories = dao.getAllCategories()
        val items = categories.map { category ->
            // TODO: we have to get these items from history
            category.items.firstOrNull { it.progress != null && !it.progress.completed }
                ?: category.items.first()
        }
        return FreeSpeakingByTopicsResponse(
            freeSpeaking = FreeSpeakingData(items.map { it.toTopicModel() }, true),
            categories = categories.map { it.toModel() }
        )
    }

    suspend fun getFreeSpeakingProgram(): FreeSpeakingProgramResponse {
        return FreeSpeakingProgramResponse(
            data = dao.getAllSections().map { it.toModel(true) }
        )
    }

    suspend fun getFreeSpeakingCategoryTopics(categoryId: Int): FreeSpeakingCategoryTopicsResponse {
        return FreeSpeakingCategoryTopicsResponse(
            data = dao.getItemsForCategory(categoryId).map { it.toTopicModel() })
    }

    suspend fun deleteFreeSpeakingChat(topicId: Int, isUser: Int): OkResponse {
        // the offline tutor's conversation state of this chat goes with it
        dao.getFreeSpeakingItemChatMap(topicId)?.let { db.appStateDao().delete(tutorStateKey(it.chatId)) }
        // NOTE: this query will delete all related messages also from free_speaking_chat_message table
        val chatRoomCount = dao.deleteFreeSpeakingChatItem(topicId)
        return OkResponse(true)
    }

    suspend fun getFreeSpeakingChatDetails(topicId: Int, isUser: Int): FreeSpeakingChatDetails {
        if (dao.getFreeSpeakingItemChatMap(topicId) == null) {
            // NOTE: generate a new chat room id
            dao.putFreeSpeakingItemChatMap(FreeSpeakingItemChatMap(itemId = topicId))
        }
        val map = dao.getFreeSpeakingItemChatMap(topicId)
            ?: throw RuntimeException("creating chat room failed")
        var details = dao.getFreeSpeakingChatDetails(map.chatId)
            ?: throw IllegalArgumentException("creating chat room id is not allowed (itemId=$topicId)")
        if (details.messages.isNullOrEmpty()) {
            val nextMsg = generateNextMessage(map.chatId)
            dao.saveFreeSpeakingChat(nextMsg)
            details = dao.getFreeSpeakingChatDetails(map.chatId)
                ?: throw IllegalArgumentException("creating chat room id is not allowed (itemId=$topicId)")
        }
        return details.toModel()
    }

    suspend fun saveFreeSpeakingProgress(params: FreeSpeakingChatProgressRequestParams): FreeSpeakingProgressResponse {
        val chatId = params.chatId
        val msg = FreeSpeakingChatMessage(
            isUserPhrase = true,
            chatId = chatId,
            audio = params.audioPath.ifEmpty { null },
            video = params.videoPath.ifEmpty { null },
            preview = params.previewPath.ifEmpty { null },

            message = params.recognizedString,
            quality = params.quality,

            correctedText = params.grammarResult?.correctedSentence,
            similarity = params.grammarResult?.similarity,
            aiTask = null,      // this is always null in user msg
            isAiTaskCompleted = params.grammarResult?.goalCompleted ?: false,
            inserts = params.grammarResult?.inserts,
            deletions = params.grammarResult?.deletions,
            replaces = params.grammarResult?.replaces,
            equals = params.grammarResult?.equals,
            recognizedSentenceList = params.grammarResult?.recognizedSentenceList,
            improvedSentenceList = params.grammarResult?.improvedSentenceList,
            nativeness = params.grammarResult?.nativeness,
        )
        dao.saveFreeSpeakingChat(msg)

        val nextMsg = generateNextMessage(chatId)
        dao.saveFreeSpeakingChat(nextMsg)

        val chat = dao.getFreeSpeakingChatDetails(chatId)
            ?: throw IllegalArgumentException("chat room id is invalid: $chatId")

        val userMsgs = chat.messages?.filter { it.isUserPhrase }
        var sumQuality = 0f
        val spokenWords: MutableSet<String> = mutableSetOf()
        var cntNativeness = 0
        var sumScore = 0f
        userMsgs?.forEach {
            sumQuality += (it.quality ?: 0f)
            it.recognizedSentenceList?.let { spokenWords += it }
            cntNativeness += if (it.nativeness?.isNative == true) 1 else 0
            sumScore += it.nativeness?.level.toCefrScore()
        }
        val quality: Float? = userMsgs?.let { sumQuality / userMsgs.size.toFloat() }
        val nativeness: Int? = userMsgs?.let { cntNativeness * 100 / userMsgs.size }
        val avgLevel: Float? = userMsgs?.let { sumScore / userMsgs.size }

        // update free speaking item progress
        val progress = FreeSpeakingItemProgress(
            itemId = chat.room.id,
            goalsPassed = chat.totalTasksCompleted,
            quality = quality ?: 0f,
            wordsSpoken = spokenWords.size,
            completed = chat.completed,
            averageLevel = avgLevel?.toCefrLevel(),
            nativeness = nativeness?.toFloat()
        )
        dao.saveFreeSpeakingProgress(progress)

        return if (chat.completed) {
            FreeSpeakingProgressResponse(
                completed = chat.completed,
                totalTasks = chat.totalTasks,
                totalTasksCompleted = chat.totalTasksCompleted,
                message = nextMsg.toModel(),
                task = chat.task,
                taskTranslation = chat.taskTranslation,
                aiTaskCompleted = msg.isAiTaskCompleted,
                quality = quality,
                wordsSpoken = spokenWords.size,
                available = null,
                nativeness = nativeness?.toFloat(),
                averageLevel = avgLevel?.toCefrLevel(),
            )
        } else {
            FreeSpeakingProgressResponse(
                completed = chat.completed,
                totalTasks = chat.totalTasks,
                totalTasksCompleted = chat.totalTasksCompleted,
                message = nextMsg.toModel(),
                task = chat.task,
                taskTranslation = chat.taskTranslation,
                aiTaskCompleted = msg.isAiTaskCompleted,
                quality = null,
                wordsSpoken = null,
                available = null,
                nativeness = null,
                averageLevel = null,
            )
        }
    }

    suspend fun getReadingChats(): ReadingChatsResponse {
        return ReadingChatsResponse(dao.getAllChatPartner().map { it.toModel() })
    }

    suspend fun deleteChat(chatId: Int, chatDifficulty: String): OkResponse {
        dao.deleteChat(chatId, chatDifficulty)
        return OkResponse(true)
    }

    suspend fun getChatDetails(chatId: Int, chatDifficulty: String): ChatDetails {
        return dao.getChatDetails(chatId, ChatDifficulty.parse(chatDifficulty)).toModel()
    }

    suspend fun saveChatPhraseProgress(params: RegularChatProgressRequestParams): ChatPhraseProgressResponse {
        val phraseId = params.phraseId
        val difficulty = params.chatDifficulty
        val progress = ChatPhraseProgress(
            phraseId = phraseId,
            recognizedText = params.recognizedString,
            quality = params.quality,
            audioSource = params.audioPath,
            videoSource = params.videoPath,
            preview = params.previewPath,
            //createdAt = Date(),
            pronunciationResult = params.pronunciationResult,
            phonemesProbabilities = params.phonemesProbabilities,
            guidedSpeakingCorrectedText = params.grammarResult?.correctedSentence,
            guidedSpeakingSimilarity = params.grammarResult?.similarity,
            guidedSpeakingInserts = params.grammarResult?.inserts,
            guidedSpeakingDeletions = params.grammarResult?.deletions,
            guidedSpeakingReplaces = params.grammarResult?.replaces,
            guidedSpeakingEquals = params.grammarResult?.equals,
            guidedSpeakingRecognizedSentenceList = params.grammarResult?.recognizedSentenceList,
            guidedSpeakingImprovedSentenceList = params.grammarResult?.improvedSentenceList,
        )
        val progressId = dao.saveChatPhraseProgress(progress)
        dao.updateChatPhraseInfo(phraseId, difficulty, progressId)

        val phaseInfo = dao.getChatPhraseInfo(phraseId, difficulty)!!
        val phrases = dao.getChatPhrasesOrdered(phaseInfo.chatId, difficulty)

        val noPassedIndex = phrases.indexOfFirst { it.info.isUserPhrase && it.progress == null }
        return if (noPassedIndex == -1) {
            val userPhrases = phrases.filter { it.info.isUserPhrase }
            var sumOfQuality = 0.0f
            userPhrases.forEach { sumOfQuality += it.progress!!.quality }
            ChatPhraseProgressResponse(
                nextPhrases = listOf(),
                nextAnswer = null,
                completed = true,
                chatQuality = sumOfQuality / userPhrases.size,
            )
        } else {
            val nextAnswer = phrases.getOrNull(noPassedIndex)
            val partnerPhrase = phrases.getOrNull(noPassedIndex - 1)
            ChatPhraseProgressResponse(
                nextPhrases = partnerPhrase?.let { listOf(it.toModel()) },
                nextAnswer = nextAnswer?.toModel(),
                completed = true,
                chatQuality = null,
            )
        }
    }


    /***
     * private methods
     * */

    private fun String?.toCefrScore(): Int {
        return when (this) {
            "A1" -> 1
            "A2" -> 2
            "B1" -> 3
            "B2" -> 4
            "C2" -> 5
            "C1" -> 6
            else -> 3
        }
    }

    private fun Float.toCefrLevel(): String {
        return when {
            this < 1.5 -> "A1"
            this < 2.5 -> "A2"
            this < 3.5 -> "B1"
            this < 4.5 -> "B2"
            this < 5.5 -> "C1"
            else -> "C2"
        }
    }

    private suspend fun generateNextMessage(chatId: Int): FreeSpeakingChatMessage {
        // TODO: check chat task completed or not
        // TODO: generate a new ai message from ai task and make a response
        val chat = dao.getFreeSpeakingChatDetails(chatId)
            ?: throw IllegalArgumentException("chat room id is invalid: $chatId")
        if (!chat.completed && OfflineMode.enabled) {
            val userTurns = chat.messages.orEmpty().count { it.isUserPhrase }
            val lastUserText = chat.messages.orEmpty().lastOrNull { it.isUserPhrase }?.message
            tutorMessage(chatId, chat.room.id, userTurns, lastUserText)?.let { return it }
        }
        return if (chat.completed) {
            val task =
                if ((chat.messages?.count { it.isUserPhrase } ?: 0) < (chat.maxUsersPhraseCount
                        ?: 1000)) {
                    mutableListOf(
                        "Say a polite goodbye to someone.",
                        "Write a polite goodbye message."
                    )
                        .shuffled()
                        .first()
                } else {
                    "Say thank you politely."
                }
            val nextMessage =
                "I had a wonderful time chatting with you. Hope you have a great weekend!"
            FreeSpeakingChatMessage(
                isUserPhrase = false,
                chatId = chatId,
                message = nextMessage,
                aiTask = task,
                isAiTaskCompleted = false
            )
        } else {
            val tmpTask = mutableListOf(
                "Tell me a place you want to visit.",
                "Say the name of a place.",
                "Describe the type of place.",
                "Explain your reason for going.",
                "Describe the place's appearance.",
                "Guess the distance to the place.",
                "Say the name of a place.",
                "Describe the type of place.",
                "Explain an activity you'll do.",
                "Guess the walking time.",
                "Ask for directions to a park.",
                "Ask for a place by name.",
                "Describe the type of place you need.",
                "Name a place you want to visit.",
                "Ask about a famous spot.",
                "Ask about a place nearby.",
                "Describe your reason for visiting.",
                "Talk about a place you like.",
                "Share a place you plan to visit.",
                "Mention something unique about this city.",
                "Describe a favorite activity.",
                "Share something surprising about this city.",
                "Talk about exploring cities.",
                "Compare this city to another.",
            ).shuffled().first()

            FreeSpeakingChatMessage(
                isUserPhrase = false,
                chatId = chatId,
                message = "Tell me about $tmpTask",
                aiTask = tmpTask,
                isAiTaskCompleted = false
            )
        }
    }

    private fun tutorStateKey(chatId: Int) = "tutor_chat:$chatId"

    /**
     * Offline mode: the AI Speaking partner is the offline tutor engine (OfflineTutor). The first message is the
     * item's role-play opening, every next one is the tutor's reply to the learner (reaction, follow-up question).
     * The tutor's conversation state is kept in app_state_info ("tutor_chat:<chatId>").
     * Null when the tutor fails, then the old local messages are used.
     */
    private suspend fun tutorMessage(chatId: Int, itemId: Int, userTurns: Int, lastUserText: String?): FreeSpeakingChatMessage? =
        runCatching {
            val context = SherpaOnnxSpeech.context()
            val level = OfflineTutor.userLevel(context)
            val key = tutorStateKey(chatId)
            val stateJson = db.appStateDao().get(key)
            val first = stateJson == null || lastUserText.isNullOrBlank()
            val turn = if (first) {
                OfflineTutor.start(context, itemId, level)
            } else {
                OfflineTutor.reply(context, stateJson!!, lastUserText!!, level)
            }
            db.appStateDao().put(com.lolaspeak.lolaspeak.database.entity.appstate.AppStateInfo(key, turn.stateJson))
            val task = if (first) dao.getFreeSpeakingOpeningTask(itemId) ?: TUTOR_TASKS.first()
            else TUTOR_TASKS[userTurns % TUTOR_TASKS.size]
            DbLog.d(DbLog.TAG_APP_STATE, "tutor chat $chatId item $itemId turn $userTurns -> '${turn.text}' (task: $task)")
            FreeSpeakingChatMessage(
                isUserPhrase = false,
                chatId = chatId,
                message = turn.text,
                aiTask = task,
                isAiTaskCompleted = false,
            )
        }.onFailure { android.util.Log.e("LolaTutor", "offline tutor failed for chat $chatId", it) }.getOrNull()

    /***
     * TEMP public methods for save database
     * */
    suspend fun saveFreeSpeakingProgramSectionInfo(entity: FreeSpeakingProgramSectionInfo) {
        dao.saveFreeSpeakingProgramSectionInfo(entity)
    }

    suspend fun saveFreeSpeakingCategoryInfo(entity: FreeSpeakingCategoryInfo) {
        dao.saveFreeSpeakingCategoryInfo(entity)
    }

    suspend fun getFreeSpeakingItemMap(itemId: Int): FreeSpeakingItemMap? {
        return dao.getFreeSpeakingItemMap(itemId)
    }

    suspend fun getFreeSpeakingItem(itemId: Int): FreeSpeakingItemInfo? {
        return dao.getFreeSpeakingItem(itemId)
    }

    suspend fun getAllFreeSpeakingItems(): List<FreeSpeakingItemInfo> {
        return dao.getAllFreeSpeakingItems()
    }

    suspend fun saveFreeSpeakingItem(entity: FreeSpeakingItemInfo) {
        dao.saveFreeSpeakingItem(entity)
    }

    suspend fun saveFreeSpeakingItemMap(entity: FreeSpeakingItemMap) {
        dao.saveFreeSpeakingItemMap(entity)
    }

    suspend fun saveFreeSpeakingTempAiTask(entity: PrivateFreeSpeakingTempAiTask) {
        dao.saveFreeSpeakingTempAiTask(entity)
    }

    suspend fun updateFreeSpeakingItemInfo(id: Int, maxCount: Int, voiceType: String) {
        dao.updateFreeSpeakingItemInfo(id, maxCount, voiceType)
    }

    suspend fun saveChatPartnerInfo(entity: ReadingChatPartnerInfo) {
        dao.saveChatPartnerInfo(entity)
    }

    suspend fun saveChatPhrase(entity: ChatPhraseInfo) {
        dao.saveChatPhrase(entity)
    }

    suspend fun saveChatPhraseContent(entity: ChatPhraseContent) {
        dao.saveChatPhraseContent(entity)
    }

    suspend fun saveChatDetails(entity: ReadingChat) {
        dao.saveChatDetails(entity)
    }

    //SHS made for pronouncation
    suspend fun saveCategory(entity: SpeakPhrasesPacksCategory) {
        dao.saveCategory(entity)
    }

    suspend fun savePackInfo(entity: PhrasePackInfo) {
        dao.savePackInfo(entity)
    }

    suspend fun savePronunciationPhrase(entity: PronunciationPhraseInfo) {
        dao.savePronunciationPhrase(entity)
    }

    suspend fun saveTranscriptionElements(entity: TranscriptionElementInfo) {
        dao.saveTranscriptionElements(entity)
    }

    suspend fun saveCategoryMap(entity: PhrasePackCategoryMap) {
        dao.saveCategoryMap(entity)
    }

    suspend fun saveEpisodePhraseMap(entity: PhrasePackEpisodeMap) {
        dao.saveEpisodePhraseMap(entity)
    }

    //SHS made pronunciation Phrase

    suspend fun getPhrasesByPack(
        packId: Int,
        source: PhrasesPackSource?
    ): PronunciationPhrasesData {
        val pronunciationPhrasePacks = dao.getPhrasesByPack(packId)
        val temp = pronunciationPhrasePacks.map {
            it.info.toPronunciationPhraseEntity(it.progress?.toModel())
        }
        val transcriptionElement = dao.getTranscriptionElement().map {
            it.toTranscriptionElementEntity()
        }

        return PronunciationPhrasesData(
            data = temp,
            transcriptionElements = transcriptionElement
        )
    }

    suspend fun getPhrasePacks(): PhrasePacksResponse {
        val phrasePacksInfo = dao.getAllPhrasePacks()
        val phrasePacks = phrasePacksInfo.map { pack ->
            val pronunciationPhraseInfo = dao.getPhrasesByPack(pack.id)
            val speakPhraseCategory = dao.getSpeakPhraseCategoriesByPackId(pack.id)
            PhrasePack(
                info = pack,
                categories = speakPhraseCategory,
                data = pronunciationPhraseInfo
            ).toModel(true)
        }
        val speakPhrasesPacksCategory = dao.getSpeakPhraseCategories()

        return PhrasePacksResponse(
            phrasePacks = phrasePacks,
            phrasesPacksCategories = speakPhrasesPacksCategory.map { it.toModel() }
        )
    }

    suspend fun savePhraseProgress(data: PronunciationProgress) {
        dao.savePronunciationProgress(data)
        logPronunciation(
            "phrase ${data.phraseId} saved: quality=${data.pronunciationQuality} " +
                "fluency=${data.fluencyQuality} intonation=${data.intonationQuality} level=${data.englishLevel} " +
                "results=${data.results?.size ?: 0} audio=${data.audioFile}"
        )
    }


    //SHS made for episodes
    suspend fun saveCourse(data: Courses) {
        dao.saveCourse(data)
    }

    suspend fun saveEpisodeInfo(data: EpisodeInfo) {
        dao.saveEpisodeInfo(data)
    }

    suspend fun saveCourseDataInfo(data: CourseDataInfo) {
        dao.saveCourseDataInfo(data)
    }

    suspend fun saveEpisodeProgress(data: EpisodeProgress) {
        dao.saveEpisodeProgress(data)
    }

    suspend fun saveEpisodeInfoDataInfo(data: EpisodeInfoDataInfo) {
        dao.saveEpisodeInfoDataInfo(data)
    }

    suspend fun saveEpisodeInfoProgressInfo(data: EpisodeInfoProgressInfo) {
        dao.saveEpisodeInfoProgressInfo(data)
    }

    suspend fun saveSegmentProgressInfo(data: SegmentProgressInfo) {
        dao.saveSegmentProgressInfo(data)
    }

    suspend fun saveEpisodeDataInfoInfo(data: EpisodeDataInfoInfo) {
        dao.saveEpisodeDataInfoInfo(data)
    }

    suspend fun saveSegmentDataInfoInfo(data: SegmentDataInfoInfo) {
        dao.saveSegmentDataInfoInfo(data)
    }

    suspend fun saveAlignedTextItemInfo(data: AlignedTextItemInfo) {
        dao.saveAlignedTextItemInfo(data)
    }

    suspend fun saveSegmentPronunciationDataInfo(data: SegmentPronunciationDataInfo) {
        dao.saveSegmentPronunciationDataInfo(data)
    }

    suspend fun saveBenefits(data: Benefits) {
        dao.saveBenefits(data)
    }

    suspend fun saveEpisodeTipsDataInfo(data: TipsDataInfo) {
        dao.saveEpisodeTipsDataInfo(data)
    }

    suspend fun saveTipDataInfoInfo(data: TipDataInfoInfo) {
        dao.saveTipDataInfoInfo(data)
    }

    suspend fun saveTipSegmentDataInfoInfo(data: TipSegmentDataInfoInfo) {
        dao.saveTipSegmentDataInfoInfo(data)
    }

    suspend fun saveTipAlignedTextItemInfo(data: TipAlignedTextItemInfo) {
        dao.saveTipAlignedTextItemInfo(data)
    }

    suspend fun saveTipSegmentPronunciationDataInfo(data: TipSegmentPronunciationDataInfo) {
        dao.saveTipSegmentPronunciationDataInfo(data)
    }

    /**
     * Saves episode progress locally (replaces POST episodes progress).
     * Creates the progress row on the first save (the table is empty after a progress reset),
     * keeps previous values for fields the request does not send, and stores each segment
     * result once per (episode, segment).
     */
    suspend fun saveEpisodeInfoProgress(request: EpisodeProgressRequest) {
        val episodeId = request.episodeID
        val previous = dao.findEpisodeInfoProgressInfo(episodeId)
        val updated = EpisodeInfoProgressInfo(
            id = previous?.id ?: 0,
            episodeId = episodeId,
            pronunciationQuality = previous?.pronunciationQuality,
            tipsPassed = dao.countPassedTips(episodeId),
            trainingQuality = request.trainingQuality ?: previous?.trainingQuality,
            oscarQuality = request.oscarQuality ?: previous?.oscarQuality,
            journeyUnitId = request.journeyUnitId ?: previous?.journeyUnitId,
        )
        dao.upsertEpisodeInfoProgressInfo(updated)
        logEpisode(
            "episode $episodeId progress ${if (previous == null) "CREATED" else "updated"}: " +
                "training ${previous?.trainingQuality} -> ${updated.trainingQuality}, " +
                "oscar ${previous?.oscarQuality} -> ${updated.oscarQuality}, " +
                "tipsPassed ${previous?.tipsPassed} -> ${updated.tipsPassed}, journeyUnit=${updated.journeyUnitId}"
        )

        val segments = request.segmentProgressList.orEmpty()
        if (segments.isNotEmpty()) {
            dao.deleteSegmentProgress(episodeId, segments.map { it.segmentId })
            segments.forEach { segment ->
                dao.saveSegmentProgressInfo(
                    SegmentProgressInfo(
                        episodeInfoProgressId = episodeId,
                        segmentId = segment.segmentId,
                        file = segment.file,
                        recognizedText = segment.recognizedText,
                        quality = segment.quality,
                    )
                )
            }
            logEpisode("episode $episodeId segments saved: " +
                segments.joinToString { "${it.segmentId}=${it.quality}" })
        }

        val oscar = request.oscarQuality
        if (oscar != null && oscar > 0f) {
            dao.updateLastOscarQuality(episodeId, oscar)
            dao.findCourseIdForEpisode(episodeId)?.let { courseId ->
                val finished = dao.countCourseEpisodesWithOscar(courseId)
                dao.updateCourseOscarFinishedCount(courseId, finished)
                logEpisode("course $courseId: oscar finished $finished/${dao.countCourseEpisodes(courseId)} episodes")
            }
        }
    }

    private fun logEpisode(message: String) = DbLog.d(DbLog.TAG_EPISODE, "  · $message")

    private fun logPronunciation(message: String) = DbLog.d(DbLog.TAG_PRONUNCIATION, "  · $message")

    suspend fun getCourses(): CoursesResponse {
        val courses: List<Course> = dao.getAllCourses().map { course ->
            course.toCourseEntity()
        }
        return CoursesResponse(courses)
    }

    suspend fun getCourse(courseId: Int): CourseData {
        val courseData = dao.getCourseById(courseId)
        val benefits = dao.getBenifits(courseId).map { benefit ->
            benefit.toBenefitEntity()
        }
        val episodes = dao.getEpisodePreviews(courseId).map {
            it.episodesInfo.toEpisodePreviewEntity(
                it.progress?.toEpisodePreviewProgressEntity()
            )
        }
        val value = CourseDataEntity(
            courseData = courseData,
            benefits = benefits,
            episodes = episodes
        )

        return value.toCourseDataEntity(
            benefits = benefits,
            episodes = episodes
        )
    }

    suspend fun getPhrasesByEpisode(episodeId: Int): PronunciationPhrasesData {
        val phrasesIds = dao.getPhraseIdsByEpisodeId(episodeId)
        val phrasesDatas = dao.getPhrasesByPack(phrasesIds)
        val data = phrasesDatas.map {
            it.info.toPronunciationPhraseEntity(it.progress?.toModel())
        }
        val transcriptionElement = dao.getTranscriptionElement().map {
            it.toTranscriptionElementEntity()
        }
        return PronunciationPhrasesData(
            data = data,
            transcriptionElements = transcriptionElement
        )
    }

    suspend fun getEpisodeInfoData(episodeId: Int): EpisodeInfoData {
        val episodeInfoData = requireNotNull(
            dao.getEpisodeInfoData(episodeId)
        )

        val progress = episodeInfoData.progress?.let { progress ->
            EpisodeInfoProgress(
                pronunciationQuality = progress.episodeInfoProgress.pronunciationQuality,               // Need to calculate.
                tipsPassed = progress.episodeInfoProgress.tipsPassed,
                trainingQuality = progress.episodeInfoProgress.trainingQuality,
                oscarQuality = progress.episodeInfoProgress.oscarQuality,
                segmentsProgress = progress.segmentsProgress
                    .orEmpty()
                    .map { it.toSegmentProgressEntity() }
            )
        }

        return EpisodeInfoData(
            id = episodeInfoData.episodeInfoData.episodeId,
            name = episodeInfoData.episodeInfoData.name,
            courseId = episodeInfoData.episodeInfoData.courseId,
            courseTitle = episodeInfoData.episodeInfoData.courseTitle,
            tipsCount = episodeInfoData.episodeInfoData.tipsCount,
            progress = progress
        )
    }

    suspend fun getEpisode(episodeId: Int): EpisodeData {
        val episodeDataInfo = requireNotNull(
            dao.getEpisodeDataInfo(episodeId)
        )
        val timeLine = episodeDataInfo.timeLine.map { segmentDataInfo ->
            val alignedText = segmentDataInfo.alignedText.orEmpty().map {
                it.toAlignedTextEntity()
            }
            val segmentPronunciationData =
                segmentDataInfo.pronunciation?.toSegmentPronunciationDataInfoEntity()
            SegmentData(
                id = segmentDataInfo.segmentDataInfoInfo.episodeId,
                startTime = segmentDataInfo.segmentDataInfoInfo.startTime,
                endTime = segmentDataInfo.segmentDataInfoInfo.endTime,
                recognition = segmentDataInfo.segmentDataInfoInfo.recognition,
                position = segmentDataInfo.segmentDataInfoInfo.position,
                subtitlesSource = segmentDataInfo.segmentDataInfoInfo.subtitlesSource,
                subtitlesAudio = segmentDataInfo.segmentDataInfoInfo.subtitlesAudio,
                wizardID = segmentDataInfo.segmentDataInfoInfo.wizardID,
                hiddenWords = segmentDataInfo.segmentDataInfoInfo.hiddenWordsList,
                listenAndSpeak = segmentDataInfo.segmentDataInfoInfo.listenAndSpeakList,
                subtitlesTarget = segmentDataInfo.segmentDataInfoInfo.subtitlesTarget,
                pronunciation = segmentPronunciationData,
                alignedText = alignedText
            )
        }
        return episodeDataInfo.toEpisodeDataInfoEntity(timeLine)
    }

    suspend fun getEpisodeTips(episodeId: Int): TipsData {
        val tipsDataInfo = dao.getEpisodeTips(episodeId)
        if (tipsDataInfo.isEmpty()) {
            val episodeInfo = requireNotNull(dao.getEpisodeInfoData(episodeId)) {
                "Offline episode info for episode $episodeId is unavailable"
            }.episodeInfoData
            check(episodeInfo.tipsCount == 0) {
                "Offline tip content for episode $episodeId is unavailable"
            }
            return TipsData(episodeName = episodeInfo.name, tips = emptyList())
        }

        val tips = tipsDataInfo.map { tipDataInfo ->
            val tipsDataInfo = dao.getTipDataInfo(tipDataInfo.id)
            val timeLine = tipsDataInfo.timeLine.map { tipDataInfo ->
                val alignedText = tipDataInfo.alignedText.orEmpty().map {
                    it.toTipAlignedTextEntity()
                }
                val segmentPronunciationData =
                    tipDataInfo.pronunciation?.toTipSegmentPronunciationDataInfoEntity()
                SegmentData(
                    id = tipDataInfo.segmentDataInfoInfo.id,
                    startTime = tipDataInfo.segmentDataInfoInfo.startTime,
                    endTime = tipDataInfo.segmentDataInfoInfo.endTime,
                    recognition = tipDataInfo.segmentDataInfoInfo.recognition,
                    position = tipDataInfo.segmentDataInfoInfo.position,
                    subtitlesSource = tipDataInfo.segmentDataInfoInfo.subtitlesSource,
                    subtitlesAudio = tipDataInfo.segmentDataInfoInfo.subtitlesAudio,
                    wizardID = tipDataInfo.segmentDataInfoInfo.wizardID,
                    hiddenWords = tipDataInfo.segmentDataInfoInfo.hiddenWordsList,
                    listenAndSpeak = tipDataInfo.segmentDataInfoInfo.listenAndSpeakList,
                    subtitlesTarget = tipDataInfo.segmentDataInfoInfo.subtitlesTarget,
                    pronunciation = segmentPronunciationData,
                    alignedText = alignedText
                )
            }
            tipsDataInfo.toTipDataInfoEntity(timeLine)
        }
        val name = tipsDataInfo[0].name
        val packTitle = tipsDataInfo[0].packTitle

        val nextVideo = if (
            name.isNullOrEmpty() || packTitle.isNullOrEmpty()
        ) {
            null
        } else {
            TipsNextVideo(
                id = tipsDataInfo[0].id,
                name = name,
                packTitle = packTitle,
                coverImage = tipsDataInfo[0].coverImage
            )
        }
        return TipsData(
            episodeName = tipsDataInfo[0].episodeName,
            tips = tips,
            nextVideo = nextVideo
        )
    }

    /** Marks the tip completed and refreshes tipsPassed of its episode. */
    suspend fun saveTipProgress(data: TipsProgressRequestData) {
        val rows = dao.saveTipProgress(tipId = data.tipId, completed = data.completed)
        val episodeId = dao.findEpisodeIdForTip(data.tipId)
        if (episodeId == null) {
            logEpisode("tip ${data.tipId} completed=${data.completed} (rows=$rows), no episode found for this tip")
            return
        }
        val passed = dao.countPassedTips(episodeId)
        val previous = dao.findEpisodeInfoProgressInfo(episodeId)
        dao.upsertEpisodeInfoProgressInfo(
            previous?.copy(tipsPassed = passed)
                ?: EpisodeInfoProgressInfo(episodeId = episodeId, tipsPassed = passed, pronunciationQuality = null,
                    trainingQuality = null, oscarQuality = null)
        )
        logEpisode("tip ${data.tipId} completed=${data.completed} (rows=$rows) -> episode $episodeId tipsPassed $passed")
    }

    /** A course is passed when every episode of the course has finished its Oscar step. */
    suspend fun checkCourseIsCompleted(courseId: Int): CourseCompletedInfo {
        val total = dao.countCourseEpisodes(courseId)
        val finished = dao.countCourseEpisodesWithOscar(courseId)
        val passed = total > 0 && finished >= total
        logEpisode("course $courseId completed check: $finished/$total episodes finished -> passed=$passed")
        return CourseCompletedInfo(passed)
    }

    // SHS made for Journey
    //
    // Local journey engine: every response is computed from the journey_* base tables
    // (sections / units / items) plus the item state stored in journey_unit_item_info.
    // Display state is derived on read: COMPLETED items stay COMPLETED, the first unfinished
    // (visible) item of a section is CURRENT and the rest are FUTURE.

    private val wordsRepository by lazy { WordsRepository(db) }
    private val streaks by lazy { com.lolaspeak.lolaspeak.database.entity.streak.StreakRepository(db) }

    // --- kept for the API -> DB seeding code in BackendService (not used for reads any more)
    suspend fun saveJourneyV2Cache(response: JourneyResponse) =
        saveJourneyCache(JOURNEY_V2_CACHE_KEY, response)

    suspend fun saveJourneyFlowVersionCache(response: JourneyFlowVersionResponse) =
        saveJourneyCache(JOURNEY_FLOW_VERSION_CACHE_KEY, response)

    suspend fun saveJourneyItemTypesCache(response: JourneyItemTypesResponse) =
        saveJourneyCache(JOURNEY_ITEM_TYPES_CACHE_KEY, response)

    suspend fun saveJourneyWordsPracticeCache(itemId: Int, response: WordsPracticeDataResponse) =
        saveJourneyCache("journey-words-practice:$itemId", response)

    suspend fun saveJourneyWordsToLearnCache(itemId: Int, response: WordsToLearnDataResponse) =
        saveJourneyCache("journey-words-to-learn:$itemId", response)

    // --- flow
    suspend fun getJourneyFlowVersion(): JourneyFlowVersionResponse =
        JourneyFlowVersionResponse(useBothFlows = false, currentFlow = JOURNEY_FLOW_V3)

    // --- journey content
    suspend fun getJourneysV4(): JourneyResponseV4 {
        val snapshot = loadJourneySnapshot()
        return buildJourneyV4(snapshot, snapshot.currentSectionId())
    }

    suspend fun getJourneysV4(sectionId: Int): JourneyResponseV4 {
        val snapshot = loadJourneySnapshot()
        // a section opens once the sections before it are passed: any other id shows the current section
        val id = sectionId.takeIf { requested -> requested in snapshot.unlockedSectionIds() }
            ?: snapshot.currentSectionId()
        return buildJourneyV4(snapshot, id)
    }

    suspend fun getJourneysV2(): JourneyResponse {
        val snapshot = loadJourneySnapshot()
        val info = snapshot.sections.firstOrNull()?.let { dao.getJourneyResponseInfo(it.id) }
        return JourneyResponse(
            journeySections = snapshot.sections.mapNotNull { buildSection(snapshot, it.id) },
            inboxStatus = info?.inboxStatus ?: DEFAULT_INBOX_STATUS,
            hasRecentActivity = info?.hasRecentActivity ?: false,
            streaksCount = streaks.currentStreak(),
            streakActivated = streaks.isTodayActivated(),
            congratulationNeeded = false,
            unitsPassedCount = snapshot.unitsPassedCount(),
        )
    }

    suspend fun getJourneysSections(): JourneySectionsResponse {
        val snapshot = loadJourneySnapshot()
        return JourneySectionsResponse(
            journeySections = snapshot.sections.map { section ->
                val items = snapshot.sectionItems(section.id)
                val completed = items.count { it.isDone() }
                JourneySectionsItem(
                    id = section.id,
                    name = section.name,
                    position = section.position,
                    image = section.image,
                    description = snapshot.descriptions[section.id],
                    progress = JourneySectionsItemProgress(
                        total = items.size,
                        completed = completed,
                        isCompleted = items.isNotEmpty() && completed == items.size,
                    ),
                )
            }
        )
    }

    // --- progress
    suspend fun saveJourneyV3ItemProgress(request: JourneyItemProgressRequest?): OkResponse {
        val progress = requireNotNull(request) { "Journey item progress request is required" }
        completeJourneyItem(progress.itemId)
        return OkResponse(true)
    }

    suspend fun saveJourneyWordsState(itemId: Int, request: JourneyWordsProgressRequest?): OkResponse {
        val progress = request ?: return OkResponse(true)
        when (progress.action) {
            JourneyWordsProgressRequest.ACTION_STARTED -> {
                dao.updateJourneyItemStarted(itemId, true)
                val words = progress.words.orEmpty()
                DbLog.call(DbLog.TAG_WORDS, "startJourneyWords", "itemId" to itemId, "words" to words) {
                    wordsRepository.startJourneyWords(itemId, words)
                }
            }
            JourneyWordsProgressRequest.ACTION_COMPLETED -> completeJourneyItem(itemId)
        }
        return OkResponse(true)
    }

    /**
     * Offline there is no server to mark a journey item done: when the practice opened from the journey is
     * closed, the item is completed if that practice was passed (its result is in the progress tables).
     * Tips / videos are done when opened and words when their practice completes (see above).
     * Returns true when the item is done.
     */
    suspend fun completeJourneyItemIfFinished(itemId: Int): Boolean {
        val item = dao.getJourneyUnitItem(itemId) ?: return false
        if (item.isDone()) return true
        if (!isJourneyItemFinished(item)) return false
        completeJourneyItem(itemId)
        DbLog.d(DbLog.TAG_APP_STATE, "  · journey item $itemId (${item.type} ${item.id}) passed -> COMPLETED")
        return true
    }

    private suspend fun isJourneyItemFinished(item: JourneyUnitItemInfo): Boolean = when (item.type) {
        // the episode was played to its end (training: with pauses, oscar: without)
        "EPISODES" -> dao.findEpisodeInfoProgressInfo(item.id)
            ?.let { (it.trainingQuality ?: 0f) > 0f || (it.oscarQuality ?: 0f) > 0f } == true
        // every phrase of the pack was spoken once
        "PHRASES" -> dao.getPhrasesByPack(item.id).let { phrases ->
            phrases.isNotEmpty() && phrases.all { it.progress != null }
        }
        // every phrase of the user in the dialog was spoken once
        "CHATS" -> {
            val difficulty = if (item.isGuidedSpeaking == true) {
                ChatDifficulty.GUIDED_SPEAKING.toString()
            } else {
                item.englishLevel ?: ChatDifficulty.BEGINNER.toString()
            }
            val userPhrases = dao.getOrderedChatPhraseInfo(item.id, difficulty).filter { it.isUserPhrase }
            userPhrases.isNotEmpty() && userPhrases.all { it.progressId != null }
        }
        // all the goals of the conversation were reached
        // (the progress row is keyed by the topic id = the journey item's content id, not by the chat room id)
        "FREE_SPEAKING" -> dao.getFreeSpeakingProgress(item.id)?.completed == true
        else -> false
    }

    suspend fun getJourneyWordsToLearn(itemId: Int): WordsToLearnDataResponse =
        DbLog.call(DbLog.TAG_WORDS, "getJourneyWordsToLearn", "itemId" to itemId) { wordsRepository.getJourneyWordsToLearn(itemId) }

    suspend fun getJourneyWordsPracticeData(itemId: Int): WordsPracticeDataResponse {
        val item = dao.getJourneyUnitItem(itemId)
        val inProgressItem = item?.type == JourneyWordsProgressRequest.TYPE_WORDS_IN_PROGRESS
        return DbLog.call(DbLog.TAG_WORDS, "getJourneyWordsPracticeData", "itemId" to itemId, "inProgressItem" to inProgressItem) { wordsRepository.getJourneyWordsPracticeData(itemId, inProgressItem) }
    }

    private suspend fun completeJourneyItem(itemId: Int) {
        val item = dao.getJourneyUnitItem(itemId) ?: return
        dao.updateJourneyItemState(itemId, STATE_COMPLETED)
        val unit = dao.getJourneyUnit(item.unitId) ?: return
        val unitItems = dao.getJourneyItemsForUnit(unit.id)
        dao.updateJourneyUnitCompleted(unit.id, unitItems.isNotEmpty() && unitItems.all { it.isDone() })
        val sectionItems = dao.getJourneyItemsForSection(unit.sectionId)
        val completed = sectionItems.count { it.isDone() }
        dao.updateJourneySectionProgress(
            sectionId = unit.sectionId,
            total = sectionItems.size,
            completed = completed,
            isCompleted = sectionItems.isNotEmpty() && completed == sectionItems.size,
        )
    }

    // --- item type settings
    suspend fun getJourneyItemTypes(): JourneyItemTypesResponse {
        val disabled = getDisabledJourneyItemTypes()
        val types = dao.getJourneyItemTypeNames()
            .map { journeySettingsType(it, isGuidedSpeaking = false) }
            .distinct()
        return JourneyItemTypesResponse(
            data = types.map { JourneyItemTypeData(itemType = it, disabled = it in disabled) },
            minAvailableItemTypes = MIN_AVAILABLE_ITEM_TYPES,
        )
    }

    suspend fun saveJourneyItemType(data: JourneyItemTypeData?): OkResponse {
        val itemType = requireNotNull(data) { "Journey item type is required" }
        val disabled = getDisabledJourneyItemTypes().toMutableSet()
        if (itemType.disabled) disabled += itemType.itemType else disabled -= itemType.itemType
        saveJourneyCache(JOURNEY_DISABLED_TYPES_KEY, disabled.toList())
        return OkResponse(true)
    }

    suspend fun saveJourneyItemTypes(request: JourneySaveItemTypesRequest?): OkResponse {
        val saveRequest = requireNotNull(request) { "Journey item types request is required" }
        saveJourneyCache(JOURNEY_DISABLED_TYPES_KEY, saveRequest.itemTypes.distinct())
        return OkResponse(true)
    }

    private suspend fun getDisabledJourneyItemTypes(): Set<String> {
        val cached = db.wordsDataDao().getOfflineResponse(JOURNEY_DISABLED_TYPES_KEY) ?: return emptySet()
        return runCatching { gson.fromJson(cached.payload, Array<String>::class.java).toSet() }
            .getOrDefault(emptySet())
    }

    // --- snapshot / builders
    /** User's English level from app_state (POST users_preferences/levels); the app's default is INTERMEDIATE. */
    private suspend fun userEnglishLevel(): String =
        db.appStateDao().get(AppStateRepository.KEY_ENGLISH_LEVEL)?.trim()?.uppercase()
            ?.takeIf { it in ENGLISH_LEVELS }
            ?: DEFAULT_ENGLISH_LEVEL

    private class JourneySnapshot(
        val sections: List<JourneySectionInfoInfo>,
        val unitsBySection: Map<Int, List<JourneyUnitInfoInfo>>,
        val itemsByUnit: Map<Int, List<JourneyUnitItemInfo>>,
        val descriptions: Map<Int, String?>,
        val disabledTypes: Set<String>,
    ) {
        fun visibleItems(unitId: Int): List<JourneyUnitItemInfo> =
            itemsByUnit[unitId].orEmpty().filter {
                journeySettingsType(it.type, it.isGuidedSpeaking == true) !in disabledTypes
            }

        fun sectionItems(sectionId: Int): List<JourneyUnitItemInfo> =
            unitsBySection[sectionId].orEmpty().flatMap { visibleItems(it.id) }

        fun currentSectionId(): Int =
            sections.firstOrNull { section -> sectionItems(section.id).any { !it.isDone() } }?.id
                ?: sections.lastOrNull()?.id
                ?: error("Journey sections are empty in the local database")

        /** The sections up to the first one that still has an unfinished item (the current section). */
        fun unlockedSectionIds(): Set<Int> {
            val currentId = currentSectionId()
            return sections.map { it.id }.takeWhile { it != currentId }.toSet() + currentId
        }

        fun unitsPassedCount(): Int =
            unitsBySection.values.flatten().count { unit ->
                val items = itemsByUnit[unit.id].orEmpty()
                items.isNotEmpty() && items.all { it.isDone() }
            }
    }

    /**
     * Every English level has its own journey (v12). Only the sections of the user's level are shown;
     * a DB without level sections falls back to all sections.
     */
    private suspend fun loadJourneySnapshot(): JourneySnapshot {
        val level = userEnglishLevel()
        val sections = dao.getJourneySectionInfos(level).ifEmpty { dao.getJourneySectionInfos() }
        val sectionIds = sections.map { it.id }.toSet()
        val itemOrder = compareBy<JourneyUnitItemInfo>({ it.position }, { it.itemId }, { it.type })
        return JourneySnapshot(
            sections = sections,
            unitsBySection = dao.getAllJourneyUnits().filter { it.sectionId in sectionIds }.groupBy { it.sectionId },
            itemsByUnit = dao.getAllJourneyItems().sortedWith(itemOrder).groupBy { it.unitId },
            descriptions = dao.getJourneySectionDescriptions().associate { it.sectionId to it.description },
            disabledTypes = getDisabledJourneyItemTypes(),
        )
    }

    private fun buildSection(snapshot: JourneySnapshot, sectionId: Int): JourneySection? {
        val section = snapshot.sections.firstOrNull { it.id == sectionId } ?: return null
        var currentAssigned = false
        val units = snapshot.unitsBySection[sectionId].orEmpty().mapNotNull { unit ->
            val items = snapshot.visibleItems(unit.id)
            if (items.isEmpty()) return@mapNotNull null
            JourneyUnit(
                id = unit.id,
                name = unit.name,
                completed = items.all { it.isDone() },
                items = items.map { item ->
                    val state = when {
                        item.isDone() -> STATE_COMPLETED
                        !currentAssigned -> {
                            currentAssigned = true
                            STATE_CURRENT
                        }
                        else -> STATE_FUTURE
                    }
                    item.copy(state = state).toJourneyUnitItemInfoModel()
                },
            )
        }
        return JourneySection(
            id = section.id,
            name = section.name,
            position = section.position,
            image = section.image,
            units = units,
        )
    }

    private suspend fun buildJourneyV4(snapshot: JourneySnapshot, sectionId: Int): JourneyResponseV4 {
        val currentSection = requireNotNull(buildSection(snapshot, sectionId)) {
            "Journey section $sectionId is not present in the local database"
        }
        val sectionIndex = snapshot.sections.indexOfFirst { it.id == sectionId }
        val nextSection = snapshot.sections.getOrNull(sectionIndex + 1)?.let { next ->
            JourneyNextSection(
                id = next.id,
                name = next.name,
                position = next.position,
                image = next.image,
                description = snapshot.descriptions[next.id],
                numberOfItems = snapshot.sectionItems(next.id).size,
            )
        }
        val info = dao.getJourneyResponseInfo(sectionId)
        return JourneyResponseV4(
            journeySections = JourneySectionsData(
                currentSection = currentSection,
                nextSection = nextSection,
                itemTypesDisablingAllowed =
                    dao.getJourneySectionsDataInfoAllowed(sectionId)?.itemTypesDisablingAllowed ?: true,
            ),
            inboxStatus = info?.inboxStatus ?: DEFAULT_INBOX_STATUS,
            hasRecentActivity = info?.hasRecentActivity ?: false,
            streaksCount = streaks.currentStreak(),
            streakActivated = streaks.isTodayActivated(),
            congratulationNeeded = false,
            unitsPassedCount = snapshot.unitsPassedCount(),
        )
    }

    private suspend fun saveJourneyCache(cacheKey: String, data: Any?) {
        db.wordsDataDao().saveOfflineResponse(
            WordsOfflineResponseInfo(cacheKey = cacheKey, payload = gson.toJson(data))
        )
    }

    private companion object {
        const val JOURNEY_V2_CACHE_KEY = "journey-v2"
        const val JOURNEY_FLOW_VERSION_CACHE_KEY = "journey-flow-version"
        const val JOURNEY_ITEM_TYPES_CACHE_KEY = "journey-item-types"
        const val JOURNEY_DISABLED_TYPES_KEY = "setting:journey-disabled-item-types"
        const val JOURNEY_FLOW_V3 = "v3"
        const val DEFAULT_INBOX_STATUS = "EMPTY"
        const val MIN_AVAILABLE_ITEM_TYPES = 3
        const val DEFAULT_ENGLISH_LEVEL = "INTERMEDIATE"
        const val LEVEL_BEGINNER = "BEGINNER"
        val ENGLISH_LEVELS = setOf("BEGINNER", "INTERMEDIATE", "ADVANCED")

        const val STATE_COMPLETED = "COMPLETED"
        const val STATE_COMPLETED_LOCKED = "COMPLETED_LOCKED"
        const val STATE_CURRENT = "CURRENT"
        const val STATE_FUTURE = "FUTURE"

        fun JourneyUnitItemInfo.isDone(): Boolean =
            state == STATE_COMPLETED || state == STATE_COMPLETED_LOCKED

        /** Journey item type -> value used by the journey settings screen (JourneyItemType.settingsValue). */
        fun journeySettingsType(type: String, isGuidedSpeaking: Boolean): String = when (type) {
            "WORDS", "WORDS_IN_PROGRESS" -> "WORDS"
            "EPISODES" -> "EPISODE"
            "TIPS" -> "TIP"
            "PHRASES" -> "PHRASE_PACK"
            "CHATS" -> if (isGuidedSpeaking) "GUIDED_CHAT" else "CHAT"
            else -> type // WATCH_VIDEO, FREE_SPEAKING
        }
    }

    suspend fun saveJourneySectionsItemInfoInfo(data: JourneySectionsItemInfoInfo) {
        dao.saveJourneySectionsItemInfoInfo(data)
    }

    suspend fun saveJourneySectionsItemInfoProgress(data: JourneySectionsItemInfoProgress) {
        dao.saveJourneySectionsItemInfoProgress(data)
    }

    suspend fun saveJourneyResponseInfo(data: JourneyResponseInfo) {
        dao.saveJourneyResponseInfo(data)
    }

    suspend fun saveJourneySectionInfoInfo(data: JourneySectionInfoInfo) {
        dao.saveJourneySectionInfoInfo(data)
    }

    suspend fun saveJourneyUnitInfoInfo(data: JourneyUnitInfoInfo) {
        dao.saveJourneyUnitInfoInfo(data)
    }

    suspend fun saveJourneyUnitItemInfo(data: JourneyUnitItemInfo) {
        dao.saveJourneyUnitItemInfo(data)
    }

    suspend fun saveJourneyNextSectionInfo(data: JourneyNextSectionInfo) {
        dao.saveJourneyNextSectionInfo(data)
    }

    suspend fun saveJourneySectionsDataInfoAllowed(data: JourneySectionsDataInfoAllowed) {
        dao.saveJourneySectionsDataInfoAllowed(data)
    }
}
