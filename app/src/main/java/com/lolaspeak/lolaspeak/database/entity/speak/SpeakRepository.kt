package com.lolaspeak.lolaspeak.database.entity.speak

import com.google.gson.Gson
import com.lolaspeak.lolaspeak.database.BackendDatabase
import com.lolaspeak.lolaspeak.database.dao.SpeakDataDao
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
import com.lolaspeak.lolaspeak.networking.model.tips.TipsProgressRequestData
import com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeDataResponse
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.WordsToLearnDataResponse
import kotlin.collections.orEmpty


class SpeakRepository(private val db: BackendDatabase) {
    private val dao: SpeakDataDao by lazy { db.speakDataDao() }
    private val gson = Gson()

    suspend fun getSpeakData(): SpeakResponse {
        return SpeakResponse(
            courses = getCourses().courses,
            freeSpeaking = FreeSpeakingData(data = emptyList(), available = false),
            pronunciation = getPhrasePacks().phrasePacks,
            chats = emptyList(),
            position = listOf("courses", "pronunciation")
        )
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
        val savedId = dao.savePronunciationProgress(data)
        val temp = savedId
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

    suspend fun saveEpisodeInfoProgress(request: EpisodeProgressRequest) {
        val episodeInfoProgress = dao.getEpisodeInfoProgressById(request.episodeID)
        val newEpisodeInfoProgress = EpisodeInfoProgressInfo(
            episodeId = request.episodeID,
            trainingQuality = request.trainingQuality
                ?: episodeInfoProgress.episodeInfoProgress.trainingQuality,
            oscarQuality = request.oscarQuality
                ?: episodeInfoProgress.episodeInfoProgress.oscarQuality,
            journeyUnitId = request.journeyUnitId
                ?: episodeInfoProgress.episodeInfoProgress.journeyUnitId,
            tipsPassed = episodeInfoProgress.episodeInfoProgress.tipsPassed
        )
        dao.updateEpisodeInfoProgress(
            episodeId = newEpisodeInfoProgress.episodeId,
            pronunciationQuality = newEpisodeInfoProgress.pronunciationQuality,
            tipsPassed = newEpisodeInfoProgress.tipsPassed,
            trainingQuality = newEpisodeInfoProgress.trainingQuality,
            oscarQuality = newEpisodeInfoProgress.oscarQuality,
            journeyUnitId = newEpisodeInfoProgress.journeyUnitId
        )
        if (episodeInfoProgress.segmentsProgress == null) {
            request.segmentProgressList.orEmpty().forEach { segmentProgress ->
                dao.saveSegmentProgressInfo(
                    SegmentProgressInfo(
                        episodeInfoProgressId = request.episodeID,
                        segmentId = segmentProgress.segmentId,
                        file = segmentProgress.file,
                        recognizedText = segmentProgress.recognizedText,
                        quality = segmentProgress.quality,
                    )
                )
            }
        } else {
            episodeInfoProgress.segmentsProgress.forEachIndexed { index, info ->
                request.segmentProgressList?.get(index)?.let { segmentProgress ->
                    dao.updateSegmentProgressInfo(
                        segmentId = segmentProgress.segmentId,
                        file = segmentProgress.file,
                        recognizedText = segmentProgress.recognizedText,
                        quality = segmentProgress.quality
                    )
                }
            }
        }
    }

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

    suspend fun saveTipProgress(data: TipsProgressRequestData) {
        dao.saveTipProgress(tipId = data.tipId, completed = data.completed)
    }

    suspend fun checkCourseIsCompleted(courseId: Int): CourseCompletedInfo {

        return CourseCompletedInfo(true)
    }

    // SHS made for Journey

    suspend fun saveJourneyV2Cache(response: JourneyResponse) {
        saveJourneyCache(JOURNEY_V2_CACHE_KEY, response)
    }

    suspend fun getJourneysV2(): JourneyResponse =
        getJourneyCache(JOURNEY_V2_CACHE_KEY)

    suspend fun saveJourneyFlowVersionCache(response: JourneyFlowVersionResponse) {
        saveJourneyCache(JOURNEY_FLOW_VERSION_CACHE_KEY, response)
    }

    suspend fun getJourneyFlowVersion(): JourneyFlowVersionResponse =
        getJourneyCache(JOURNEY_FLOW_VERSION_CACHE_KEY)

    suspend fun saveJourneyItemTypesCache(response: JourneyItemTypesResponse) {
        saveJourneyCache(JOURNEY_ITEM_TYPES_CACHE_KEY, response)
    }

    suspend fun getJourneyItemTypes(): JourneyItemTypesResponse =
        getJourneyCache(JOURNEY_ITEM_TYPES_CACHE_KEY)

    suspend fun saveJourneyWordsPracticeCache(
        itemId: Int,
        response: WordsPracticeDataResponse
    ) {
        saveJourneyCache(journeyWordsPracticeCacheKey(itemId), response)
    }

    suspend fun getJourneyWordsPracticeData(itemId: Int): WordsPracticeDataResponse =
        getJourneyCache(journeyWordsPracticeCacheKey(itemId))

    suspend fun saveJourneyWordsToLearnCache(
        itemId: Int,
        response: WordsToLearnDataResponse
    ) {
        saveJourneyCache(journeyWordsToLearnCacheKey(itemId), response)
    }

    suspend fun getJourneyWordsToLearn(itemId: Int): WordsToLearnDataResponse =
        getJourneyCache(journeyWordsToLearnCacheKey(itemId))

    suspend fun saveJourneyV3ItemProgress(request: JourneyItemProgressRequest?): OkResponse {
        val progress = requireNotNull(request) { "Journey item progress request is required" }
        val response = getJourneysV2()
        var itemFound = false
        val updatedResponse = response.copy(
            journeySections = response.journeySections.map { section ->
                section.copy(
                    units = section.units.map { unit ->
                        unit.copy(
                            items = unit.items.map { item ->
                                if (item.itemId == progress.itemId) {
                                    itemFound = true
                                    item.copy(state = "COMPLETED")
                                } else {
                                    item
                                }
                            }
                        )
                    }
                )
            }
        )
        check(itemFound) { "Journey item ${progress.itemId} is not present in the offline journey data" }
        saveJourneyV2Cache(updatedResponse)
        saveJourneyCache(journeyItemProgressCacheKey(progress.itemId), progress)
        return OkResponse(true)
    }

    suspend fun saveJourneyWordsState(
        itemId: Int,
        request: JourneyWordsProgressRequest?
    ): OkResponse {
        saveJourneyCache(journeyWordsStateCacheKey(itemId), request)
        val progress = request ?: return OkResponse(true)
        if (progress.type == JourneyWordsProgressRequest.TYPE_WORDS &&
            progress.action == JourneyWordsProgressRequest.ACTION_COMPLETED
        ) {
            val learnedWordIds = progress.words.orEmpty().toSet()
            val wordsToLearn = getJourneyWordsToLearn(itemId)
            saveJourneyWordsToLearnCache(
                itemId,
                wordsToLearn.copy(
                    data = wordsToLearn.data.filterNot { it.id in learnedWordIds },
                    unspeakableWordsCount =
                        (wordsToLearn.unspeakableWordsCount - learnedWordIds.size).coerceAtLeast(0)
                )
            )
        }
        return OkResponse(true)
    }

    suspend fun saveJourneyItemType(data: JourneyItemTypeData?): OkResponse {
        val itemType = requireNotNull(data) { "Journey item type is required" }
        val response = getJourneyItemTypes()
        val updatedData = response.data.map { savedType ->
            if (savedType.itemType == itemType.itemType) itemType else savedType
        }
        check(updatedData.any { it.itemType == itemType.itemType }) {
            "Journey item type '${itemType.itemType}' is not present in the offline journey settings"
        }
        saveJourneyItemTypesCache(response.copy(data = updatedData))
        return OkResponse(true)
    }

    suspend fun saveJourneyItemTypes(request: JourneySaveItemTypesRequest?): OkResponse {
        val saveRequest = requireNotNull(request) { "Journey item types request is required" }
        val response = getJourneyItemTypes()
        val disabledTypes = saveRequest.itemTypes.toSet()
        saveJourneyItemTypesCache(
            response.copy(
                data = response.data.map { itemType ->
                    itemType.copy(disabled = itemType.itemType in disabledTypes)
                }
            )
        )
        return OkResponse(true)
    }

    private suspend fun saveJourneyCache(cacheKey: String, data: Any?) {
        db.wordsDataDao().saveOfflineResponse(
            WordsOfflineResponseInfo(cacheKey = cacheKey, payload = gson.toJson(data))
        )
    }

    private suspend inline fun <reified T : Any> getJourneyCache(cacheKey: String): T {
        val cached = requireNotNull(db.wordsDataDao().getOfflineResponse(cacheKey)) {
            "Offline journey response '$cacheKey' has not been saved"
        }
        return requireNotNull(gson.fromJson(cached.payload, T::class.java)) {
            "Offline journey response '$cacheKey' is invalid"
        }
    }

    private fun journeyWordsPracticeCacheKey(itemId: Int) = "journey-words-practice:$itemId"
    private fun journeyWordsToLearnCacheKey(itemId: Int) = "journey-words-to-learn:$itemId"
    private fun journeyItemProgressCacheKey(itemId: Int) = "journey-item-progress:$itemId"
    private fun journeyWordsStateCacheKey(itemId: Int) = "journey-words-state:$itemId"

    private companion object {
        const val JOURNEY_V2_CACHE_KEY = "journey-v2"
        const val JOURNEY_FLOW_VERSION_CACHE_KEY = "journey-flow-version"
        const val JOURNEY_ITEM_TYPES_CACHE_KEY = "journey-item-types"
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

    suspend fun getJourneysV4(): JourneyResponseV4 {
        val sectionId = 35
        val journeyResponseInfo = dao.getJourneyResponseInfo(sectionId)
        val nextSection = dao.getJourneyNextSectionInfo(sectionId)
        val itemTypesDisablingAllowed = dao.getJourneySectionsDataInfoAllowed(sectionId)
        val currentSection = dao.getJourneySectionInfo(sectionId)
        val units = currentSection.units.map { unit ->
            val items = unit.items.map { item ->
                item.toJourneyUnitItemInfoModel()
            }
            unit.toJourneyUnitInfoModel(items)
        }
        val journeySectionsData = JourneySectionsData(
            currentSection = currentSection.toJourneySectionInfoModel(units),
            nextSection = nextSection.toJourneyNextSectionInfoModel(),
            itemTypesDisablingAllowed = itemTypesDisablingAllowed.itemTypesDisablingAllowed
        )
        return JourneyResponseV4(
            journeySections = journeySectionsData,
            inboxStatus = journeyResponseInfo.inboxStatus,
            hasRecentActivity = journeyResponseInfo.hasRecentActivity,
            streaksCount = journeyResponseInfo.streaksCount,
            streakActivated = journeyResponseInfo.streakActivated,
            congratulationNeeded = journeyResponseInfo.congratulationNeeded,
            unitsPassedCount = journeyResponseInfo.unitsPassedCount             // need to caculate after DB finished
        )
    }

    suspend fun getJourneysSections(): JourneySectionsResponse {
        val journeySections = dao.getJourneySectionsItemInfo()
        return JourneySectionsResponse(journeySections = journeySections.map { journeySection ->
            journeySection.toJourneySectionsItemInfoModel()
        })
    }
}