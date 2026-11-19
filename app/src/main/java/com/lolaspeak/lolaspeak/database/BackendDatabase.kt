package com.lolaspeak.lolaspeak.database

import android.content.Context
import android.util.Log
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import com.lolaspeak.lolaspeak.database.dao.GrammarDataDao
import com.lolaspeak.lolaspeak.database.dao.SpeakDataDao
import com.lolaspeak.lolaspeak.database.dao.WordsDataDao
import com.lolaspeak.lolaspeak.database.entity.chatpractice.ChatPhraseContent
import com.lolaspeak.lolaspeak.database.entity.chatpractice.ChatPhraseInfo
import com.lolaspeak.lolaspeak.database.entity.chatpractice.ChatPhraseProgress
import com.lolaspeak.lolaspeak.database.entity.chatpractice.FreeSpeakingChatMessage
import com.lolaspeak.lolaspeak.database.entity.chatpractice.FreeSpeakingItemChatMap
import com.lolaspeak.lolaspeak.database.entity.episodeinfo.AlignedTextItemInfo
import com.lolaspeak.lolaspeak.database.entity.episodeinfo.EpisodeDataInfoInfo
import com.lolaspeak.lolaspeak.database.entity.episodeinfo.EpisodeInfoDataInfo
import com.lolaspeak.lolaspeak.database.entity.episodeinfo.EpisodeInfoProgressInfo
import com.lolaspeak.lolaspeak.database.entity.episodeinfo.PhrasePackEpisodeMap
import com.lolaspeak.lolaspeak.database.entity.episodeinfo.SegmentDataInfoInfo
import com.lolaspeak.lolaspeak.database.entity.episodeinfo.SegmentPronunciationDataInfo
import com.lolaspeak.lolaspeak.database.entity.episodes.Benefits
import com.lolaspeak.lolaspeak.database.entity.episodes.CourseDataInfo
import com.lolaspeak.lolaspeak.database.entity.episodes.Courses
import com.lolaspeak.lolaspeak.database.entity.episodes.EpisodeInfo
import com.lolaspeak.lolaspeak.database.entity.episodes.EpisodeProgress
import com.lolaspeak.lolaspeak.database.entity.episodetips.TipAlignedTextItemInfo
import com.lolaspeak.lolaspeak.database.entity.grammar.GrammarCefrLevel
import com.lolaspeak.lolaspeak.database.entity.grammar.GrammarHistory
import com.lolaspeak.lolaspeak.database.entity.grammar.GrammarProgram
import com.lolaspeak.lolaspeak.database.entity.grammar.GrammarProgramPractice
import com.lolaspeak.lolaspeak.database.entity.grammar.GrammarSpeaking
import com.lolaspeak.lolaspeak.database.entity.grammar.GrammarSpeakingPhraseContent
import com.lolaspeak.lolaspeak.database.entity.grammar.GrammarSpeakingPhraseInfo
import com.lolaspeak.lolaspeak.database.entity.grammar.GrammarSpeakingPhraseProgress
import com.lolaspeak.lolaspeak.database.entity.grammar.GrammarTheory
import com.lolaspeak.lolaspeak.database.entity.grammar.GrammarTheoryProgress
import com.lolaspeak.lolaspeak.database.entity.grammar.GrammarTopic
import com.lolaspeak.lolaspeak.database.entity.grammar.GrammarTopicExerciseItem
import com.lolaspeak.lolaspeak.database.entity.grammar.GrammarTopicExerciseItemData
import com.lolaspeak.lolaspeak.database.entity.grammar.GrammarTopicProgress
import com.lolaspeak.lolaspeak.database.entity.practice.SegmentProgressInfo
import com.lolaspeak.lolaspeak.database.entity.pronunciation.PronunciationPhraseInfo
import com.lolaspeak.lolaspeak.database.entity.pronunciation.PronunciationProgress
import com.lolaspeak.lolaspeak.database.entity.pronunciation.TranscriptionElementInfo
import com.lolaspeak.lolaspeak.database.entity.speak.FreeSpeakingCategoryInfo
import com.lolaspeak.lolaspeak.database.entity.speak.FreeSpeakingItemInfo
import com.lolaspeak.lolaspeak.database.entity.speak.FreeSpeakingItemMap
import com.lolaspeak.lolaspeak.database.entity.speak.FreeSpeakingItemProgress
import com.lolaspeak.lolaspeak.database.entity.speak.FreeSpeakingProgramSectionInfo
import com.lolaspeak.lolaspeak.database.entity.speak.PhrasePackCategoryMap
import com.lolaspeak.lolaspeak.database.entity.speak.PhrasePackInfo
import com.lolaspeak.lolaspeak.database.entity.speak.PrivateFreeSpeakingTempAiTask
import com.lolaspeak.lolaspeak.database.entity.speak.ReadingChat
import com.lolaspeak.lolaspeak.database.entity.speak.ReadingChatPartnerInfo
import com.lolaspeak.lolaspeak.database.entity.speak.ReadingChatProgress
import com.lolaspeak.lolaspeak.database.entity.speak.SpeakPhrasesPacksCategory
import com.lolaspeak.lolaspeak.database.entity.episodetips.TipDataInfoInfo
import com.lolaspeak.lolaspeak.database.entity.episodetips.TipSegmentDataInfoInfo
import com.lolaspeak.lolaspeak.database.entity.episodetips.TipSegmentPronunciationDataInfo
import com.lolaspeak.lolaspeak.database.entity.episodetips.TipsDataInfo
import com.lolaspeak.lolaspeak.database.entity.journey.JourneySectionInfoInfo
import com.lolaspeak.lolaspeak.database.entity.journey.JourneyUnitInfoInfo
import com.lolaspeak.lolaspeak.database.entity.journey.JourneyUnitItemInfo
import com.lolaspeak.lolaspeak.database.entity.journey_v4.JourneyNextSectionInfo
import com.lolaspeak.lolaspeak.database.entity.journey_v4.JourneyResponseInfo
import com.lolaspeak.lolaspeak.database.entity.journey_v4.JourneySectionsDataInfoAllowed
import com.lolaspeak.lolaspeak.database.entity.journey_v4.JourneySectionsItemInfoInfo
import com.lolaspeak.lolaspeak.database.entity.journey_v4.JourneySectionsItemInfoProgress
import com.lolaspeak.lolaspeak.database.entity.words.main.WordsAchievementInfo
import com.lolaspeak.lolaspeak.database.entity.words.main.WordsBuildInPackInfo
import com.lolaspeak.lolaspeak.database.entity.words.main.WordsBuildInPackInfoInfo
import com.lolaspeak.lolaspeak.database.entity.words.main.WordsBuildInPackProgressInfo
import com.lolaspeak.lolaspeak.database.entity.words.main.WordsCategoryInfo
import com.lolaspeak.lolaspeak.database.entity.words.main.WordsDataResponseInfo
import com.lolaspeak.lolaspeak.database.entity.words.main.WordsFavoritesPackProgressInfo
import com.lolaspeak.lolaspeak.database.entity.words.WordsOfflineResponseInfo
import com.lolaspeak.lolaspeak.database.entity.words.WordsSelectedWordInfo
import com.lolaspeak.lolaspeak.database.entity.words.main.WordsOffsetInfo
import com.lolaspeak.lolaspeak.database.entity.words.main.WordsUserPackInfoInfo
import com.lolaspeak.lolaspeak.database.entity.words.main.WordsUserPackProgressInfo
import com.lolaspeak.lolaspeak.database.entity.words.packs.SentenceItemData
import com.lolaspeak.lolaspeak.database.entity.words.packs.WordItemData
import com.lolaspeak.lolaspeak.database.entity.words.packs.WordsBuiltInPackItemInfo
import com.lolaspeak.lolaspeak.database.entity.words.packs.WordsBuiltInPackResponseInfo
import com.lolaspeak.lolaspeak.database.entity.words.packs.WordsCompletedPackResponseInfoInfo
import com.lolaspeak.lolaspeak.database.entity.words.packs.WordsInProgressPackResponseInfoInfo
import com.lolaspeak.lolaspeak.database.entity.words.packs.WordsPackItemMap
import com.lolaspeak.lolaspeak.database.entity.words.packs.WordsProgressPackItemInfo
import com.lolaspeak.lolaspeak.database.entity.words.practice.WordsPracticeDataResponseInfoInfo
import com.lolaspeak.lolaspeak.networking.model.words.main.WordsAchievement
import java.io.File

