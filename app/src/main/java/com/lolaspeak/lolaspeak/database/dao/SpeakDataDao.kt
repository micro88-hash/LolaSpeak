package com.lolaspeak.lolaspeak.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import com.lolaspeak.lolaspeak.database.entity.chatpractice.ChatPhrase
import com.lolaspeak.lolaspeak.database.entity.chatpractice.ChatPhraseContent
import com.lolaspeak.lolaspeak.database.entity.chatpractice.ChatPhraseInfo
import com.lolaspeak.lolaspeak.database.entity.chatpractice.ChatPhraseProgress
import com.lolaspeak.lolaspeak.database.entity.chatpractice.FreeSpeakingChatDetails
import com.lolaspeak.lolaspeak.database.entity.chatpractice.FreeSpeakingChatMessage
import com.lolaspeak.lolaspeak.database.entity.chatpractice.FreeSpeakingItemChatMap
import com.lolaspeak.lolaspeak.database.entity.chatpractice.ReadingChatDetails
import com.lolaspeak.lolaspeak.database.entity.episodeinfo.AlignedTextItemInfo
import com.lolaspeak.lolaspeak.database.entity.episodeinfo.EpisodeDataInfo
import com.lolaspeak.lolaspeak.database.entity.episodeinfo.EpisodeDataInfoInfo
import com.lolaspeak.lolaspeak.database.entity.episodeinfo.EpisodeInfoData
import com.lolaspeak.lolaspeak.database.entity.episodeinfo.EpisodeInfoDataInfo
import com.lolaspeak.lolaspeak.database.entity.episodeinfo.EpisodeInfoProgress
import com.lolaspeak.lolaspeak.database.entity.episodeinfo.EpisodeInfoProgressInfo
import com.lolaspeak.lolaspeak.database.entity.episodeinfo.PhrasePackEpisodeMap
import com.lolaspeak.lolaspeak.database.entity.episodeinfo.SegmentDataInfoInfo
import com.lolaspeak.lolaspeak.database.entity.episodeinfo.SegmentPronunciationDataInfo
import com.lolaspeak.lolaspeak.database.entity.episodes.Benefits
import com.lolaspeak.lolaspeak.database.entity.episodes.CourseDataInfo
import com.lolaspeak.lolaspeak.database.entity.episodes.Courses
import com.lolaspeak.lolaspeak.database.entity.episodes.EpisodeInfo
import com.lolaspeak.lolaspeak.database.entity.episodes.EpisodePreview
import com.lolaspeak.lolaspeak.database.entity.episodes.EpisodeProgress
import com.lolaspeak.lolaspeak.database.entity.episodetips.TipAlignedTextItemInfo
import com.lolaspeak.lolaspeak.database.entity.episodetips.TipDataInfo
import com.lolaspeak.lolaspeak.database.entity.episodetips.TipDataInfoInfo
import com.lolaspeak.lolaspeak.database.entity.episodetips.TipSegmentDataInfoInfo
import com.lolaspeak.lolaspeak.database.entity.episodetips.TipSegmentPronunciationDataInfo
import com.lolaspeak.lolaspeak.database.entity.episodetips.TipsData
import com.lolaspeak.lolaspeak.database.entity.episodetips.TipsDataInfo
import com.lolaspeak.lolaspeak.database.entity.journey.JourneySectionInfo
import com.lolaspeak.lolaspeak.database.entity.journey.JourneySectionInfoInfo
import com.lolaspeak.lolaspeak.database.entity.journey.JourneyUnitInfoInfo
import com.lolaspeak.lolaspeak.database.entity.journey.JourneyUnitItemInfo
import com.lolaspeak.lolaspeak.database.entity.journey_v4.JourneyNextSectionInfo
import com.lolaspeak.lolaspeak.database.entity.journey_v4.JourneyResponseInfo
import com.lolaspeak.lolaspeak.database.entity.journey_v4.JourneySectionsDataInfoAllowed
import com.lolaspeak.lolaspeak.database.entity.journey_v4.JourneySectionsItemInfo
import com.lolaspeak.lolaspeak.database.entity.journey_v4.JourneySectionsItemInfoInfo
import com.lolaspeak.lolaspeak.database.entity.journey_v4.JourneySectionsItemInfoProgress
import com.lolaspeak.lolaspeak.database.entity.practice.SegmentProgressInfo
import com.lolaspeak.lolaspeak.database.entity.pronunciation.PronunciationPhrase
import com.lolaspeak.lolaspeak.database.entity.pronunciation.PronunciationPhraseInfo
import com.lolaspeak.lolaspeak.database.entity.pronunciation.PronunciationProgress
import com.lolaspeak.lolaspeak.database.entity.pronunciation.TranscriptionElementInfo
import com.lolaspeak.lolaspeak.database.entity.speak.FreeSpeakingCategory
import com.lolaspeak.lolaspeak.database.entity.speak.FreeSpeakingCategoryInfo
import com.lolaspeak.lolaspeak.database.entity.speak.FreeSpeakingItemInfo
import com.lolaspeak.lolaspeak.database.entity.speak.FreeSpeakingItemMap
import com.lolaspeak.lolaspeak.database.entity.speak.FreeSpeakingItemProgress
import com.lolaspeak.lolaspeak.database.entity.speak.FreeSpeakingItemWithProgress
import com.lolaspeak.lolaspeak.database.entity.speak.FreeSpeakingProgramSection
import com.lolaspeak.lolaspeak.database.entity.speak.FreeSpeakingProgramSectionInfo
import com.lolaspeak.lolaspeak.database.entity.speak.PhrasePackCategoryMap
import com.lolaspeak.lolaspeak.database.entity.speak.PhrasePackInfo
import com.lolaspeak.lolaspeak.database.entity.speak.PrivateFreeSpeakingTempAiTask
import com.lolaspeak.lolaspeak.database.entity.speak.ReadingChat
import com.lolaspeak.lolaspeak.database.entity.speak.ReadingChatPartner
import com.lolaspeak.lolaspeak.database.entity.speak.ReadingChatPartnerInfo
import com.lolaspeak.lolaspeak.database.entity.speak.ReadingChatProgress
import com.lolaspeak.lolaspeak.database.entity.speak.ReadingChatWithProgress
import com.lolaspeak.lolaspeak.database.entity.speak.SpeakPhrasesPacksCategory
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatDifficulty
import com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationPhrasesData
import java.security.InvalidParameterException

