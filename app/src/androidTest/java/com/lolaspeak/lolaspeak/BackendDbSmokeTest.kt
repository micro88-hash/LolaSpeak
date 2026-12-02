package com.lolaspeak.lolaspeak

import android.util.Log
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.lolaspeak.lolaspeak.database.BackendDatabase
import com.lolaspeak.lolaspeak.database.entity.grammar.GrammarRepository
import com.lolaspeak.lolaspeak.database.entity.speak.SpeakRepository
import com.lolaspeak.lolaspeak.database.entity.words.WordsRepository
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith

/**
 * Smoke test for the local backend DB (USE_DB / USE_SPEAK_DB = true).
 * Requires db/backend.db pushed to
 * /sdcard/Android/data/com.lolaspeak.lolaspeak/files/database/backend.db
 */
@RunWith(AndroidJUnit4::class)
class BackendDbSmokeTest {

    private val tag = "BackendDbSmoke"

    @Test
    fun allDbReadPathsWork() = runBlocking {
        val ctx = InstrumentationRegistry.getInstrumentation().targetContext
        val file = BackendDatabase.getDatabaseFile(ctx)
        assertTrue("DB file missing: ${file.absolutePath}", file.exists())

        val db = BackendDatabase.getInstance(ctx)
        // Forces migration + Room schema validation.
        val sql = db.openHelper.writableDatabase
        Log.i(tag, "Opened DB version=${sql.version}")

        fun firstInt(q: String): Int? =
            sql.query(q).use { c -> if (c.moveToFirst() && !c.isNull(0)) c.getInt(0) else null }

        fun firstPair(q: String): Pair<Int, Int>? =
            sql.query(q).use { c -> if (c.moveToFirst()) c.getInt(0) to c.getInt(1) else null }

        val grammar = GrammarRepository(db)
        val speak = SpeakRepository(db)
        val words = WordsRepository(db)

        val results = linkedMapOf<String, String>()
        suspend fun check(name: String, block: suspend () -> Any?) {
            results[name] = try {
                val r = block()
                "OK" + (r?.toString()?.take(120)?.let { " -> $it" } ?: "")
            } catch (t: Throwable) {
                Log.e(tag, "FAIL $name", t)
                "FAIL ${t.javaClass.simpleName}: ${t.message?.take(300)}"
            }
        }

        // Grammar (USE_GRAMMAR_DB)
        check("grammar.getGrammarProgramAll") { grammar.getGrammarProgramAll() }
        firstPair("SELECT exerciseId, programId FROM grammar_program_practice WHERE exerciseType='THEORY' LIMIT 1")?.let { (id, p) ->
            check("grammar.getGrammarTheoryByIdAndProgramId($id,$p)") { grammar.getGrammarTheoryByIdAndProgramId(id, p) }
            check("grammar.getGrammarTheoryById($id)") { grammar.getGrammarTheoryById(id) }
        }
        firstPair("SELECT exerciseId, programId FROM grammar_program_practice WHERE exerciseType='TOPIC' LIMIT 1")?.let { (id, p) ->
            check("grammar.getGrammarTopicByIdAndProgramId($id,$p)") { grammar.getGrammarTopicByIdAndProgramId(id, p) }
        }
        firstPair("SELECT exerciseId, programId FROM grammar_program_practice WHERE exerciseType='SPEAKING' LIMIT 1")?.let { (id, p) ->
            check("grammar.getGrammarSpeaking($id,$p)") { grammar.getGrammarSpeaking(id, p) }
        }

        // Courses / episodes (USE_COURSES_DB)
        check("speak.getCourses") { speak.getCourses() }
        firstInt("SELECT id FROM courses LIMIT 1")?.let { id -> check("speak.getCourse($id)") { speak.getCourse(id) } }
        firstInt("SELECT id FROM episode_info LIMIT 1")?.let { id ->
            check("speak.getEpisode($id)") { speak.getEpisode(id) }
            check("speak.getEpisodeInfoData($id)") { speak.getEpisodeInfoData(id) }
            check("speak.getEpisodeTips($id)") { speak.getEpisodeTips(id) }
            check("speak.getPhrasesByEpisode($id)") { speak.getPhrasesByEpisode(id) }
        }
        check("speak.getPhrasePacks") { speak.getPhrasePacks() }

        // Speak / chats / free speaking / journey (USE_SPEAK_DB)
        check("speak.getSpeakData") { speak.getSpeakData() }
        check("speak.getReadingChats") { speak.getReadingChats() }
        check("speak.getFreeSpeakingByTopics") { speak.getFreeSpeakingByTopics() }
        check("speak.getFreeSpeakingProgram") { speak.getFreeSpeakingProgram() }
        firstInt("SELECT id FROM free_speaking_category_info LIMIT 1")?.let { id ->
            check("speak.getFreeSpeakingCategoryTopics($id)") { speak.getFreeSpeakingCategoryTopics(id) }
        }
        check("speak.getJourneysV2") { speak.getJourneysV2() }
        check("speak.getJourneysV4") { speak.getJourneysV4() }
        check("speak.getJourneysSections") { speak.getJourneysSections() }
        check("speak.getJourneyFlowVersion") { speak.getJourneyFlowVersion() }
        check("speak.getJourneyItemTypes") { speak.getJourneyItemTypes() }

        // Words (USE_WORDS_DB / USE_SPEAK_DB)
        check("words.getWordsData") { words.getWordsData() }
        check("words.getWordsCollectionsData") { words.getWordsCollectionsData() }
        check("words.getWordsUpdateData") { words.getWordsUpdateData() }
        check("words.getFavoriteWordsPack") { words.getFavoriteWordsPack(null) }
        check("words.getCompletedWords") { words.getCompletedWords(null) }
        check("words.getInProgressWords") { words.getInProgressWords(null) }
        firstInt("SELECT id FROM words_build_in_pack_info_info LIMIT 1")?.let { id ->
            check("words.getBuiltInWordsPack($id)") { words.getBuiltInWordsPack(id, null) }
        }
        check("words.getWordsToLearn") { words.getWordsToLearn(0, null) }

        results.forEach { (k, v) -> Log.i(tag, "RESULT $k: $v") }
        val failed = results.filterValues { it.startsWith("FAIL") }
        assertTrue(
            "${failed.size}/${results.size} DB calls failed:\n" +
                failed.entries.joinToString("\n") { "${it.key}: ${it.value}" },
            failed.isEmpty()
        )
    }
}
