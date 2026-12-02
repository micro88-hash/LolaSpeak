package com.lolaspeak.lolaspeak.database.entity.words

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

/**
 * Local per-word learning progress (replaces the server-side word progress when USE_WORDS_DB is on).
 *
 * A word is "in progress" once it has a row here and "completed" when it has been answered
 * correctly [WordsRepository.SUCCESS_TRAIN_COUNT] times.
 */
@Entity(
    tableName = "word_progress_info",
    indices = [Index("completed")]
)
data class WordProgressInfo(
    @PrimaryKey
    val wordId: Int,
    val trainTotal: Int = 0,
    val mistakeTotal: Int = 0,
    val completed: Boolean = false,
    val createdAt: Long = 0L,
    val updatedAt: Long = 0L,
) {
    val successTotal: Int get() = (trainTotal - mistakeTotal).coerceAtLeast(0)
}