@Database(
    entities = [
        GrammarCefrLevel::class, GrammarHistory::class, GrammarProgram::class,
        GrammarProgramPractice::class,
        GrammarSpeaking::class, GrammarSpeakingPhraseInfo::class,
        GrammarSpeakingPhraseProgress::class, GrammarSpeakingPhraseContent::class,
        GrammarTheory::class, GrammarTheoryProgress::class,
        GrammarTopic::class, GrammarTopicExerciseItem::class,
        GrammarTopicExerciseItemData::class, GrammarTopicProgress::class,
        FreeSpeakingProgramSectionInfo::class, FreeSpeakingChatMessage::class,
        FreeSpeakingItemChatMap::class, FreeSpeakingItemProgress::class,
        FreeSpeakingCategoryInfo::class, FreeSpeakingItemInfo::class,
        FreeSpeakingItemMap::class, ReadingChatPartnerInfo::class,
        ReadingChat::class, ChatPhraseContent::class,
        ChatPhraseInfo::class, ChatPhraseProgress::class,
        ReadingChatProgress::class, PrivateFreeSpeakingTempAiTask::class,
        SpeakPhrasesPacksCategory::class, PhrasePackInfo::class,
        PhrasePackCategoryMap::class, PronunciationPhraseInfo::class,
        PronunciationProgress::class, TranscriptionElementInfo::class,
        EpisodeInfo::class, EpisodeProgress::class, Benefits::class, CourseDataInfo::class, Courses::class,
        EpisodeInfoDataInfo::class, EpisodeInfoProgressInfo::class, SegmentProgressInfo::class,
        EpisodeDataInfoInfo::class, SegmentPronunciationDataInfo::class, SegmentDataInfoInfo::class, AlignedTextItemInfo::class, PhrasePackEpisodeMap::class,
        TipDataInfoInfo::class, TipsDataInfo::class, TipSegmentDataInfoInfo::class, TipSegmentPronunciationDataInfo::class, TipAlignedTextItemInfo::class,
        JourneySectionsItemInfoInfo::class, JourneySectionsItemInfoProgress::class, JourneyResponseInfo::class, JourneySectionInfoInfo::class, JourneyUnitInfoInfo::class, JourneyUnitItemInfo::class, JourneyNextSectionInfo::class, JourneySectionsDataInfoAllowed::class,
        WordsDataResponseInfo::class, WordsOffsetInfo::class, WordsCategoryInfo::class, WordsAchievementInfo::class, WordsUserPackInfoInfo::class, WordsUserPackProgressInfo::class, WordsBuildInPackProgressInfo::class, WordsBuildInPackInfoInfo::class,
        WordsFavoritesPackProgressInfo::class,
        WordsOfflineResponseInfo::class, WordsSelectedWordInfo::class,
        WordsInProgressPackResponseInfoInfo::class,  WordsProgressPackItemInfo::class ,
        SentenceItemData::class, WordItemData::class, WordsPracticeDataResponseInfoInfo::class, WordsCompletedPackResponseInfoInfo::class,
        WordsPackItemMap::class, WordsBuiltInPackResponseInfo::class, WordsBuiltInPackItemInfo::class
    ],
    version = 5,
    exportSchema = false,
)
@TypeConverters(EnumConverters::class, DateConverter::class, GrammarConverter::class)
abstract class BackendDatabase : RoomDatabase() {

