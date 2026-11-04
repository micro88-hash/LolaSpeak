package com.lolaspeak.lolaspeak.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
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
}