@Dao
interface SpeakDataDao {

    /**
     * main methods
     * */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveFreeSpeakingChat(entity: FreeSpeakingChatMessage)

    @Query("SELECT * FROM free_speaking_program_section_info")
    suspend fun getAllSectionInfo(): List<FreeSpeakingProgramSectionInfo>

    @Query("SELECT * FROM free_speaking_program_section_info WHERE id = :sectionId")
    suspend fun getSectionInfo(sectionId: Int): FreeSpeakingProgramSectionInfo?

    @Query(
        """
        SELECT i.*
        FROM free_speaking_item_info AS i
        INNER JOIN free_speaking_item_map AS m
            ON i.id = m.itemId
        WHERE m.sectionId = :sectionId
        ORDER BY m.sectionPos ASC
    """
    )
    suspend fun getSectionItems(sectionId: Int): List<FreeSpeakingItemInfo>

    @Transaction
    @Query(
        """
        SELECT i.*
        FROM free_speaking_item_info AS i
        INNER JOIN free_speaking_item_map AS m
            ON i.id = m.itemId
        WHERE m.sectionId = :sectionId
        ORDER BY m.sectionPos ASC
    """
    )
    suspend fun getSectionOrderedItems(sectionId: Int): List<FreeSpeakingItemWithProgress>

    @Transaction
    suspend fun getAllSections(): List<FreeSpeakingProgramSection> {
        return getAllSectionInfo().map { getSection(it.id) }
    }

