package com.lolaspeak.lolaspeak.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import com.lolaspeak.lolaspeak.database.entity.words.WordProgressInfo
import com.lolaspeak.lolaspeak.database.entity.words.WordsFavoriteInfo
import com.lolaspeak.lolaspeak.database.entity.words.WordsOfflineResponseInfo
import com.lolaspeak.lolaspeak.database.entity.words.WordsSelectedWordInfo
import com.lolaspeak.lolaspeak.database.entity.words.main.WordsAchievementInfo
import com.lolaspeak.lolaspeak.database.entity.words.main.WordsBuildInPackInfoInfo
import com.lolaspeak.lolaspeak.database.entity.words.main.WordsBuildInPackProgressInfo
import com.lolaspeak.lolaspeak.database.entity.words.main.WordsCategoryInfo
import com.lolaspeak.lolaspeak.database.entity.words.main.WordsDataResponseInfo
import com.lolaspeak.lolaspeak.database.entity.words.main.WordsFavoritesPackProgressInfo
import com.lolaspeak.lolaspeak.database.entity.words.main.WordsOffsetInfo
import com.lolaspeak.lolaspeak.database.entity.words.main.WordsUserPackProgressInfo
import com.lolaspeak.lolaspeak.database.entity.words.main.WordsUserPackInfoInfo
import com.lolaspeak.lolaspeak.database.entity.words.main.WordsDataResponse
import com.lolaspeak.lolaspeak.database.entity.words.packs.SentenceItemData
import com.lolaspeak.lolaspeak.database.entity.words.packs.WordItemData
import com.lolaspeak.lolaspeak.database.entity.words.packs.WordsBuiltInPackItemInfo
import com.lolaspeak.lolaspeak.database.entity.words.packs.WordsBuiltInPackItemWithWord
import com.lolaspeak.lolaspeak.database.entity.words.packs.WordsBuiltInPackResponse
import com.lolaspeak.lolaspeak.database.entity.words.packs.WordsBuiltInPackResponseInfo
import com.lolaspeak.lolaspeak.database.entity.words.packs.WordsCompletedPackResponseInfoInfo
import com.lolaspeak.lolaspeak.database.entity.words.packs.WordsCompletedPackResponseInfo
import com.lolaspeak.lolaspeak.database.entity.words.packs.WordsInProgressPackResponseInfoInfo
import com.lolaspeak.lolaspeak.database.entity.words.packs.WordsInProgressPackResponseInfo
import com.lolaspeak.lolaspeak.database.entity.words.packs.WordsPackItemMap
import com.lolaspeak.lolaspeak.database.entity.words.packs.WordsProgressPackItemInfo
import com.lolaspeak.lolaspeak.database.entity.words.practice.WordsPracticeDataResponseInfoInfo

