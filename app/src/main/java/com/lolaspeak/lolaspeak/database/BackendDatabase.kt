package com.lolaspeak.lolaspeak.database

import com.lolaspeak.lolaspeak.database.dao.AssetJsonDao
import com.lolaspeak.lolaspeak.database.dao.LevelCheckResultDao
import com.lolaspeak.lolaspeak.database.dao.UserPreferencesDao
import com.lolaspeak.lolaspeak.database.entity.assetjson.AssetJsonRow
import com.lolaspeak.lolaspeak.database.entity.firstlaunch.UserPreferencesRow
import com.lolaspeak.lolaspeak.database.entity.levelcheck.LevelCheckResultRow
import com.lolaspeak.lolaspeak.database.dao.TutorContentDao
import com.lolaspeak.lolaspeak.database.entity.tutor.TutorTopicRow
import com.lolaspeak.lolaspeak.database.entity.tutor.TutorScenarioRow
import com.lolaspeak.lolaspeak.database.entity.tutor.TutorQuestionRow
import com.lolaspeak.lolaspeak.database.entity.tutor.TutorTemplateRow
import com.lolaspeak.lolaspeak.database.entity.tutor.TutorIntentRow
import com.lolaspeak.lolaspeak.database.entity.tutor.TutorEntityCategoryRow
import com.lolaspeak.lolaspeak.database.entity.tutor.TutorEntityRow
import com.lolaspeak.lolaspeak.database.entity.tutor.TutorVocabularyRow
import com.lolaspeak.lolaspeak.database.entity.tutor.TutorGrammarRuleRow
import com.lolaspeak.lolaspeak.database.entity.tutor.TutorGrammarPatternRow
import com.lolaspeak.lolaspeak.database.entity.tutor.TutorLexiconRow
import com.lolaspeak.lolaspeak.database.entity.tutor.TutorInfoRow
import com.lolaspeak.lolaspeak.database.entity.tutor.TutorVectorCacheRow
import android.content.Context
import android.util.Log
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import com.lolaspeak.lolaspeak.database.dao.AchievementDataDao
import com.lolaspeak.lolaspeak.database.dao.AppStateDao
import com.lolaspeak.lolaspeak.database.dao.WatchDataDao
import com.lolaspeak.lolaspeak.database.dao.ActivityTimeDao
import com.lolaspeak.lolaspeak.database.entity.activity.ActivityTimeInfo
import com.lolaspeak.lolaspeak.database.entity.appstate.AppStateRepository
import com.lolaspeak.lolaspeak.database.entity.watch.WatchPackInfo
import com.lolaspeak.lolaspeak.database.entity.watch.WatchPackVideoMap
import com.lolaspeak.lolaspeak.database.entity.watch.WatchRecommendedVideoInfo
import com.lolaspeak.lolaspeak.database.entity.watch.WatchSegmentInfo
import com.lolaspeak.lolaspeak.database.entity.watch.WatchTipInfo
import com.lolaspeak.lolaspeak.database.entity.watch.WatchVideoInfo
import com.lolaspeak.lolaspeak.database.entity.watch.WatchYoutubeVideoInfo
import com.lolaspeak.lolaspeak.database.entity.appstate.AppStateInfo
import com.lolaspeak.lolaspeak.database.dao.GrammarDataDao
import com.lolaspeak.lolaspeak.database.entity.achievements.AchievementLevelInfo
import com.lolaspeak.lolaspeak.database.entity.achievements.AchievementProgressInfo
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
import com.lolaspeak.lolaspeak.database.entity.words.WordProgressInfo
import com.lolaspeak.lolaspeak.database.entity.words.WordsFavoriteInfo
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
import com.lolaspeak.lolaspeak.database.dao.LanguageTestResultDao
import com.lolaspeak.lolaspeak.database.entity.languagetest.LanguageTestResultRow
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
        WordsPackItemMap::class, WordsBuiltInPackResponseInfo::class, WordsBuiltInPackItemInfo::class,
        WordProgressInfo::class, WordsFavoriteInfo::class,
        AchievementLevelInfo::class, AchievementProgressInfo::class,
        AppStateInfo::class,
        WatchPackInfo::class, WatchPackVideoMap::class, WatchVideoInfo::class, WatchRecommendedVideoInfo::class,
        WatchTipInfo::class, WatchSegmentInfo::class, WatchYoutubeVideoInfo::class,
        ActivityTimeInfo::class,
        TutorTopicRow::class, TutorScenarioRow::class, TutorQuestionRow::class, TutorTemplateRow::class,
        TutorIntentRow::class, TutorEntityCategoryRow::class, TutorEntityRow::class, TutorVocabularyRow::class,
        TutorGrammarRuleRow::class, TutorGrammarPatternRow::class, TutorLexiconRow::class, TutorInfoRow::class,
        TutorVectorCacheRow::class,
        AssetJsonRow::class,
        LanguageTestResultRow::class,
        UserPreferencesRow::class,
        LevelCheckResultRow::class,
    ],
    version = 21,
    exportSchema = false,
)
@TypeConverters(EnumConverters::class, DateConverter::class, GrammarConverter::class)
abstract class BackendDatabase : RoomDatabase() {

