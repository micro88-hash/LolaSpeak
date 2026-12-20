package com.lolaspeak.lolaspeak.database.entity.languagetest

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * One run of the English test ("Test Your English": vocabulary, grammar and lexical parts), table
 * `language_test_result` (DB v16). The row is written when the vocabulary part ends and updated as the
 * grammar and lexical parts are completed or skipped. Times are epoch milliseconds.
 *
 * Status of the grammar / lexical part: [STATUS_NOT_TAKEN] (test closed before it, or a short test without
 * it), [STATUS_SKIPPED] or [STATUS_COMPLETED]. Answers are JSON: vocabulary `[{"word":id,"know":bool}]`,
 * grammar / lexical `{"questionId":correct}`.
 */
@Entity(tableName = "language_test_result")
data class LanguageTestResultRow(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    @ColumnInfo(name = "started_at") val startedAt: Long,
    @ColumnInfo(name = "updated_at") val updatedAt: Long,

    // vocabulary: words the user knows, and the estimate shown on "Word selection complete!"
    @ColumnInfo(name = "vocab_known_words") val vocabKnownWords: Int = 0,
    @ColumnInfo(name = "vocab_total_words") val vocabTotalWords: Int = 0,
    /** Estimated vocabulary size (e.g. 3500); null when too few words were selected (no result shown). */
    @ColumnInfo(name = "vocab_estimate") val vocabEstimate: Int? = null,
    @ColumnInfo(name = "vocab_next_milestone") val vocabNextMilestone: Int? = null,
    @ColumnInfo(name = "vocab_answers") val vocabAnswers: String? = null,

    // grammar: correct answers and CEFR level (e.g. B1, next B2)
    @ColumnInfo(name = "grammar_status") val grammarStatus: String = STATUS_NOT_TAKEN,
    @ColumnInfo(name = "grammar_correct") val grammarCorrect: Int? = null,
    @ColumnInfo(name = "grammar_total") val grammarTotal: Int? = null,
    @ColumnInfo(name = "grammar_level") val grammarLevel: String? = null,
    @ColumnInfo(name = "grammar_next_level") val grammarNextLevel: String? = null,
    @ColumnInfo(name = "grammar_answers") val grammarAnswers: String? = null,

    // lexical: correct answers, accuracy %, time and "better than X% of learners"
    @ColumnInfo(name = "lex_status") val lexStatus: String = STATUS_NOT_TAKEN,
    @ColumnInfo(name = "lex_correct") val lexCorrect: Int? = null,
    @ColumnInfo(name = "lex_total") val lexTotal: Int? = null,
    @ColumnInfo(name = "lex_quality") val lexQuality: Int? = null,
    @ColumnInfo(name = "lex_seconds") val lexSeconds: Int? = null,
    /** 97 / 89 / 79 / 69 (%), or null when the time was too slow for a comparison. */
    @ColumnInfo(name = "lex_better_than") val lexBetterThan: Int? = null,
    @ColumnInfo(name = "lex_answers") val lexAnswers: String? = null,
) {
    companion object {
        const val STATUS_NOT_TAKEN = "not_taken"
        const val STATUS_SKIPPED = "skipped"
        const val STATUS_COMPLETED = "completed"
    }
}
