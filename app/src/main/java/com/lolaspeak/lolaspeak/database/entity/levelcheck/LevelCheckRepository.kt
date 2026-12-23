package com.lolaspeak.lolaspeak.database.entity.levelcheck

import com.google.gson.Gson
import com.lolaspeak.lolaspeak.database.BackendDatabase

/** One question of the level check (asset_json level_check/questions.json). */
data class LevelCheckQuestion(
    val id: Int,
    /** REPLY / COMPLETE / MEANING (a key of [LevelCheckContent.types]). */
    val type: String,
    /** A1 .. B2: how hard the question is. */
    val cefr: String,
    val prompt: String,
    val options: List<String>,
    /** Index of the right option in [options]. */
    val answer: Int,
)

data class LevelCheckContent(
    /** Question type -> the instruction shown above the question. */
    val types: Map<String, String>,
    val questions: List<LevelCheckQuestion>,
)

/**
 * The level check ("Welcome! Let's confirm your level") without the server: the questions are the asset_json
 * row level_check/questions.json (migration 18 -> 19, tools/level_check/build_level_check.py); every run is kept
 * in the table level_check_result.
 */
class LevelCheckRepository(private val db: BackendDatabase) {

    private val gson = Gson()

    suspend fun getContent(): LevelCheckContent {
        val json = db.assetJsonDao().get(QUESTIONS) ?: throw IllegalStateException("$QUESTIONS is not in asset_json")
        return gson.fromJson(json, LevelCheckContent::class.java)
    }

    /** Saves a run (new when [LevelCheckResultRow.id] is 0); returns its id. */
    suspend fun saveResult(row: LevelCheckResultRow): Long = db.levelCheckResultDao().save(row)

    /** The most recent run, or null when the level check was never started. */
    suspend fun getLatestResult(): LevelCheckResultRow? = db.levelCheckResultDao().latest()

    companion object {
        const val QUESTIONS = "level_check/questions.json"
    }
}