@Dao
interface WordsDataDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveOfflineResponse(entity: WordsOfflineResponseInfo)

    @Query("SELECT * FROM words_offline_response_info WHERE cacheKey = :cacheKey")
    suspend fun getOfflineResponse(cacheKey: String): WordsOfflineResponseInfo?

    @Query("SELECT * FROM words_offline_response_info WHERE cacheKey LIKE :cacheKeyPrefix || '%'")
    suspend fun getOfflineResponses(cacheKeyPrefix: String): List<WordsOfflineResponseInfo>

    @Query("DELETE FROM words_offline_response_info WHERE cacheKey LIKE :cacheKeyPrefix || '%'")
    suspend fun deleteOfflineResponses(cacheKeyPrefix: String)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveSelectedWord(entity: WordsSelectedWordInfo)

    @Query("SELECT wordId FROM words_selected_word_info WHERE consumed = 1")
    suspend fun getConsumedSelectedWordIds(): List<Int>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun saveWordsDataResponseInfo(entity: WordsDataResponseInfo)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun saveWordsOffsetInfo(entity: WordsOffsetInfo)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun saveWordsCategoryInfo(entity: WordsCategoryInfo)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun saveWordsBuildInPackInfoInfo(entity: WordsBuildInPackInfoInfo)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveWordsPackProgressInfo(entity: WordsUserPackProgressInfo)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveWordsBuildInPackProgressInfo(entity: WordsBuildInPackProgressInfo)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun saveWordsFavoritesPackProgressInfo(entity: WordsFavoritesPackProgressInfo)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun saveWordsBuiltInPackResponseInfo(entity: WordsBuiltInPackResponseInfo)

    @Transaction
    @Query("SELECT * FROM words_built_in_pack_response_info WHERE packId = :packId ORDER BY id DESC LIMIT 1")
    suspend fun getWordsBuiltInPackResponseInfo(packId: Int): WordsBuiltInPackResponseInfo?

    @Transaction
    @Query("SELECT * FROM words_built_in_pack_item_info WHERE packId = :packId ORDER BY position ASC, id ASC")
    suspend fun getWordsBuiltInPackItems(packId: Int): List<WordsBuiltInPackItemWithWord>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun saveWordsBuiltInPackItemInfo(entity: WordsBuiltInPackItemInfo)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun saveWordsPackItemMap(entity: WordsPackItemMap)

    @Query("DELETE FROM words_pack_item_map WHERE packId = :packId AND wordId = :wordId")
    suspend fun deleteWordFromCollection(packId: Int, wordId: Int): Int

    @Query(
        """
        UPDATE words_pack_progress_info
        SET total = MAX(total - 1, 0),
            completed = MAX(completed - :completedCount, 0),
            inProgress = MAX(inProgress - :inProgressCount, 0)
        WHERE wordsUserPackInfoId = :packId
        """
    )
    suspend fun decrementUserPackProgress(
        packId: Int,
        completedCount: Int,
        inProgressCount: Int
    )

    @Query(
        """
        UPDATE words_data_response_info
        SET wordsFavCount = MAX(wordsFavCount - 1, 0)
        WHERE id = (SELECT MAX(id) FROM words_data_response_info)
        """
    )
    suspend fun decrementWordsFavoriteCount()

    @Query(
        """
        UPDATE words_favorites_pack_progress_info
        SET total = MAX(total - 1, 0),
            completed = MAX(completed - :completedCount, 0),
            inProgress = MAX(inProgress - :inProgressCount, 0)
        WHERE wordsPackId = (SELECT MAX(id) FROM words_data_response_info)
        """
    )
    suspend fun decrementFavoritesPackProgress(
        completedCount: Int,
        inProgressCount: Int
    )

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun saveWordsInProgressPackResponseInfoInfo(entity: WordsInProgressPackResponseInfoInfo)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun saveWordsProgressPackItemInfo(entity: WordsProgressPackItemInfo)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun saveWordsPracticeDataResponseInfoInfo(entity: WordsPracticeDataResponseInfoInfo)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun saveWordItemData(entity: WordItemData)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun saveSentenceItemData(entity: SentenceItemData)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveWordsCompletedPackResponseInfoInfo(entity: WordsCompletedPackResponseInfoInfo): Long

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun saveWordsAchievementInfo(entity: WordsAchievementInfo)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun saveWordsUserPackInfoInfo(entity: WordsUserPackInfoInfo)

    @Query("SELECT COALESCE(MAX(id), 0) + 1 FROM words_user_pack_info_info")
    suspend fun getNextUserPackId(): Int

    @Query("DELETE FROM words_user_pack_info_info WHERE id = :packId")
    suspend fun deleteWordsUserPackInfo(packId: Int): Int

    @Query("DELETE FROM words_pack_progress_info WHERE wordsUserPackInfoId = :packId")
    suspend fun deleteWordsUserPackProgress(packId: Int)

    @Query("SELECT id FROM words_data_response_info ORDER BY id DESC LIMIT 1")
    suspend fun getWordsDataPackId(): Int

    @Transaction
    @Query("SELECT * FROM words_data_response_info ORDER BY id DESC LIMIT 1")
    suspend fun getWordsDataResponse(): WordsDataResponse?

    @Query("SELECT id FROM words_in_progress_pack_response_info_info ORDER BY id DESC LIMIT 1")
    suspend fun getWordsInProgressPackResponseInfoId(): Int

    @Transaction
    @Query("SELECT * FROM words_in_progress_pack_response_info_info ORDER BY id DESC LIMIT 1")
    suspend fun getWordsInProgressPackResponse(): WordsInProgressPackResponseInfo?

    @Query("SELECT id FROM words_completed_pack_response_info_info ORDER BY id DESC LIMIT 1")
    suspend fun getWordsCompletedPackResponseInfoId(): Int

    @Transaction
    @Query("SELECT * FROM words_completed_pack_response_info_info ORDER BY id DESC LIMIT 1")
    suspend fun getWordsCompletedPackResponse(): WordsCompletedPackResponseInfo?

    @Query("""
    SELECT wordPackId
    FROM sentence_item_data
    GROUP BY wordPackId
    ORDER BY COUNT(*) ASC, wordPackId ASC
    LIMIT 10 OFFSET :offset
""")
    suspend fun getSmallestSentenceIds(offset: Int): List<Int>

    @Query("SELECT id FROM word_item_data ORDER BY id ASC LIMIT 10 OFFSET :offset")
    suspend fun getWordIds(offset: Int): List<Int>

    /*****
     * Local words engine (v6): everything below is computed from word_item_data,
     * sentence_item_data, the built-in packs and word_progress_info.
     *****/

    // --- words & sentences
    @Query("SELECT * FROM word_item_data WHERE id = :wordId")
    suspend fun getWord(wordId: Int): WordItemData?

    @Query("SELECT * FROM word_item_data WHERE id IN (:wordIds)")
    suspend fun getWords(wordIds: List<Int>): List<WordItemData>

    /** The vocabulary entry of a written word ([word] is lower case; the shortest id wins when there are several). */
    @Query("SELECT * FROM word_item_data WHERE LOWER(word) = :word ORDER BY id ASC LIMIT 1")
    suspend fun getWordByText(word: String): WordItemData?

    @Query("SELECT * FROM sentence_item_data WHERE wordPackId = :wordId")
    suspend fun getSentencesForWord(wordId: Int): List<SentenceItemData>

    @Query(
        """
        SELECT * FROM word_item_data
        WHERE id NOT IN (:excludeIds) AND translation IS NOT NULL AND translation <> ''
        ORDER BY RANDOM() LIMIT :count
        """
    )
    suspend fun getRandomWords(excludeIds: List<Int>, count: Int): List<WordItemData>

    /**
     * Words the user has not seen yet, easiest first: words from A1 built-in packs come first,
     * then A2, ..., then words that are in no pack. Only words with a translation and at least
     * one example sentence are offered, so every word can be practised.
     */
    @Query(
        """
        SELECT w.* FROM word_item_data AS w
        LEFT JOIN (
            SELECT i.wordId AS wordId, MIN(p.englishLevel) AS lvl, MIN(p.position) AS pos
            FROM words_built_in_pack_item_info AS i
            JOIN words_build_in_pack_info_info AS p ON p.id = i.packId
            GROUP BY i.wordId
        ) AS l ON l.wordId = w.id
        WHERE w.translation IS NOT NULL AND w.translation <> ''
          AND EXISTS (SELECT 1 FROM sentence_item_data AS s WHERE s.wordPackId = w.id)
          AND w.id NOT IN (SELECT wordId FROM word_progress_info)
          AND w.id NOT IN (SELECT wordId FROM words_selected_word_info)
          AND w.id NOT IN (:excludeIds)
        ORDER BY (l.lvl IS NULL), l.lvl, l.pos, w.id
        LIMIT :count
        """
    )
    suspend fun getWordsToLearnCandidates(excludeIds: List<Int>, count: Int): List<WordItemData>

    // --- progress
    @Query("SELECT * FROM word_progress_info WHERE wordId = :wordId")
    suspend fun getWordProgress(wordId: Int): WordProgressInfo?

    @Query("SELECT * FROM word_progress_info WHERE wordId IN (:wordIds)")
    suspend fun getWordProgressList(wordIds: List<Int>): List<WordProgressInfo>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveWordProgress(progress: WordProgressInfo)

    @Query("SELECT COUNT(*) FROM word_progress_info WHERE completed = 1")
    suspend fun countCompletedWords(): Int

    @Query("SELECT COUNT(*) FROM word_progress_info WHERE completed = 0")
    suspend fun countInProgressWords(): Int

    @Query("SELECT COUNT(*) FROM word_progress_info WHERE completed = 1 AND updatedAt >= :since")
    suspend fun countCompletedWordsSince(since: Long): Int

    @Query("SELECT COUNT(*) FROM word_progress_info WHERE completed = 0 AND createdAt >= :since")
    suspend fun countInProgressWordsSince(since: Long): Int

    @Query(
        """
        SELECT w.id, w.word, w.translation, w.transcription, w.audio, w.description, w.cefrLevel,
               p.trainTotal, p.mistakeTotal, p.completed, p.updatedAt
        FROM word_progress_info AS p JOIN word_item_data AS w ON w.id = p.wordId
        WHERE p.completed = :completed
        ORDER BY p.updatedAt DESC, w.id DESC
        """
    )
    suspend fun getWordsWithProgress(completed: Boolean): List<WordWithProgressRow>

    @Query(
        """
        SELECT w.id, w.word, w.translation, w.transcription, w.audio, w.description, w.cefrLevel,
               COALESCE(p.trainTotal, 0) AS trainTotal, COALESCE(p.mistakeTotal, 0) AS mistakeTotal,
               COALESCE(p.completed, 0) AS completed, COALESCE(p.updatedAt, 0) AS updatedAt
        FROM word_item_data AS w LEFT JOIN word_progress_info AS p ON p.wordId = w.id
        WHERE w.id IN (:wordIds)
        """
    )
    suspend fun getWordsWithProgress(wordIds: List<Int>): List<WordWithProgressRow>

    /** In-progress words that need practice most: fewest correct answers first. */
    @Query(
        """
        SELECT wordId FROM word_progress_info WHERE completed = 0
        ORDER BY (trainTotal - mistakeTotal) ASC, updatedAt ASC LIMIT :count
        """
    )
    suspend fun getInProgressWordIdsForPractice(count: Int): List<Int>

    @Query("SELECT wordId FROM word_progress_info WHERE completed = 1 ORDER BY updatedAt ASC LIMIT :count")
    suspend fun getCompletedWordIdsForPractice(count: Int): List<Int>

    // --- main screen
    @Query("SELECT * FROM words_offset_info WHERE wordsPackId = (SELECT MIN(wordsPackId) FROM words_offset_info) ORDER BY lowerOffset")
    suspend fun getOffsets(): List<WordsOffsetInfo>

    /** Words of a vocabulary level (by text) that the user has not learned yet and that can be shown (translation). */
    @Query(
        """
        SELECT * FROM word_item_data
        WHERE word IN (:words) AND translation IS NOT NULL AND translation <> ''
          AND id NOT IN (SELECT wordId FROM word_progress_info WHERE completed = 1)
        ORDER BY id
        """
    )
    suspend fun getUnlearnedWordsByText(words: List<String>): List<WordItemData>

    @Query("SELECT * FROM words_category_info ORDER BY position, id")
    suspend fun getCategories(): List<WordsCategoryInfo>

    @Query("SELECT * FROM words_build_in_pack_info_info ORDER BY wordsCategoryInfoId, position, id")
    suspend fun getBuiltInPacks(): List<WordsBuildInPackInfoInfo>

    @Query("SELECT * FROM words_build_in_pack_info_info WHERE id = :packId")
    suspend fun getBuiltInPack(packId: Int): WordsBuildInPackInfoInfo?

    @Query(
        """
        SELECT i.packId AS packId, COUNT(*) AS total,
               SUM(CASE WHEN p.completed = 1 THEN 1 ELSE 0 END) AS completed,
               SUM(CASE WHEN p.wordId IS NOT NULL AND p.completed = 0 THEN 1 ELSE 0 END) AS inProgress
        FROM words_built_in_pack_item_info AS i
        LEFT JOIN word_progress_info AS p ON p.wordId = i.wordId
        GROUP BY i.packId
        """
    )
    suspend fun getBuiltInPackProgress(): List<WordsPackProgressRow>

    @Query("SELECT wordId FROM words_built_in_pack_item_info WHERE packId = :packId ORDER BY position, id")
    suspend fun getBuiltInPackWordIds(packId: Int): List<Int>

    @Query("SELECT * FROM words_built_in_pack_item_info WHERE packId = :packId ORDER BY position, id")
    suspend fun getBuiltInPackItemInfos(packId: Int): List<WordsBuiltInPackItemInfo>

    // --- user collections
    @Query("SELECT * FROM words_user_pack_info_info ORDER BY id")
    suspend fun getUserPacks(): List<WordsUserPackInfoInfo>

    @Query("SELECT * FROM words_user_pack_info_info WHERE id = :packId")
    suspend fun getUserPack(packId: Int): WordsUserPackInfoInfo?

    @Query("UPDATE words_user_pack_info_info SET title = :title, emoji = :emoji WHERE id = :packId")
    suspend fun updateUserPack(packId: Int, title: String, emoji: String): Int

    /** User pack ids start at 1,000,000 so they never collide with built-in pack ids in words_pack_item_map. */
    @Query("SELECT MAX(COALESCE(MAX(id), 0), 999999) + 1 FROM words_user_pack_info_info")
    suspend fun getNextLocalUserPackId(): Int

    @Query("SELECT wordId FROM words_pack_item_map WHERE packId = :packId ORDER BY id DESC")
    suspend fun getUserPackWordIds(packId: Int): List<Int>

    @Query("SELECT COUNT(*) FROM words_pack_item_map WHERE packId = :packId AND wordId = :wordId")
    suspend fun countUserPackWord(packId: Int, wordId: Int): Int

    @Query("DELETE FROM words_pack_item_map WHERE packId = :packId")
    suspend fun deleteUserPackWords(packId: Int)

    // --- favorites
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun saveFavorite(entity: WordsFavoriteInfo)

    @Query("DELETE FROM words_favorite_info WHERE wordId = :wordId")
    suspend fun deleteFavorite(wordId: Int): Int

    @Query("SELECT wordId FROM words_favorite_info ORDER BY createdAt DESC, wordId DESC")
    suspend fun getFavoriteWordIds(): List<Int>
}

/** Word joined with its local progress (all-zero progress when the word was never practised). */
data class WordWithProgressRow(
    val id: Int,
    val word: String,
    val translation: String?,
    val transcription: String?,
    val audio: String?,
    val description: String?,
    val cefrLevel: String?,
    val trainTotal: Int,
    val mistakeTotal: Int,
    val completed: Boolean,
    val updatedAt: Long,
) {
    val descriptionList: List<String>
        get() = description?.split(",")?.map { it.trim() }?.filter { it.isNotEmpty() }.orEmpty()
}

data class WordsPackProgressRow(
    val packId: Int,
    val total: Int,
    val completed: Int,
    val inProgress: Int,
)