    @Transaction
    suspend fun getSection(sectionId: Int): FreeSpeakingProgramSection {

        val sectionInfo = getSectionInfo(sectionId)
            ?: throw InvalidParameterException("section id is not available")
        val items = getSectionOrderedItems(sectionId)

        return FreeSpeakingProgramSection(sectionInfo, items)
    }

    @Query("SELECT * FROM free_speaking_item_info")
    suspend fun getAllFreeSpeakingItems(): List<FreeSpeakingItemInfo>

    @Query("SELECT * FROM free_speaking_item_info WHERE id=:itemId")
    suspend fun getFreeSpeakingItem(itemId: Int): FreeSpeakingItemInfo?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveFreeSpeakingProgress(progress: FreeSpeakingItemProgress)

    @Query("DELETE FROM free_speaking_item_chat_map WHERE itemId=:itemId")
    suspend fun deleteFreeSpeakingChatItem(itemId: Int): Int

    /** The task of an AI Speaking item's opening message (shown with the first AI message). */
    @Query("SELECT aiTask FROM private_free_speaking_item_ai_content WHERE itemId = :itemId ORDER BY msgPos LIMIT 1")
    suspend fun getFreeSpeakingOpeningTask(itemId: Int): String?

    @Query("SELECT * FROM free_speaking_item_chat_map WHERE itemId=:itemId")
    suspend fun getFreeSpeakingItemChatMap(itemId: Int): FreeSpeakingItemChatMap?

    @Insert
    suspend fun putFreeSpeakingItemChatMap(map: FreeSpeakingItemChatMap): Long

    @Transaction
    @Query("SELECT * FROM free_speaking_item_chat_map WHERE chatId = :chatId")
    suspend fun getFreeSpeakingChatDetails(chatId: Int): FreeSpeakingChatDetails?

    @Transaction
    suspend fun getAllCategories(): List<FreeSpeakingCategory> {
        return getAllCategoryInfo().map { getFreeSpeakingCategory(it.id) }
    }

    @Transaction
    suspend fun getFreeSpeakingCategory(categoryId: Int): FreeSpeakingCategory {
        val category = getCategoryInfo(categoryId)
            ?: throw IllegalArgumentException("invalid category id: $categoryId")
        val items = getItemsForCategory(categoryId)
        return FreeSpeakingCategory(info = category, items = items)
    }

    @Transaction
    @Query(
        """
        SELECT i.*
        FROM free_speaking_item_info AS i
        INNER JOIN free_speaking_item_map AS m
            ON i.id = m.itemId
        WHERE m.topicId = :categoryId
        ORDER BY m.topicPos ASC
    """
    )
    suspend fun getItemsForCategory(categoryId: Int): List<FreeSpeakingItemWithProgress>


    @Query("SELECT * FROM free_speaking_category_info ORDER BY position")
    suspend fun getAllCategoryInfo(): List<FreeSpeakingCategoryInfo>

    @Query("SELECT * FROM free_speaking_category_info WHERE id = :categoryId")
    suspend fun getCategoryInfo(categoryId: Int): FreeSpeakingCategoryInfo?

    @Insert
    suspend fun saveChatPhraseProgress(entity: ChatPhraseProgress): Long

    @Query("SELECT * FROM chat_phrase_info WHERE id = :phraseId AND chatDifficulty = :difficulty")
    suspend fun getChatPhraseInfo(phraseId: Int, difficulty: String): ChatPhraseInfo?

    @Query("UPDATE chat_phrase_info SET progressId = :progressId WHERE id = :phraseId AND chatDifficulty = :difficulty")
    suspend fun updateChatPhraseInfo(phraseId: Int, difficulty: String, progressId: Long)

    @Query("SELECT * FROM reading_chat_partner_info ORDER BY position")
    suspend fun getAllChatPartnerInfo(): List<ReadingChatPartnerInfo>

