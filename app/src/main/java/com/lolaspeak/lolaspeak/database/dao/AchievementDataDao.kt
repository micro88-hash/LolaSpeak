package com.lolaspeak.lolaspeak.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.lolaspeak.lolaspeak.database.entity.achievements.AchievementLevelInfo
import com.lolaspeak.lolaspeak.database.entity.achievements.AchievementProgressInfo

@Dao
interface AchievementDataDao {

    @Query("SELECT * FROM achievement_level_info ORDER BY type, level")
    suspend fun getLevels(): List<AchievementLevelInfo>

    @Query("SELECT * FROM achievement_progress_info WHERE type = :type")
    suspend fun getProgress(type: String): AchievementProgressInfo?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveProgress(entity: AchievementProgressInfo)

    // --- progress sources

    @Query("SELECT COUNT(*) FROM word_progress_info WHERE completed = 1")
    suspend fun countLearnedWords(): Int

    @Query("SELECT COUNT(DISTINCT phraseId) FROM pronunciation_progress")
    suspend fun countPronouncedPhrases(): Int

    @Query(
        """
        SELECT (SELECT COUNT(*) FROM free_speaking_item_progress WHERE completed = 1)
             + (SELECT COUNT(*) FROM reading_chat_preview_progress WHERE completed = 1)
        """
    )
    suspend fun countCompletedSpeakings(): Int

    @Query("SELECT COUNT(*) FROM words_favorite_info")
    suspend fun countFavoriteWords(): Int
}