    abstract fun grammarDataDao(): GrammarDataDao
    abstract fun speakDataDao(): SpeakDataDao
    abstract fun wordsDataDao(): WordsDataDao
    abstract fun achievementDataDao(): AchievementDataDao
    abstract fun appStateDao(): AppStateDao
    abstract fun watchDataDao(): WatchDataDao
    abstract fun activityTimeDao(): ActivityTimeDao
    abstract fun tutorContentDao(): TutorContentDao
    abstract fun assetJsonDao(): AssetJsonDao
    abstract fun languageTestResultDao(): LanguageTestResultDao
    abstract fun userPreferencesDao(): UserPreferencesDao
    abstract fun levelCheckResultDao(): LevelCheckResultDao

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
            copyAssetDatabaseIfMissing(context.applicationContext, databaseFile)
            return Room.databaseBuilder(
                context.applicationContext,
                BackendDatabase::class.java,
                databaseFile.absolutePath,
            ).addMigrations(
                MIGRATION_1_2,
                MIGRATION_2_3,
                MIGRATION_3_4,
                MIGRATION_4_5,
                MIGRATION_5_6,
                MIGRATION_6_7,
                MIGRATION_7_8,
                MIGRATION_8_9,
                MIGRATION_9_10,
                MIGRATION_10_11,
                migration11To12(context.applicationContext),
                migration12To13(context.applicationContext),
                migration13To14(context.applicationContext),
                migration14To15(context.applicationContext),
                MIGRATION_15_16,
                migration16To17(context.applicationContext),
                migration17To18(context.applicationContext),
                migration18To19(context.applicationContext),
                migration19To20(context.applicationContext),
                MIGRATION_20_21,
            ).build()
        }

        private const val ASSET_DATABASE = "database/backend_no_tran.db" // build_backend_db.py, then strip_translations.py

        /**
         * First start: copy the bundled DB (in the OBB, folder database/) to [databaseFile]; Room then runs the migrations up to the
         * current version. Room's createFromAsset() can't be used because it copies into the internal
         * cache dir and renames the file, and a rename can't cross into external storage
         * ("Failed to move intermediate file").
         */
        private fun copyAssetDatabaseIfMissing(context: Context, databaseFile: File) {
            if (databaseFile.exists()) return
            databaseFile.parentFile?.mkdirs()
            val tmp = File(databaseFile.parentFile, databaseFile.name + ".tmp")
            com.lolaspeak.lolaspeak.services.obb.ObbAssets.open(context, ASSET_DATABASE).use { input ->
                tmp.outputStream().use { output -> input.copyTo(output) }
            }
            if (!tmp.renameTo(databaseFile)) {
                tmp.delete()
                throw IllegalStateException("Unable to create database file ${databaseFile.absolutePath}")
            }
            Log.d("BackendDatabase", "copied $ASSET_DATABASE -> ${databaseFile.absolutePath}")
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

        /**
         * v6: local words progress + favorites, and journey items keyed by their journey item id.
         */
        val MIGRATION_5_6 = object : Migration(5, 6) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS `word_progress_info` (
                        `wordId` INTEGER NOT NULL,
                        `trainTotal` INTEGER NOT NULL,
                        `mistakeTotal` INTEGER NOT NULL,
                        `completed` INTEGER NOT NULL,
                        `createdAt` INTEGER NOT NULL,
                        `updatedAt` INTEGER NOT NULL,
                        PRIMARY KEY(`wordId`)
                    )
                    """.trimIndent()
                )
                db.execSQL("CREATE INDEX IF NOT EXISTS `index_word_progress_info_completed` ON `word_progress_info` (`completed`)")
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS `words_favorite_info` (
                        `wordId` INTEGER NOT NULL,
                        `createdAt` INTEGER NOT NULL,
                        PRIMARY KEY(`wordId`)
                    )
                    """.trimIndent()
                )
                db.execSQL(SEED_WORD_PROGRESS_SQL)

                db.execSQL("ALTER TABLE `journey_unit_item_info` RENAME TO `journey_unit_item_info_legacy`")
                db.execSQL("DROP INDEX IF EXISTS `index_journey_unit_item_info_unitId`")
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS `journey_unit_item_info` (
                        `id` INTEGER NOT NULL,
                        `itemId` INTEGER NOT NULL,
                        `unitId` INTEGER NOT NULL,
                        `position` INTEGER NOT NULL,
                        `type` TEXT NOT NULL,
                        `state` TEXT NOT NULL,
                        `coverImage` TEXT,
                        `coverVideo` TEXT,
                        `largePreviewImage` TEXT,
                        `largePreviewVideo` TEXT,
                        `isLoscarMode` INTEGER,
                        `courseId` INTEGER,
                        `englishLevel` TEXT,
                        `isGuidedSpeaking` INTEGER,
                        `started` INTEGER,
                        `useReadAndSpeakMode` INTEGER,
                        `improveEpisodesPronunciation` INTEGER,
                        PRIMARY KEY(`itemId`)
                    )
                    """.trimIndent()
                )
                db.execSQL(
                    """
                    INSERT OR IGNORE INTO `journey_unit_item_info`
                    (`id`, `itemId`, `unitId`, `position`, `type`, `state`, `coverImage`, `coverVideo`,
                     `largePreviewImage`, `largePreviewVideo`, `isLoscarMode`, `courseId`, `englishLevel`,
                     `isGuidedSpeaking`, `started`, `useReadAndSpeakMode`, `improveEpisodesPronunciation`)
                    SELECT `id`, `itemId`, `unitId`, 0, `type`, `state`, `coverImage`, `coverVideo`,
                     `largePreviewImage`, `largePreviewVideo`, `isLoscarMode`, `courseId`, `englishLevel`,
                     `isGuidedSpeaking`, `started`, `useReadAndSpeakMode`, `improveEpisodesPronunciation`
                    FROM `journey_unit_item_info_legacy`
                    """.trimIndent()
                )
                db.execSQL("DROP TABLE `journey_unit_item_info_legacy`")
                db.execSQL("CREATE INDEX IF NOT EXISTS `index_journey_unit_item_info_unitId` ON `journey_unit_item_info` (`unitId`)")
            }
        }

        /**
         * v7: local achievements (replaces GET /api/v2/achievements).
         */
        val MIGRATION_6_7 = object : Migration(6, 7) {
            override fun migrate(db: SupportSQLiteDatabase) {
                ACHIEVEMENTS_SCHEMA_SQL.forEach(db::execSQL)
                ACHIEVEMENT_LEVELS_SEED_SQL.forEach(db::execSQL)
            }
        }

        val ACHIEVEMENTS_SCHEMA_SQL = listOf(
            """
            CREATE TABLE IF NOT EXISTS `achievement_level_info` (
                `type` TEXT NOT NULL,
                `level` INTEGER NOT NULL,
                `amount` INTEGER NOT NULL,
                `image` TEXT,
                `shareImage` TEXT,
                PRIMARY KEY(`type`, `level`)
            )
            """.trimIndent(),
            """
            CREATE TABLE IF NOT EXISTS `achievement_progress_info` (
                `type` TEXT NOT NULL,
                `progress` INTEGER NOT NULL,
                `notifiedLevel` INTEGER NOT NULL,
                PRIMARY KEY(`type`)
            )
            """.trimIndent(),
        )

        /**
         * v8: achievement images are bundled in assets/achievements/ instead of Firebase / CDN URLs.
         * Data-only migration: re-seeds achievement_level_info with the asset paths.
         */
        val MIGRATION_7_8 = object : Migration(7, 8) {
            override fun migrate(db: SupportSQLiteDatabase) {
                ACHIEVEMENT_LEVELS_SEED_SQL.forEach(db::execSQL)
            }
        }

        /**
         * v9: local user / app state (replaces health_check, onboarding, languages, ... endpoints).
         */
        val MIGRATION_8_9 = object : Migration(8, 9) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(APP_STATE_SCHEMA_SQL)
                APP_STATE_SEED_SQL.forEach(db::execSQL)
            }
        }

        val APP_STATE_SCHEMA_SQL = """
            CREATE TABLE IF NOT EXISTS `app_state_info` (
                `key` TEXT NOT NULL,
                `value` TEXT NOT NULL,
                PRIMARY KEY(`key`)
            )
            """.trimIndent()

        /**
         * Server answers stored as JSON (health_check, personal_offers, promo/list), captured from
         * lolametaverse.com; the app's actions update them (see AppStateRepository).
         */
        val APP_STATE_SEED_SQL = listOf(
            "INSERT OR IGNORE INTO `app_state_info` (`key`, `value`) VALUES ('${AppStateRepository.KEY_HEALTH_CHECK}', '${AppStateRepository.DEFAULT_HEALTH_CHECK}')",
            "INSERT OR IGNORE INTO `app_state_info` (`key`, `value`) VALUES ('${AppStateRepository.KEY_PERSONAL_OFFERS}', '${AppStateRepository.DEFAULT_PERSONAL_OFFERS}')",
            "INSERT OR IGNORE INTO `app_state_info` (`key`, `value`) VALUES ('${AppStateRepository.KEY_PROMO_LIST}', '${AppStateRepository.DEFAULT_PROMO_LIST}')",
        )

        /**
         * v10: Watch tab content (packs, videos, clips, subtitle segments, YouTube list).
         * Filled by BackendService.saveWatchVideo(); media stays as server URLs.
         */
        val MIGRATION_9_10 = object : Migration(9, 10) {
            override fun migrate(db: SupportSQLiteDatabase) {
                WATCH_SCHEMA_SQL.forEach(db::execSQL)
            }
        }

        val WATCH_SCHEMA_SQL = listOf(
            "CREATE TABLE IF NOT EXISTS `watch_pack_info` (`id` INTEGER NOT NULL, `title` TEXT NOT NULL, `coverShape` TEXT NOT NULL, `isWholeCollection` INTEGER NOT NULL, `totalCount` INTEGER NOT NULL, `meta` TEXT, `position` INTEGER NOT NULL, PRIMARY KEY(`id`))",
            "CREATE TABLE IF NOT EXISTS `watch_pack_video_map` (`packId` INTEGER NOT NULL, `videoId` INTEGER NOT NULL, `position` INTEGER NOT NULL, PRIMARY KEY(`packId`, `videoId`))",
            "CREATE TABLE IF NOT EXISTS `watch_video_info` (`id` INTEGER NOT NULL, `name` TEXT NOT NULL, `coverImage` TEXT, `duration` REAL NOT NULL, `available` INTEGER NOT NULL, `episodeName` TEXT, `nextVideoId` INTEGER, `nextVideoName` TEXT, `nextVideoPackTitle` TEXT, `nextVideoCoverImage` TEXT, PRIMARY KEY(`id`))",
            "CREATE TABLE IF NOT EXISTS `watch_recommended_video_info` (`videoId` INTEGER NOT NULL, `position` INTEGER NOT NULL, `name` TEXT NOT NULL, `coverVideo` TEXT, `coverImage` TEXT, `packId` INTEGER, `packTitle` TEXT, `available` INTEGER NOT NULL, PRIMARY KEY(`videoId`))",
            "CREATE TABLE IF NOT EXISTS `watch_tip_info` (`id` INTEGER NOT NULL, `videoId` INTEGER NOT NULL, `position` INTEGER NOT NULL, `name` TEXT NOT NULL, `duration` REAL NOT NULL, `video` TEXT, PRIMARY KEY(`id`))",
            "CREATE TABLE IF NOT EXISTS `watch_segment_info` (`id` INTEGER NOT NULL, `tipId` INTEGER NOT NULL, `startTime` INTEGER NOT NULL, `endTime` INTEGER NOT NULL, `recognition` INTEGER NOT NULL, `position` INTEGER NOT NULL, `subtitlesSource` TEXT NOT NULL, `subtitlesAudio` TEXT, `wizardId` TEXT, `subtitlesTarget` TEXT NOT NULL, `hiddenWords` TEXT, `listenAndSpeak` TEXT, `pronunciationId` INTEGER, `pronunciationText` TEXT, `pronunciationTranscription` TEXT, `alignedText` TEXT, PRIMARY KEY(`id`))",
            "CREATE TABLE IF NOT EXISTS `watch_youtube_video_info` (`videoId` TEXT NOT NULL, `position` INTEGER NOT NULL, `image` TEXT, PRIMARY KEY(`videoId`))",
        )

        /**
         * v11:
         *  - activity_time_info: seconds of app use per local day (replaces POST /api/v1/activity_time).
         *    The seconds counted so far for LORD_OF_TIME move into today's row.
         *  - app_state_info: health_check / personal_offers / promo/list server answers.
         */
        val MIGRATION_10_11 = object : Migration(10, 11) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(ACTIVITY_TIME_SCHEMA_SQL)
                db.execSQL(
                    """
                    INSERT OR IGNORE INTO `activity_time_info` (`date`, `seconds`, `updatedAt`)
                    SELECT date('now', 'localtime'), `progress`, CAST(strftime('%s', 'now') AS INTEGER) * 1000
                    FROM `achievement_progress_info` WHERE `type` = 'LORD_OF_TIME' AND `progress` > 0
                    """.trimIndent()
                )
                db.execSQL("UPDATE `achievement_progress_info` SET `progress` = 0 WHERE `type` = 'LORD_OF_TIME'")
                // the old single flag is now part of the stored health_check answer
                db.execSQL("DELETE FROM `app_state_info` WHERE `key` = 'onboarding_finished'")
                APP_STATE_SEED_SQL.forEach(db::execSQL)
            }
        }

        /**
         * v12: English levels (BEGINNER / INTERMEDIATE / ADVANCED).
         *  - journey_section_info_info.englishLevel: every level has its own journey; the DB had only
         *    the ADVANCED one, so the existing sections become ADVANCED.
         *  - journey_unit_info_info.position: unit order of the API (it is not always the id order).
         *  - journey_unit_item_info key (itemId, type): the API returns an EPISODES and a TIPS item
         *    with the same item_id, the old itemId key kept only one of them.
         *  - assets/database/levels_v12.sql (captured from the API for the three levels):
         *    the three journeys, the Speak > Pronunciation packs of every level (pack level + phrases),
         *    the journey phrase packs and free speaking topics they use. Progress is kept.
         */
        private fun migration11To12(context: Context) = object : Migration(11, 12) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE `journey_section_info_info` ADD COLUMN `englishLevel` TEXT NOT NULL DEFAULT 'ADVANCED'")
                db.execSQL("ALTER TABLE `journey_unit_info_info` ADD COLUMN `position` INTEGER NOT NULL DEFAULT 0")
                db.execSQL(
                    "CREATE TABLE IF NOT EXISTS `journey_unit_item_info_new` (`id` INTEGER NOT NULL, `itemId` INTEGER NOT NULL, " +
                        "`unitId` INTEGER NOT NULL, `position` INTEGER NOT NULL, `type` TEXT NOT NULL, `state` TEXT NOT NULL, " +
                        "`coverImage` TEXT, `coverVideo` TEXT, `largePreviewImage` TEXT, `largePreviewVideo` TEXT, " +
                        "`isLoscarMode` INTEGER, `courseId` INTEGER, `englishLevel` TEXT, `isGuidedSpeaking` INTEGER, " +
                        "`started` INTEGER, `useReadAndSpeakMode` INTEGER, `improveEpisodesPronunciation` INTEGER, " +
                        "PRIMARY KEY(`itemId`, `type`))"
                )
                db.execSQL("INSERT OR IGNORE INTO `journey_unit_item_info_new` SELECT `id`, `itemId`, `unitId`, `position`, `type`, `state`, `coverImage`, `coverVideo`, `largePreviewImage`, `largePreviewVideo`, `isLoscarMode`, `courseId`, `englishLevel`, `isGuidedSpeaking`, `started`, `useReadAndSpeakMode`, `improveEpisodesPronunciation` FROM `journey_unit_item_info`")
                db.execSQL("DROP TABLE `journey_unit_item_info`")
                db.execSQL("ALTER TABLE `journey_unit_item_info_new` RENAME TO `journey_unit_item_info`")
                db.execSQL("CREATE INDEX IF NOT EXISTS `index_journey_unit_item_info_unitId` ON `journey_unit_item_info` (`unitId`)")
                val count = execSqlAsset(context, db, LEVELS_SQL_ASSET)
                Log.d("BackendDatabase", "migration 11->12: $count statements from $LEVELS_SQL_ASSET")
            }
        }

        private const val LEVELS_SQL_ASSET = "database/levels_v12.sql"

        /**
         * v13: the offline tutor's (AI Speaking partner) content moves from JSON asset files into the DB:
         * tutor_topic / scenario / question / template / intent / entity_category / entity / vocabulary /
         * grammar_rule / grammar_pattern / lexicon / info (one row per item, definition as JSON), plus
         * tutor_vector_cache for the sentence vectors the engine computes. Rows: assets/database/tutor_content_v13.sql
         * (tools/tutor/build_tutor_content.py).
         */
        private fun migration12To13(context: Context) = object : Migration(12, 13) {
            override fun migrate(db: SupportSQLiteDatabase) {
                TUTOR_SCHEMA_SQL.forEach(db::execSQL)
                val count = execSqlAsset(context, db, TUTOR_CONTENT_SQL_ASSET)
                Log.d("BackendDatabase", "migration 12->13: $count statements from $TUTOR_CONTENT_SQL_ASSET")
            }
        }

        const val TUTOR_CONTENT_SQL_ASSET = "database/tutor_content_v13.sql"

        /**
         * v14: the app's JSON files (40 Lottie animations, onboarding course data) move from asset files into the
         * table asset_json (name, data); rows from assets/database/asset_json_v14.sql (tools/build_asset_json_sql.py).
         * Read through JsonAssets / LottieAnimationView.setDbAnimation.
         */
        private fun migration13To14(context: Context) = object : Migration(13, 14) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(ASSET_JSON_SCHEMA_SQL)
                val count = execSqlAsset(context, db, ASSET_JSON_SQL_ASSET)
                Log.d("BackendDatabase", "migration 13->14: $count statements from $ASSET_JSON_SQL_ASSET")
            }
        }

        const val ASSET_JSON_SQL_ASSET = "database/asset_json_v14.sql"

        /**
         * v15: the English test ("Test Your English") works offline - the vocabulary / grammar / lexical test
         * content (server answers of vocab_test, grammar-test, lex-test) as asset_json rows language_test/...,
         * from assets/database/asset_json_v15.sql (tools/language_test/build_language_test.py). No schema change.
         */
        private fun migration14To15(context: Context) = object : Migration(14, 15) {
            override fun migrate(db: SupportSQLiteDatabase) {
                val count = execSqlAsset(context, db, LANGUAGE_TEST_SQL_ASSET)
                Log.d("BackendDatabase", "migration 14->15: $count statements from $LANGUAGE_TEST_SQL_ASSET")
            }
        }

        const val LANGUAGE_TEST_SQL_ASSET = "database/asset_json_v15.sql"

        /** v16: results of the English test, one row per run (LanguageTestResultRow). */
        val MIGRATION_15_16 = object : Migration(15, 16) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(LANGUAGE_TEST_RESULT_SCHEMA_SQL)
            }
        }

        /**
         * v17: CEFR level (A1..C2) for the words whose cefrLevel was empty, from assets/database/word_cefr_v17.sql
         * (tools/words/build_word_cefr.py). Words that already had a value keep it. The native language is
         * fixed to Korean: app_state_info.second_language. No schema change.
         */
        private fun migration16To17(context: Context) = object : Migration(16, 17) {
            override fun migrate(db: SupportSQLiteDatabase) {
                val count = execSqlAsset(context, db, WORD_CEFR_SQL_ASSET)
                db.execSQL(NATIVE_LANGUAGE_SQL)
                Log.d("BackendDatabase", "migration 16->17: $count statements from $WORD_CEFR_SQL_ASSET, native language ko")
            }
        }

        const val WORD_CEFR_SQL_ASSET = "database/word_cefr_v17.sql"

        /**
         * v18: the first-launch questionnaire works offline - its content (server answers of
         * users_preferences/first_launch, struggles, hows, whys, how_you_find_us) as asset_json rows first_launch/...
         * from assets/database/first_launch_v18.sql (tools/first_launch/build_first_launch.py), and the table
         * user_preferences for the user's answers (UserPreferencesRow).
         */
        private fun migration17To18(context: Context) = object : Migration(17, 18) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(USER_PREFERENCES_SCHEMA_SQL)
                val count = execSqlAsset(context, db, FIRST_LAUNCH_SQL_ASSET)
                Log.d("BackendDatabase", "migration 17->18: $count statements from $FIRST_LAUNCH_SQL_ASSET")
            }
        }

        const val FIRST_LAUNCH_SQL_ASSET = "database/first_launch_v18.sql"

        /**
         * v19: the level check ("Welcome! Let's confirm your level") works offline - its questions as asset_json
         * row level_check/questions.json from assets/database/level_check_v19.sql
         * (tools/level_check/build_level_check.py), and the table level_check_result for every run
         * (LevelCheckResultRow).
         */
        private fun migration18To19(context: Context) = object : Migration(18, 19) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(LEVEL_CHECK_RESULT_SCHEMA_SQL)
                val count = execSqlAsset(context, db, LEVEL_CHECK_SQL_ASSET)
                Log.d("BackendDatabase", "migration 18->19: $count statements from $LEVEL_CHECK_SQL_ASSET")
            }
        }

        const val LEVEL_CHECK_SQL_ASSET = "database/level_check_v19.sql"

        /**
         * v20: pronunciation_phrase_info loses its `coverVideo` column: the per-phrase mouth videos are CDN files that
         * are not shipped, every phrase plays the same bundled clip. The table is rebuilt (SQLite on older Android
         * has no DROP COLUMN) by assets/database/pronunciation_v20.sql.
         */
        private fun migration19To20(context: Context) = object : Migration(19, 20) {
            override fun migrate(db: SupportSQLiteDatabase) {
                val count = execSqlAsset(context, db, PRONUNCIATION_SQL_ASSET)
                Log.d("BackendDatabase", "migration 19->20: $count statements from $PRONUNCIATION_SQL_ASSET")
            }
        }

        const val PRONUNCIATION_SQL_ASSET = "database/pronunciation_v20.sql"

        /**
         * v21: the episodes play as audio only. `video` / `nativeVideo` of episode_data_info_info point at the
         * soundtracks in the OBB (episode/audio_<id>.m4a: learner lines silent; episode/native_<id>.m4a: lines
         * spoken), built by tools/media/build_episode_audio.py from the row id. No schema change.
         */
        val MIGRATION_20_21 = object : Migration(20, 21) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(EPISODE_AUDIO_SQL)
                Log.d("BackendDatabase", "migration 20->21: episodes play their bundled soundtracks")
            }
        }

        const val EPISODE_AUDIO_SQL =
            "UPDATE `episode_data_info_info` SET " +
                "`video` = 'file:///android_asset/episode/audio_' || `id` || '.m4a', " +
                "`nativeVideo` = 'file:///android_asset/episode/native_' || `id` || '.m4a'"

        const val LEVEL_CHECK_RESULT_SCHEMA_SQL =
            "CREATE TABLE IF NOT EXISTS `level_check_result` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, " +
                "`started_at` INTEGER NOT NULL, `finished_at` INTEGER, `status` TEXT NOT NULL, `declared_level` TEXT, " +
                "`correct` INTEGER NOT NULL, `total` INTEGER NOT NULL, `cefr_level` TEXT, `app_level` TEXT, `answers` TEXT)"

        const val USER_PREFERENCES_SCHEMA_SQL =
            "CREATE TABLE IF NOT EXISTS `user_preferences` (`id` INTEGER NOT NULL, `how_you_find_id` INTEGER, " +
                "`username` TEXT, `age_id` INTEGER, `english_level` TEXT, `hows` TEXT, `whys` TEXT, `struggles` TEXT, " +
                "`topics` TEXT, `practice_goal` TEXT, `notifications_enabled` INTEGER, `notification_time` TEXT, " +
                "`onboarding_finished_at` INTEGER, `updated_at` INTEGER NOT NULL, PRIMARY KEY(`id`))"

        /** The fixed native language (UserLanguageHelper.NATIVE_LANG_*) as AppStateRepository stores it. */
        const val NATIVE_LANGUAGE_SQL =
            "INSERT OR REPLACE INTO `app_state_info` (`key`, `value`) VALUES ('second_language', " +
                "'{\"id\":82,\"iso\":\"ko\",\"name\":\"Korean\",\"icon\":null}')"

        const val LANGUAGE_TEST_RESULT_SCHEMA_SQL =
            "CREATE TABLE IF NOT EXISTS `language_test_result` (" +
                "`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `started_at` INTEGER NOT NULL, `updated_at` INTEGER NOT NULL, " +
                "`vocab_known_words` INTEGER NOT NULL, `vocab_total_words` INTEGER NOT NULL, `vocab_estimate` INTEGER, " +
                "`vocab_next_milestone` INTEGER, `vocab_answers` TEXT, " +
                "`grammar_status` TEXT NOT NULL, `grammar_correct` INTEGER, `grammar_total` INTEGER, `grammar_level` TEXT, " +
                "`grammar_next_level` TEXT, `grammar_answers` TEXT, " +
                "`lex_status` TEXT NOT NULL, `lex_correct` INTEGER, `lex_total` INTEGER, `lex_quality` INTEGER, " +
                "`lex_seconds` INTEGER, `lex_better_than` INTEGER, `lex_answers` TEXT)"
        const val ASSET_JSON_SCHEMA_SQL =
            "CREATE TABLE IF NOT EXISTS `asset_json` (`name` TEXT NOT NULL, `data` TEXT NOT NULL, PRIMARY KEY(`name`))"

        val TUTOR_SCHEMA_SQL = listOf(
            "CREATE TABLE IF NOT EXISTS `tutor_topic` (`id` TEXT NOT NULL, `position` INTEGER NOT NULL, `data` TEXT NOT NULL, PRIMARY KEY(`id`))",
            "CREATE TABLE IF NOT EXISTS `tutor_scenario` (`id` TEXT NOT NULL, `topic` TEXT NOT NULL, `position` INTEGER NOT NULL, `data` TEXT NOT NULL, PRIMARY KEY(`id`))",
            "CREATE INDEX IF NOT EXISTS `index_tutor_scenario_topic` ON `tutor_scenario` (`topic`)",
            "CREATE TABLE IF NOT EXISTS `tutor_question` (`id` TEXT NOT NULL, `topic` TEXT NOT NULL, `position` INTEGER NOT NULL, `data` TEXT NOT NULL, PRIMARY KEY(`id`))",
            "CREATE INDEX IF NOT EXISTS `index_tutor_question_topic` ON `tutor_question` (`topic`)",
            "CREATE TABLE IF NOT EXISTS `tutor_template` (`id` TEXT NOT NULL, `category` TEXT NOT NULL, `position` INTEGER NOT NULL, `data` TEXT NOT NULL, PRIMARY KEY(`id`))",
            "CREATE INDEX IF NOT EXISTS `index_tutor_template_category` ON `tutor_template` (`category`)",
            "CREATE TABLE IF NOT EXISTS `tutor_intent` (`id` TEXT NOT NULL, `kind` TEXT NOT NULL, `position` INTEGER NOT NULL, `data` TEXT NOT NULL, PRIMARY KEY(`id`))",
            "CREATE TABLE IF NOT EXISTS `tutor_entity_category` (`id` TEXT NOT NULL, `position` INTEGER NOT NULL, `data` TEXT NOT NULL, PRIMARY KEY(`id`))",
            "CREATE TABLE IF NOT EXISTS `tutor_entity` (`id` TEXT NOT NULL, `category` TEXT NOT NULL, `position` INTEGER NOT NULL, `data` TEXT NOT NULL, PRIMARY KEY(`id`))",
            "CREATE INDEX IF NOT EXISTS `index_tutor_entity_category` ON `tutor_entity` (`category`)",
            "CREATE TABLE IF NOT EXISTS `tutor_vocabulary` (`position` INTEGER NOT NULL, `word` TEXT NOT NULL, `topic` TEXT NOT NULL, `level` TEXT NOT NULL, `data` TEXT NOT NULL, PRIMARY KEY(`position`))",
            "CREATE INDEX IF NOT EXISTS `index_tutor_vocabulary_topic` ON `tutor_vocabulary` (`topic`)",
            "CREATE TABLE IF NOT EXISTS `tutor_grammar_rule` (`id` TEXT NOT NULL, `position` INTEGER NOT NULL, `data` TEXT NOT NULL, PRIMARY KEY(`id`))",
            "CREATE TABLE IF NOT EXISTS `tutor_grammar_pattern` (`id` TEXT NOT NULL, `rule` TEXT NOT NULL, `position` INTEGER NOT NULL, `data` TEXT NOT NULL, PRIMARY KEY(`id`))",
            "CREATE TABLE IF NOT EXISTS `tutor_lexicon` (`name` TEXT NOT NULL, `data` TEXT NOT NULL, PRIMARY KEY(`name`))",
            "CREATE TABLE IF NOT EXISTS `tutor_info` (`key` TEXT NOT NULL, `value` TEXT NOT NULL, PRIMARY KEY(`key`))",
            "CREATE TABLE IF NOT EXISTS `tutor_vector_cache` (`modelId` TEXT NOT NULL, `data` BLOB NOT NULL, `updatedAt` INTEGER NOT NULL, PRIMARY KEY(`modelId`))",
        )

        /** Runs an SQL file of the OBB (folder database/) that has one statement per line. */
        private fun execSqlAsset(context: Context, db: SupportSQLiteDatabase, asset: String): Int {
            var count = 0
            com.lolaspeak.lolaspeak.services.obb.ObbAssets.open(context, asset).bufferedReader(Charsets.UTF_8).useLines { lines ->
                lines.filter { it.isNotBlank() && !it.startsWith("--") }.forEach {
                    db.execSQL(it)
                    count++
                }
            }
            return count
        }

        val ACTIVITY_TIME_SCHEMA_SQL =
            "CREATE TABLE IF NOT EXISTS `activity_time_info` (`date` TEXT NOT NULL, `seconds` INTEGER NOT NULL, `updatedAt` INTEGER NOT NULL, PRIMARY KEY(`date`))"

        private class AchievementLevelSeed(val type: String, val level: Int, val amount: Int, val image: String)

        /**
         * Achievement levels (type, level, amount, image). `image` is a path inside app assets
         * (app/src/main/assets/achievements/...); AchievementsRepository turns it into a
         * file:///android_asset/ URI that Glide can load. The share image uses the same file
         * because the separate "sharing" artworks are not bundled.
         *
         * Only UNSPEAKABLE is complete; add the missing levels of the other types here
         * (their images for levels 1-10 are already in assets) when their amounts are known.
         */
        private val ACHIEVEMENT_LEVELS = listOf(
            AchievementLevelSeed("PRONUNCIATION_GURU", 1, 15, "achievements/pronunciation_guru/1_lvl_P_Guru_Big.webp"),
            AchievementLevelSeed("LORD_OF_TIME", 2, 60, "achievements/lord_of_time/2_lvl_Lord_Of_Time_Big.webp"),
            AchievementLevelSeed("LORD_OF_TIME", 8, 5000, "achievements/lord_of_time/8_lvl_Lord_Of_Time_Big.webp"),
            AchievementLevelSeed("SPEAKING_MASTER", 1, 50, "achievements/speaking_master/1_lvl_SpeakM_Big.webp"),
            AchievementLevelSeed("STREAKS_POWER", 1, 3, "achievements/streak_power/1_lvl_StreakP_Big.webp"),
            AchievementLevelSeed("STREAKS_POWER", 2, 5, "achievements/streak_power/2_lvl_StreakP_Big.webp"),
            AchievementLevelSeed("UNSPEAKABLE", 1, 10, "achievements/unspeakable/10_copy.webp"),
            AchievementLevelSeed("UNSPEAKABLE", 2, 25, "achievements/unspeakable/25_copy.webp"),
            AchievementLevelSeed("UNSPEAKABLE", 3, 100, "achievements/unspeakable/100_copy.webp"),
            AchievementLevelSeed("UNSPEAKABLE", 4, 250, "achievements/unspeakable/250_copy.webp"),
            AchievementLevelSeed("UNSPEAKABLE", 5, 500, "achievements/unspeakable/500_copy.webp"),
            AchievementLevelSeed("UNSPEAKABLE", 6, 1000, "achievements/unspeakable/1000_copy.webp"),
            AchievementLevelSeed("UNSPEAKABLE", 7, 1500, "achievements/unspeakable/1500_copy.webp"),
            AchievementLevelSeed("UNSPEAKABLE", 8, 2000, "achievements/unspeakable/2000_copy.webp"),
            AchievementLevelSeed("UNSPEAKABLE", 9, 2500, "achievements/unspeakable/2500_copy.webp"),
            AchievementLevelSeed("UNSPEAKABLE", 10, 3000, "achievements/unspeakable/3000_copy.webp"),
            AchievementLevelSeed("UNSPEAKABLE", 11, 3500, "achievements/unspeakable/3500_copy.webp"),
            AchievementLevelSeed("UNSPEAKABLE", 12, 4000, "achievements/unspeakable/4000_copy.webp"),
            AchievementLevelSeed("UNSPEAKABLE", 13, 4500, "achievements/unspeakable/4500_copy.webp"),
            AchievementLevelSeed("UNSPEAKABLE", 14, 5000, "achievements/unspeakable/5000_copy.webp"),
            AchievementLevelSeed("UNSPEAKABLE", 15, 5500, "achievements/unspeakable/5500_copy.webp"),
            AchievementLevelSeed("UNSPEAKABLE", 16, 6000, "achievements/unspeakable/6000_copy.webp"),
        )

        val ACHIEVEMENT_LEVELS_SEED_SQL: List<String> = ACHIEVEMENT_LEVELS.map {
            "INSERT OR REPLACE INTO `achievement_level_info` (`type`, `level`, `amount`, `image`, `shareImage`) " +
                "VALUES ('${it.type}', ${it.level}, ${it.amount}, '${it.image}', '${it.image}')"
        }

        /** Seeds local word progress from the progress captured in the built-in packs. */
        const val SEED_WORD_PROGRESS_SQL = """
            INSERT OR IGNORE INTO `word_progress_info`
            (`wordId`, `trainTotal`, `mistakeTotal`, `completed`, `createdAt`, `updatedAt`)
            SELECT `wordId`, MAX(`trainTotal`), MAX(`mistakeTotal`), MAX(`completed`), 0, 0
            FROM `words_built_in_pack_item_info`
            WHERE `trainTotal` > 0 OR `completed` = 1
            GROUP BY `wordId`
        """
    }
}