    @Query("SELECT * FROM reading_chat_partner_info WHERE id = :partnerId")
    suspend fun getChatPartnerInfo(partnerId: Int): ReadingChatPartnerInfo?

    @Transaction
    suspend fun getAllChatPartner(): List<ReadingChatPartner> {
        return getAllChatPartnerInfo().map { getChatPartner(it.id) }
    }

    @Transaction
    suspend fun getChatPartner(partnerId: Int): ReadingChatPartner {
        val partnerInfo = getChatPartnerInfo(partnerId)
            ?: throw InvalidParameterException("partner id is not available: $partnerId")
        val chats = getReadingChatOrderedPreview(partnerInfo)
        return ReadingChatPartner(
            partner = partnerInfo,
            chats = chats
        )
    }

    @Transaction
    @Query(
        """
        SELECT c.*
        FROM reading_chat AS c
        WHERE c.partnerId = :partnerId
        ORDER BY c.position ASC
    """
    )
    suspend fun getReadingChatOrdered(partnerId: Int): List<ReadingChat>

    suspend fun getReadingChatOrderedPreview(partner: ReadingChatPartnerInfo): List<ReadingChatWithProgress> {
        return getReadingChatOrdered(partner.id).map { chat ->
            val progressList = ChatDifficulty.entries.mapNotNull { difficulty ->
                val phrases = getChatPhrasesOrdered(chat.id, difficulty.name)
                val userPhrases = phrases.filter { it.info.isUserPhrase }
                val passedPhrase = userPhrases.filter { it.progress != null }
                val isGuidedSpeaking = difficulty == ChatDifficulty.GUIDED_SPEAKING
                val englishLevel =
                    if (isGuidedSpeaking) ChatDifficulty.INTERMEDIATE.name else difficulty.name
                var totalQuality = 0.0f
                passedPhrase.forEach { totalQuality += it.progress!!.quality }
                if (passedPhrase.isEmpty()) null
                else
                    ReadingChatProgress(
                        chatId = chat.id,
                        englishLevel = englishLevel,
                        isGuidedSpeaking = isGuidedSpeaking,
                        quality = totalQuality / passedPhrase.size,
                        completed = userPhrases.all { it.progress != null }
                    )
            }
            ReadingChatWithProgress(
                chat = chat,
                progress = progressList
            )
        }
    }

    @Transaction
    @Query(
        """
        SELECT *
        FROM reading_chat
        WHERE id = :chatId
        ORDER BY position ASC
    """
    )
    suspend fun getReadingChat(chatId: Int): ReadingChat?


    suspend fun deleteChat(chatId: Int, chatDifficulty: String) {
        val progressIds =
            getOrderedChatPhraseInfo(chatId, chatDifficulty).mapNotNull { it.progressId }
        // this should clear progressId also in info
        deleteProgress(progressIds)
    }

    @Query("DELETE FROM chat_phrase_progress WHERE id IN (:progressIds)")
    suspend fun deleteProgress(progressIds: List<Long>): Int

    @Transaction
    suspend fun getChatDetails(chatId: Int, difficulty: ChatDifficulty): ReadingChatDetails {
        val chat = getReadingChat(chatId)
            ?: throw InvalidParameterException("chat id is not available: $chatId")
        val partnerInfo = chat.partnerId?.let { getChatPartnerInfo(chat.partnerId) }
        val phrases = getChatPhrasesOrdered(chatId, difficulty.name)
        return ReadingChatDetails(
            chat = chat,
            partner = partnerInfo,
            difficulty = difficulty,
            phrases = phrases
        )
    }

    suspend fun getChatPhrasesOrdered(chatId: Int, chatDifficulty: String): List<ChatPhrase> {
        return getOrderedChatPhraseInfo(chatId, chatDifficulty).map { info ->
            ChatPhrase(
                info = info,
                content = getChatPhraseContent(info.id, chatDifficulty),
                progress = info.progressId?.let { getChatPhraseProgress(it) }
            )
        }
    }