    abstract fun grammarDataDao(): GrammarDataDao
    abstract fun speakDataDao(): SpeakDataDao
    abstract fun wordsDataDao(): WordsDataDao

    companion object {
        private const val DATABASE_NAME = "backend.db"
        private const val DATABASE_DIR = "database"

        @Volatile
        private var instance: BackendDatabase? = null

        fun getInstance(context: Context): BackendDatabase {
            return instance ?: synchronized(this) {
                instance ?: buildDatabase(context).also { instance = it }
            }
        }

        fun getDatabaseFile(context: Context): File {
            //val databaseDir = context.getDir(DATABASE_DIR, Context.MODE_PRIVATE)
            val databaseDir = context.getExternalFilesDir(DATABASE_DIR)
            return File(databaseDir, DATABASE_NAME)
        }

        private fun buildDatabase(context: Context): BackendDatabase {
            val databaseFile = getDatabaseFile(context.applicationContext)
            Log.d("BackendDatabase", "db path: ${databaseFile.absolutePath}")
            return Room.databaseBuilder(
                context.applicationContext,
                BackendDatabase::class.java,
                databaseFile.absolutePath,
            ).createFromAsset("database/backend_new_created.db").addMigrations(
                MIGRATION_1_2,
                MIGRATION_2_3,
                MIGRATION_3_4,
                MIGRATION_4_5
            ).build()
        }

        private val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(database: SupportSQLiteDatabase) {
                database.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS `words_favorites_pack_progress_info` (
                        `wordsPackId` INTEGER NOT NULL,
                        `total` INTEGER NOT NULL,
                        `completed` INTEGER NOT NULL,
                        `inProgress` INTEGER NOT NULL,
                        PRIMARY KEY(`wordsPackId`)
                    )
                    """.trimIndent()
                )
            }
        }

        private val MIGRATION_2_3 = object : Migration(2, 3) {
            override fun migrate(database: SupportSQLiteDatabase) {
                database.execSQL(
                    "ALTER TABLE `words_built_in_pack_response_info` " +
                        "ADD COLUMN `packId` INTEGER NOT NULL DEFAULT 0"
                )
            }
        }

        private val MIGRATION_3_4 = object : Migration(3, 4) {
            override fun migrate(database: SupportSQLiteDatabase) {
                database.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS `words_offline_response_info` (
                        `cacheKey` TEXT NOT NULL,
                        `payload` TEXT NOT NULL,
                        PRIMARY KEY(`cacheKey`)
                    )
                    """.trimIndent()
                )
                database.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS `words_selected_word_info` (
                        `wordId` INTEGER NOT NULL,
                        `skipped` INTEGER NOT NULL,
                        `consumed` INTEGER NOT NULL,
                        PRIMARY KEY(`wordId`)
                    )
                    """.trimIndent()
                )
            }
        }

        private val MIGRATION_4_5 = object : Migration(4, 5) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("DROP INDEX IF EXISTS `index_free_speaking_item_map_sectionId`")
                db.execSQL("DROP INDEX IF EXISTS `index_free_speaking_item_map_topicId`")
                db.execSQL("DROP INDEX IF EXISTS `index_chat_phrase_info_chatId`")

                db.execSQL(
                    """
                    ALTER TABLE `words_build_in_pack_progress_info`
                    RENAME TO `words_build_in_pack_progress_info_legacy`
                    """.trimIndent()
                )
                db.execSQL(
                    """
                    CREATE TABLE `words_build_in_pack_progress_info` (
                        `wordsBuildInPackInfoId` INTEGER NOT NULL,
                        `total` INTEGER NOT NULL,
                        `completed` INTEGER NOT NULL,
                        `inProgress` INTEGER NOT NULL,
                        PRIMARY KEY(`wordsBuildInPackInfoId`)
                    )
                    """.trimIndent()
                )
                db.execSQL(
                    """
                    INSERT INTO `words_build_in_pack_progress_info`
                    (`wordsBuildInPackInfoId`, `total`, `completed`, `inProgress`)
                    SELECT `wordsBuildInPackInfoId`, `total`, `completed`, `inProgress`
                    FROM `words_build_in_pack_progress_info_legacy`
                    WHERE `id` IN (
                        SELECT MAX(`id`)
                        FROM `words_build_in_pack_progress_info_legacy`
                        GROUP BY `wordsBuildInPackInfoId`
                    )
                    """.trimIndent()
                )
                db.execSQL("DROP TABLE `words_build_in_pack_progress_info_legacy`")

                db.execSQL(
                    """
                    ALTER TABLE `words_pack_progress_info`
                    RENAME TO `words_pack_progress_info_legacy`
                    """.trimIndent()
                )
                db.execSQL(
                    """
                    CREATE TABLE `words_pack_progress_info` (
                        `wordsUserPackInfoId` INTEGER NOT NULL,
                        `total` INTEGER NOT NULL,
                        `completed` INTEGER NOT NULL,
                        `inProgress` INTEGER NOT NULL,
                        PRIMARY KEY(`wordsUserPackInfoId`)
                    )
                    """.trimIndent()
                )
                db.execSQL(
                    """
                    INSERT INTO `words_pack_progress_info`
                    (`wordsUserPackInfoId`, `total`, `completed`, `inProgress`)
                    SELECT `wordsUserPackInfoId`, `total`, `completed`, `inProgress`
                    FROM `words_pack_progress_info_legacy`
                    WHERE `id` IN (
                        SELECT MAX(`id`)
                        FROM `words_pack_progress_info_legacy`
                        GROUP BY `wordsUserPackInfoId`
                    )
                    """.trimIndent()
                )
                db.execSQL("DROP TABLE `words_pack_progress_info_legacy`")

                listOf(
                    "CREATE INDEX IF NOT EXISTS `index_grammar_program_cefrLevel` ON `grammar_program` (`cefrLevel`)",
                    "CREATE INDEX IF NOT EXISTS `index_grammar_topic_exercise_item_topicId` ON `grammar_topic_exercise_item` (`topicId`)",
                    "CREATE INDEX IF NOT EXISTS `index_grammar_sp_info_speakingId` ON `grammar_sp_info` (`speakingId`)",
                    "CREATE INDEX IF NOT EXISTS `index_free_speaking_item_map_sectionId_sectionPos` ON `free_speaking_item_map` (`sectionId`, `sectionPos`)",
                    "CREATE INDEX IF NOT EXISTS `index_free_speaking_item_map_topicId_topicPos` ON `free_speaking_item_map` (`topicId`, `topicPos`)",
                    "CREATE INDEX IF NOT EXISTS `index_free_speaking_category_info_position` ON `free_speaking_category_info` (`position`)",
                    "CREATE INDEX IF NOT EXISTS `index_reading_chat_partnerId_position` ON `reading_chat` (`partnerId`, `position`)",
                    "CREATE INDEX IF NOT EXISTS `index_reading_chat_partner_info_position` ON `reading_chat_partner_info` (`position`)",
                    "CREATE INDEX IF NOT EXISTS `index_chat_phrase_info_chatId_chatDifficulty_chatPhrasePos` ON `chat_phrase_info` (`chatId`, `chatDifficulty`, `chatPhrasePos`)",
                    "CREATE INDEX IF NOT EXISTS `index_benefits_courseId` ON `benefits` (`courseId`)",
                    "CREATE INDEX IF NOT EXISTS `index_course_data_info_courseId` ON `course_data_info` (`courseId`)",
                    "CREATE INDEX IF NOT EXISTS `index_episode_info_courseId` ON `episode_info` (`courseId`)",
                    "CREATE INDEX IF NOT EXISTS `index_episode_data_info_info_episodeId` ON `episode_data_info_info` (`episodeId`)",
                    "CREATE INDEX IF NOT EXISTS `index_tips_data_info_episodeId` ON `tips_data_info` (`episodeId`)",
                    "CREATE INDEX IF NOT EXISTS `index_tip_data_info_info_tipId` ON `tip_data_info_info` (`tipId`)",
                    "CREATE INDEX IF NOT EXISTS `index_tip_segment_data_info_info_tipId` ON `tip_segment_data_info_info` (`tipId`)",
                    "CREATE INDEX IF NOT EXISTS `index_phrase_pack_episode_map_episodeId` ON `phrase_pack_episode_map` (`episodeId`)",
                    "CREATE INDEX IF NOT EXISTS `index_pronunciation_phrase_info_packId_position` ON `pronunciation_phrase_info` (`packId`, `position`)",
                    "CREATE INDEX IF NOT EXISTS `index_journey_unit_info_info_sectionId` ON `journey_unit_info_info` (`sectionId`)",
                    "CREATE INDEX IF NOT EXISTS `index_journey_unit_item_info_unitId` ON `journey_unit_item_info` (`unitId`)",
                    "CREATE INDEX IF NOT EXISTS `index_journey_sections_item_info_info_sectionId_position` ON `journey_sections_item_info_info` (`sectionId`, `position`)",
                    "CREATE INDEX IF NOT EXISTS `index_words_build_in_pack_info_info_wordsCategoryInfoId` ON `words_build_in_pack_info_info` (`wordsCategoryInfoId`)",
                    "CREATE INDEX IF NOT EXISTS `index_words_built_in_pack_item_info_packId_position` ON `words_built_in_pack_item_info` (`packId`, `position`)",
                    "CREATE INDEX IF NOT EXISTS `index_words_built_in_pack_response_info_packId_id` ON `words_built_in_pack_response_info` (`packId`, `id`)",
                    "CREATE INDEX IF NOT EXISTS `index_words_pack_item_map_packId_wordId` ON `words_pack_item_map` (`packId`, `wordId`)",
                    "CREATE INDEX IF NOT EXISTS `index_words_progress_pack_item_info_progressPackId` ON `words_progress_pack_item_info` (`progressPackId`)",
                    "CREATE INDEX IF NOT EXISTS `index_words_selected_word_info_consumed` ON `words_selected_word_info` (`consumed`)",
                    "CREATE INDEX IF NOT EXISTS `index_sentence_item_data_wordPackId` ON `sentence_item_data` (`wordPackId`)"
                ).forEach(db::execSQL)
            }
        }
    }
}
