package com.lolaspeak.lolaspeak

import android.util.Log
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.lolaspeak.lolaspeak.database.BackendDatabase
import com.lolaspeak.lolaspeak.database.entity.speak.SpeakRepository
import com.lolaspeak.lolaspeak.database.entity.words.WordsRepository
import com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeRequest
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith

/**
 * Read paths of the local Words + Journey engine (USE_DB = true). Results are logged under "WordsJourneyDb".
 * Requires the v6 backend.db in /sdcard/Android/data/com.lolaspeak.lolaspeak/files/database/.
 */
@RunWith(AndroidJUnit4::class)
class WordsJourneyDbTest {

    private val tag = "WordsJourneyDb"

    @Test
    fun wordsAndJourneyReadPaths(): Unit = runBlocking {
        val ctx = InstrumentationRegistry.getInstrumentation().targetContext
        val db = BackendDatabase.getInstance(ctx)
        val words = WordsRepository(db)
        val speak = SpeakRepository(db)

        val failures = mutableListOf<String>()
        suspend fun check(name: String, block: suspend () -> Any?) {
            try {
                val r = block()
                Log.i(tag, "OK $name -> ${r?.toString()?.take(300)}")
            } catch (t: Throwable) {
                Log.e(tag, "FAIL $name", t)
                failures += "$name: ${t.javaClass.simpleName}: ${t.message}"
            }
        }

        check("words.getWordsData") { words.getWordsData() }
        check("words.getWordsUpdateData") { words.getWordsUpdateData() }
        check("words.getWordsCollectionsData") { words.getWordsCollectionsData() }
        check("words.getWordsToLearn") { words.getWordsToLearn(0, null) }
        check("words.getCompletedWords") { words.getCompletedWords(null) }
        check("words.getInProgressWords") { words.getInProgressWords(null) }
        check("words.getFavoriteWordsPack") { words.getFavoriteWordsPack(null) }
        check("words.startWordsPractice(default)") { words.startWordsPractice(WordsPracticeRequest()) }
        check("words.startWordsPractice(null)") { words.startWordsPractice(null) }

        check("journey.getJourneyFlowVersion") { speak.getJourneyFlowVersion() }
        check("journey.getJourneysV4") { speak.getJourneysV4() }
        check("journey.getJourneysV4(86)") { speak.getJourneysV4(86) }
        check("journey.getJourneysV2") { speak.getJourneysV2().journeySections.size }
        check("journey.getJourneysSections") { speak.getJourneysSections() }
        check("journey.getJourneyItemTypes") { speak.getJourneyItemTypes() }
        check("journey.getJourneyWordsToLearn(1228)") { speak.getJourneyWordsToLearn(1228) }
        check("journey.getJourneyWordsPracticeData(1230)") { speak.getJourneyWordsPracticeData(1230).data.size }

        assertTrue(failures.joinToString("\n"), failures.isEmpty())
    }
}