    @Transaction
    @Query(
        """
        SELECT *
        FROM chat_phrase_info
        WHERE chatId = :chatId AND chatDifficulty = :chatDifficulty
        ORDER BY chatPhrasePos ASC
    """
    )
    suspend fun getOrderedChatPhraseInfo(chatId: Int, chatDifficulty: String): List<ChatPhraseInfo>

    @Transaction
    @Query("SELECT * FROM chat_phrase_content WHERE phraseId = :phraseId AND chatDifficulty = :chatDifficulty")
    suspend fun getChatPhraseContent(phraseId: Int, chatDifficulty: String): ChatPhraseContent

    @Transaction
    @Query("SELECT * FROM chat_phrase_progress WHERE id = :id")
    suspend fun getChatPhraseProgress(id: Long): ChatPhraseProgress

    /**
     * onetime method
     * */
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun saveFreeSpeakingProgramSectionInfo(entity: FreeSpeakingProgramSectionInfo)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun saveFreeSpeakingCategoryInfo(entity: FreeSpeakingCategoryInfo)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun saveFreeSpeakingItem(entity: FreeSpeakingItemInfo)

    @Query("SELECT * FROM free_speaking_item_map WHERE itemId=:itemId")
    suspend fun getFreeSpeakingItemMap(itemId: Int): FreeSpeakingItemMap?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveFreeSpeakingItemMap(entity: FreeSpeakingItemMap)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveFreeSpeakingTempAiTask(entity: PrivateFreeSpeakingTempAiTask)

    @Query("UPDATE free_speaking_item_info SET voiceType = :voiceType, maxUsersPhraseCount = :maxCount WHERE id = :id")
    suspend fun updateFreeSpeakingItemInfo(id: Int, maxCount: Int, voiceType: String)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun saveChatPartnerInfo(entity: ReadingChatPartnerInfo)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun saveChatPhrase(entity: ChatPhraseInfo)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun saveChatPhraseContent(entity: ChatPhraseContent)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun saveChatDetails(entity: ReadingChat)

    //SHS made for pronouncation
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun saveCategory(entity: SpeakPhrasesPacksCategory)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun savePackInfo(entity: PhrasePackInfo)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun saveCategoryMap(entity: PhrasePackCategoryMap)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun savePronunciationPhrase(entity: PronunciationPhraseInfo)

    /** phraseId is unique: a new attempt replaces the previous result of the same phrase. */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun savePronunciationProgress(entity: PronunciationProgress): Long

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun saveTranscriptionElements(entity: TranscriptionElementInfo)

    @Query("SELECT * FROM phrase_pack_info")
    suspend fun getAllPhrasePacks(): List<PhrasePackInfo>

    @Transaction
    @Query("SELECT * FROM pronunciation_phrase_info WHERE packId = :packId")
    suspend fun getPhrasesByPack(
        packId: Int
    ): List<PronunciationPhrase>

    @Transaction
    @Query("SELECT * FROM pronunciation_phrase_info WHERE packId IN (:packIds)")
    suspend fun getPhrasesByPack(
        packIds: List<Int>
    ): List<PronunciationPhrase>

    @Query("SELECT * FROM transcription_element")
    suspend fun getTranscriptionElement(): List<TranscriptionElementInfo>

    @Query("SELECT categoryId from phrase_pack_category_map WHERE packId=:packId ")
    suspend fun getSpeakPhraseCategoriesByPackId(packId: Int): List<Int>

    @Query("SELECT * from speak_phrases_packs_category")
    suspend fun getSpeakPhraseCategories(): List<SpeakPhrasesPacksCategory>


    //SHS made for episodes
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun saveCourse(entity: Courses)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun saveEpisodeInfo(entity: EpisodeInfo)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun saveCourseDataInfo(entity: CourseDataInfo)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun saveEpisodeProgress(entity: EpisodeProgress)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun saveEpisodeInfoDataInfo(entity: EpisodeInfoDataInfo)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun saveEpisodeInfoProgressInfo(entity: EpisodeInfoProgressInfo)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun saveSegmentProgressInfo(entity: SegmentProgressInfo)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun saveEpisodePhraseMap(entity: PhrasePackEpisodeMap)


