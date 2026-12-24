package com.lolaspeak.lolaspeak.database.entity.languagetest

import com.google.gson.Gson
import com.google.gson.JsonObject
import com.google.gson.JsonParser
import com.lolaspeak.lolaspeak.database.BackendDatabase
import com.lolaspeak.lolaspeak.database.entity.appstate.AppStateInfo
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.GrammarTestDataResponse
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.LexicalTestDataResponse
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.VocabularyTestDataResponse
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.VocabularyTestResult
import java.util.Locale

/**
 * The English test ("Test Your English": vocabulary, grammar and lexical tests) without the server.
 *
 * The three server answers (GET /api/v1/vocab_test, /api/v1/grammar-test, /api/v1/lex-test) are stored in the
 * table asset_json (rows language_test/..., migration 14 -> 15, tools/language_test/build_language_test.py),
 * their images are bundled app assets. The vocabulary test answers (POST /api/v1/vocab_test) are kept in
 * app_state_info; the full result of every run (vocabulary estimate, grammar level, lexical score) in the
 * table language_test_result.
 */
class LanguageTestRepository(private val db: BackendDatabase) {

    private val gson = Gson()

    suspend fun getVocabularyTestData(): VocabularyTestDataResponse =
        gson.fromJson(document(VOCAB_TEST), VocabularyTestDataResponse::class.java)

    /** Picture questions are shown in the app language when a translation exists (as on the website). */
    suspend fun getGrammarTestData(): GrammarTestDataResponse {
        val json = JsonParser.parseString(document(GRAMMAR_TEST)).asJsonObject
        json.getAsJsonArray("grammar_test").forEach { item ->
            val question = item.asJsonObject
            localized(question, "translations")?.let { question.addProperty("question", it) }
        }
        return gson.fromJson(json, GrammarTestDataResponse::class.java)
    }

    /** Question titles in the app language when a translation exists. */
    suspend fun getLexicalTestData(): LexicalTestDataResponse {
        val json = JsonParser.parseString(document(LEX_TEST)).asJsonObject
        json.getAsJsonArray("data").forEach { item ->
            val question = item.asJsonObject
            localized(question, "localized_title")?.let { question.addProperty("title", it) }
        }
        return gson.fromJson(json, LexicalTestDataResponse::class.java)
    }

    suspend fun saveVocabularyTestResult(result: VocabularyTestResult) {
        db.appStateDao().put(AppStateInfo(KEY_VOCAB_TEST_RESULT, gson.toJson(result)))
    }

    /** Saves a test run (new when [LanguageTestResultRow.id] is 0); returns its id. */
    suspend fun saveTestResult(row: LanguageTestResultRow): Long = db.languageTestResultDao().save(row)

    /** The most recent test run, or null when the test was never taken. */
    suspend fun getLatestTestResult(): LanguageTestResultRow? = db.languageTestResultDao().latest()

    private suspend fun document(name: String): String =
        db.assetJsonDao().get(name) ?: throw IllegalStateException("$name is not in asset_json")

    /** Text of [field] (a language -> text map) for the app language; null for English or a missing one. */
    private fun localized(item: JsonObject, field: String): String? {
        val language = Locale.getDefault().language
        if (language == "en") return null
        val texts = item.get(field)?.takeIf { it.isJsonObject }?.asJsonObject ?: return null
        val text = texts.get(language)?.takeIf { it.isJsonPrimitive }?.asString
        return text?.takeIf { it.isNotBlank() }
    }

    companion object {
        const val VOCAB_TEST = "language_test/vocab_test.json"
        const val GRAMMAR_TEST = "language_test/grammar_test.json"
        const val LEX_TEST = "language_test/lex_test.json"
        const val KEY_VOCAB_TEST_RESULT = "vocab_test_result"
    }
}
