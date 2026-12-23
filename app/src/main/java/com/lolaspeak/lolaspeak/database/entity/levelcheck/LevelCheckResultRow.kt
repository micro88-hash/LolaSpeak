package com.lolaspeak.lolaspeak.database.entity.levelcheck

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * One run of the level check ("Welcome! Let's confirm your level", LevelCheckActivity), table
 * `level_check_result` (DB v19). The row is created when the first question is shown and updated after every
 * answer; the run ends [STATUS_COMPLETED] (all questions answered) or [STATUS_SKIPPED] (closed before the end).
 * Times are epoch milliseconds.
 *
 * Answers are JSON: `[{"question":1,"answer":"I'm good, thanks!","correct":true,"flagged":false}]`
 * ("answer" is null for "I don't know").
 */
@Entity(tableName = "level_check_result")
data class LevelCheckResultRow(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    @ColumnInfo(name = "started_at") val startedAt: Long,
    @ColumnInfo(name = "finished_at") val finishedAt: Long? = null,
    @ColumnInfo(name = "status") val status: String = STATUS_STARTED,
    /** The level the user chose in "What's your English level?" (ZERO / BEGINNER / INTERMEDIATE / ADVANCED). */
    @ColumnInfo(name = "declared_level") val declaredLevel: String? = null,
    @ColumnInfo(name = "correct") val correct: Int = 0,
    @ColumnInfo(name = "total") val total: Int = 0,
    /** CEFR level of the result (A1 .. C1); null until the run is completed. */
    @ColumnInfo(name = "cefr_level") val cefrLevel: String? = null,
    /** The English level the app was set to (BEGINNER / INTERMEDIATE / ADVANCED); null until completed. */
    @ColumnInfo(name = "app_level") val appLevel: String? = null,
    @ColumnInfo(name = "answers") val answers: String? = null,
) {
    companion object {
        const val STATUS_STARTED = "started"
        const val STATUS_COMPLETED = "completed"
        const val STATUS_SKIPPED = "skipped"
    }
}