    @Query("UPDATE segment_progress_info SET file = :file, recognizedText = :recognizedText, quality = :quality WHERE segmentId = :segmentId")
    suspend fun updateSegmentProgressInfo(
        segmentId: Int,
        file: String?,
        recognizedText: String,
        quality: Float
    ): Int

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun saveEpisodeDataInfoInfo(entity: EpisodeDataInfoInfo)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun saveSegmentDataInfoInfo(entity: SegmentDataInfoInfo)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun saveAlignedTextItemInfo(entity: AlignedTextItemInfo)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun saveSegmentPronunciationDataInfo(entity: SegmentPronunciationDataInfo)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun saveEpisodeTipsDataInfo(entity: TipsDataInfo)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun saveTipDataInfoInfo(entity: TipDataInfoInfo)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun saveTipSegmentDataInfoInfo(entity: TipSegmentDataInfoInfo)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun saveTipAlignedTextItemInfo(entity: TipAlignedTextItemInfo)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun saveTipSegmentPronunciationDataInfo(entity: TipSegmentPronunciationDataInfo)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun saveBenefits(entity: Benefits)

    @Query("SELECT * from courses")
    suspend fun getAllCourses(): List<Courses>

    @Query("SELECT * from course_data_info WHERE courseId=:courseId")
    suspend fun getCourseById(courseId: Int): CourseDataInfo

    @Query("SELECT * from benefits WHERE courseId=:courseId")
    suspend fun getBenifits(courseId: Int): List<Benefits>

    @Query("SELECT * from episode_info_progress_info WHERE episodeId=:episodeId")
    suspend fun getEpisodeInfoProgressById(episodeId: Int): EpisodeInfoProgress

    @Query("SELECT * from episode_info_progress_info WHERE episodeId=:episodeId")
    suspend fun getEpisodeInfoProgressInfoById(episodeId: Int): EpisodeInfoProgressInfo


    @Query("UPDATE episode_info_progress_info SET pronunciationQuality = :pronunciationQuality, tipsPassed = :tipsPassed, trainingQuality = :trainingQuality, oscarQuality = :oscarQuality, journeyUnitId = :journeyUnitId WHERE episodeId = :episodeId")
    suspend fun updateEpisodeInfoProgress(
        episodeId: Int,
        pronunciationQuality: Float?,
        tipsPassed: Int?,
        trainingQuality: Float?,
        oscarQuality: Float?,
        journeyUnitId: Int?
    ): Int

    @Transaction
    @Query("SELECT * from episode_info WHERE courseId=:courseId")
    suspend fun getEpisodePreviews(courseId: Int): List<EpisodePreview>

    @Transaction
    @Query("SELECT * FROM episode_info_data_info WHERE episodeId = :episodeId")
    suspend fun getEpisodeInfoData(episodeId: Int): EpisodeInfoData?


    @Transaction
    @Query("SELECT * FROM episode_data_info_info WHERE episodeId = :episodeId")
    suspend fun getEpisodeDataInfo(episodeId: Int): EpisodeDataInfo?

    @Transaction
    @Query("SELECT * FROM tips_data_info WHERE episodeId = :episodeId")
    suspend fun getEpisodeTips(episodeId: Int): List<TipsDataInfo>

    @Transaction
    @Query("SELECT * FROM tip_data_info_info WHERE tipId = :tipId")
    suspend fun getTipDataInfo(tipId: Int): TipDataInfo

    @Query("SELECT packId FROM phrase_pack_episode_map WHERE episodeId = :episodeId")
    suspend fun getPhraseIdsByEpisodeId(episodeId: Int): List<Int>

    @Query("UPDATE tip_data_info_info SET completed = :completed WHERE tipId = :tipId")
    suspend fun saveTipProgress(tipId: Int, completed: Boolean): Int

//    @Query("SELECT * from episode_info WHERE id=:episodeId")
//    suspend fun getEpisodePreviews(episodeId: Int): List<EpisodePreview>

    // SHS made Journey

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun saveJourneySectionsItemInfoInfo(entity: JourneySectionsItemInfoInfo)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun saveJourneySectionsItemInfoProgress(entity: JourneySectionsItemInfoProgress)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun saveJourneyResponseInfo(entity: JourneyResponseInfo)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun saveJourneySectionInfoInfo(entity: JourneySectionInfoInfo)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun saveJourneyUnitInfoInfo(entity: JourneyUnitInfoInfo)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun saveJourneyUnitItemInfo(entity: JourneyUnitItemInfo)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun saveJourneyNextSectionInfo(entity: JourneyNextSectionInfo)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun saveJourneySectionsDataInfoAllowed(entity: JourneySectionsDataInfoAllowed)

    @Query("SELECT * FROM journey_response_info WHERE id = :sectionId")
    suspend fun getJourneyResponseInfo(sectionId: Int): JourneyResponseInfo?

    @Query("SELECT * FROM journey_next_section_info WHERE sectionId = :sectionId")
    suspend fun getJourneyNextSectionInfo(sectionId: Int): JourneyNextSectionInfo?

    @Query("SELECT * FROM journey_sections_data_info_allowed WHERE id = :sectionId")
    suspend fun getJourneySectionsDataInfoAllowed(sectionId: Int): JourneySectionsDataInfoAllowed?

    // --- local journey engine (v6)
    @Query("SELECT * FROM journey_section_info_info ORDER BY position, id")
    suspend fun getJourneySectionInfos(): List<JourneySectionInfoInfo>

    /** The journey of one English level (v12). */
    @Query("SELECT * FROM journey_section_info_info WHERE englishLevel = :level ORDER BY position, id")
    suspend fun getJourneySectionInfos(level: String): List<JourneySectionInfoInfo>

    @Query("SELECT * FROM journey_unit_info_info WHERE sectionId = :sectionId ORDER BY position, id")
    suspend fun getJourneyUnits(sectionId: Int): List<JourneyUnitInfoInfo>

    @Query("SELECT * FROM journey_unit_info_info WHERE id = :unitId")
    suspend fun getJourneyUnit(unitId: Int): JourneyUnitInfoInfo?

    @Query(
        """
        SELECT i.* FROM journey_unit_item_info AS i
        JOIN journey_unit_info_info AS u ON u.id = i.unitId
        WHERE u.sectionId = :sectionId
        """
    )
    suspend fun getJourneyItemsForSection(sectionId: Int): List<JourneyUnitItemInfo>

    @Query("SELECT * FROM journey_unit_item_info WHERE itemId = :itemId")
    suspend fun getJourneyUnitItem(itemId: Int): JourneyUnitItemInfo?

    @Query("SELECT * FROM free_speaking_item_progress WHERE itemId = :chatRoomId")
    suspend fun getFreeSpeakingProgress(chatRoomId: Int): FreeSpeakingItemProgress?

    @Query("UPDATE journey_unit_item_info SET state = :state WHERE itemId = :itemId")
    suspend fun updateJourneyItemState(itemId: Int, state: String): Int

    @Query("UPDATE journey_unit_item_info SET started = :started WHERE itemId = :itemId")
    suspend fun updateJourneyItemStarted(itemId: Int, started: Boolean): Int

    @Query("UPDATE journey_unit_info_info SET completed = :completed WHERE id = :unitId")
    suspend fun updateJourneyUnitCompleted(unitId: Int, completed: Boolean): Int

    @Query("SELECT COUNT(*) FROM journey_unit_info_info WHERE completed = 1")
    suspend fun countCompletedJourneyUnits(): Int

    @Query("SELECT * FROM journey_unit_info_info ORDER BY sectionId, position, id")
    suspend fun getAllJourneyUnits(): List<JourneyUnitInfoInfo>

    @Query("SELECT * FROM journey_unit_item_info")
    suspend fun getAllJourneyItems(): List<JourneyUnitItemInfo>

    @Query("SELECT * FROM journey_unit_item_info WHERE unitId = :unitId")
    suspend fun getJourneyItemsForUnit(unitId: Int): List<JourneyUnitItemInfo>

    @Query("SELECT * FROM journey_sections_item_info_info")
    suspend fun getJourneySectionDescriptions(): List<JourneySectionsItemInfoInfo>

    @Query("SELECT DISTINCT type FROM journey_unit_item_info ORDER BY type")
    suspend fun getJourneyItemTypeNames(): List<String>

    @Query("UPDATE journey_sections_item_info_progress SET total = :total, completed = :completed, isCompleted = :isCompleted WHERE id = :sectionId")
    suspend fun updateJourneySectionProgress(sectionId: Int, total: Int, completed: Int, isCompleted: Boolean): Int

    @Transaction
    @Query("SELECT * FROM journey_section_info_info WHERE id = :sectionId")
    suspend fun getJourneySectionInfo(sectionId: Int): JourneySectionInfo

    @Transaction
    @Query("SELECT * FROM journey_sections_item_info_info")
    suspend fun getJourneySectionsItemInfo(): List<JourneySectionsItemInfo>

    // --- local episode progress engine

    @Query("SELECT * FROM episode_info_progress_info WHERE episodeId = :episodeId")
    suspend fun findEpisodeInfoProgressInfo(episodeId: Int): EpisodeInfoProgressInfo?

    /** episodeId is unique, so this inserts the first progress or replaces the existing one. */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertEpisodeInfoProgressInfo(entity: EpisodeInfoProgressInfo)

    @Query("DELETE FROM segment_progress_info WHERE episodeInfoProgressId = :episodeId AND segmentId IN (:segmentIds)")
    suspend fun deleteSegmentProgress(episodeId: Int, segmentIds: List<Int>)

    @Query("SELECT episodeId FROM tips_data_info WHERE id = :tipId")
    suspend fun findEpisodeIdForTip(tipId: Int): Int?

    @Query(
        """
        SELECT COUNT(DISTINCT i.tipId) FROM tip_data_info_info AS i
        JOIN tips_data_info AS t ON t.id = i.tipId
        WHERE t.episodeId = :episodeId AND i.completed = 1
        """
    )
    suspend fun countPassedTips(episodeId: Int): Int

    @Query("SELECT courseId FROM episode_info WHERE id = :episodeId")
    suspend fun findCourseIdForEpisode(episodeId: Int): Int?

    /** The episode picture (a bundled `file:///android_asset/media/episode_info/...` URI in the offline DB). */
    @Query("SELECT cover FROM episode_info WHERE id = :episodeId")
    suspend fun findEpisodeCover(episodeId: Int): String?

    @Query("SELECT COUNT(*) FROM episode_info WHERE courseId = :courseId")
    suspend fun countCourseEpisodes(courseId: Int): Int

    /** Episodes of the course whose Oscar (final speaking) step is done. */
    @Query(
        """
        SELECT COUNT(*) FROM episode_info_progress_info AS p
        JOIN episode_info AS e ON e.id = p.episodeId
        WHERE e.courseId = :courseId AND p.oscarQuality > 0
        """
    )
    suspend fun countCourseEpisodesWithOscar(courseId: Int): Int

    @Query("UPDATE episode_data_info_info SET lastOscarQuality = :quality WHERE episodeId = :episodeId")
    suspend fun updateLastOscarQuality(episodeId: Int, quality: Float)

    @Query(
        """
        UPDATE episode_data_info_info SET courseEpisodesOscarFinishedCount = :finished
        WHERE episodeId IN (SELECT id FROM episode_info WHERE courseId = :courseId)
        """
    )
    suspend fun updateCourseOscarFinishedCount(courseId: Int, finished: Int)
}
