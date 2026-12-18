package com.lolaspeak.lolaspeak.offlinespeech

import android.util.Log
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.lolaspeak.lolaspeak.services.offlinespeech.LocalGrammarCompare
import com.lolaspeak.lolaspeak.services.tutor.OfflineTutor
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith

/** The offline AI Speaking partner (LolaSpeak Tutor engine) on the device. */
@RunWith(AndroidJUnit4::class)
class OfflineTutorTest {

    private val context = InstrumentationRegistry.getInstrumentation().targetContext

    private val db = com.lolaspeak.lolaspeak.database.BackendDatabase.getInstance(context).openHelper.readableDatabase

    /** AI Speaking item ids that have a role play in the tutor_scenario table. */
    private fun itemIds(): List<Int> =
        db.query("SELECT id FROM tutor_scenario WHERE id LIKE 'lola.%' ORDER BY position").use { c ->
            buildList { while (c.moveToNext()) add(c.getString(0).removePrefix("lola.").toInt()) }
        }

    private fun count(table: String) = db.query("SELECT COUNT(*) FROM `$table`").use { it.moveToFirst(); it.getInt(0) }

    @Test
    fun contentIsInTheDb() {
        val counts = listOf("tutor_topic", "tutor_scenario", "tutor_question", "tutor_template", "tutor_intent",
            "tutor_entity_category", "tutor_entity", "tutor_vocabulary", "tutor_grammar_rule", "tutor_grammar_pattern",
            "tutor_lexicon", "tutor_info").associateWith { count(it) }
        Log.i(TAG, "tutor tables: $counts")
        assertTrue(counts.values.all { it > 0 })
        assertEquals(266, itemIds().size)
    }

    @Test
    fun vectorCacheIsSavedInTheDb() = runBlocking {
        OfflineTutor.contentProblems(context) // engine loaded
        val rows = count("tutor_vector_cache")
        Log.i(TAG, "tutor_vector_cache rows: $rows")
        assertTrue("sentence vectors should be cached in the DB", rows >= 1)
    }

    @Test
    fun contentLoadsWithoutProblems() = runBlocking {
        val t0 = System.currentTimeMillis()
        val problems = OfflineTutor.contentProblems(context)
        Log.i(TAG, "engine ready in ${System.currentTimeMillis() - t0} ms, problems=${problems.size} ${problems.take(5)}")
        assertTrue("content problems: ${problems.take(10)}", problems.isEmpty())
    }

    @Test
    fun everyAiSpeakingItemStartsWithItsOpeningLine() = runBlocking {
        val all = itemIds()
        var checked = 0
        for (itemId in all) {
            assertTrue("no scenario for $itemId", OfflineTutor.hasScenario(context, itemId))
            val opening = db.query("SELECT aiMessage FROM private_free_speaking_item_ai_content WHERE itemId = ? ORDER BY msgPos LIMIT 1", arrayOf(itemId))
                .use { c -> if (c.moveToFirst()) c.getString(0) else null }
            val turn = OfflineTutor.start(context, itemId, "INTERMEDIATE")
            if (opening != null) assertEquals("item $itemId", opening.trim(), turn.text.trim())
            checked++
        }
        Log.i(TAG, "$checked role plays start with their opening line")
        assertEquals(all.size, checked)
    }

    @Test
    fun rolePlayConversations() = runBlocking {
        val scripts = mapOf(
            41 to listOf("I want a cheeseburger and fries, please.", "A large cola, please.", "No, thank you. That's all."),
            1 to listOf("I usually order a latte with oat milk.", "I go to the cafe near my office every morning.", "Yes, I like it a lot."),
            9 to listOf("I worked as a sales manager for three years.", "I like working with people.", "I want to grow in marketing."),
            3 to listOf("We should see a show first!", "I love magic shows.", "Maybe on Saturday night."),
        )
        for ((itemId, answers) in scripts) {
            var turn = OfflineTutor.start(context, itemId, "INTERMEDIATE")
            val log = StringBuilder("item $itemId\n  Lola: ${turn.text}\n")
            for (answer in answers) {
                val t0 = System.currentTimeMillis()
                turn = OfflineTutor.reply(context, turn.stateJson, answer, "INTERMEDIATE")
                log.append("  You:  $answer\n  Lola: ${turn.text}  (${System.currentTimeMillis() - t0} ms)\n")
                assertTrue("empty reply for item $itemId", turn.text.isNotBlank())
            }
            Log.i(TAG, log.toString())
        }
    }

    /** The app's own AI Speaking flow: BackendService -> SpeakRepository -> offline tutor (offline mode, local DB). */
    @Test
    fun aiSpeakingChatThroughTheApp() = runBlocking {
        assertTrue("run with offline mode on", com.lolaspeak.lolaspeak.networking.OfflineMode.enabled)
        com.lolaspeak.lolaspeak.services.offlinespeech.SherpaOnnxSpeech.install(context)
        val service = com.lolaspeak.lolaspeak.networking.NetworkApi.INSTANCE.service
        val itemId = 41 // "Fast Food Order"
        service.deleteFreeSpeakingChat(itemId, 0)
        val details = service.getFreeSpeakingChatDetails(itemId, 0)
        val first = details.messages.last()
        Log.i(TAG, "chat ${details.chatId}: Lola: ${first.message}  [task: ${details.task}]")
        assertTrue(first.message.startsWith("Welcome! What would you like to order today?"))
        var completed = false
        for (answer in listOf("I want a cheeseburger and fries, please.", "I would like a large cola with ice.",
            "No thanks, that is all for today.", "Yes, I want to pay by card please.", "Thank you, have a nice day!")) {
            val grammar = com.lolaspeak.lolaspeak.services.grammar.GrammarService()
                .recognizeGrammar(answer, null, true, details.task)
            val response = service.saveFreeSpeakingProgress(
                com.lolaspeak.lolaspeak.modules.chatpractice.model.FreeSpeakingChatProgressRequestParams(
                    chatId = details.chatId, audioPath = "", videoPath = "", previewPath = "",
                    recognizedString = answer, grammarResult = grammar, quality = 100f,
                ),
            )
            Log.i(TAG, "  You:  $answer  (grammar ok=${grammar.isCorrectGrammar}, goal=${grammar.goalCompleted})\n" +
                "  Lola: ${response.message?.message}  [task: ${response.task}] tasks ${response.totalTasksCompleted}/${response.totalTasks} completed=${response.completed}")
            assertTrue(!response.message?.message.isNullOrBlank())
            completed = response.completed
            if (completed) break
        }
        assertTrue("chat should complete after its tasks", completed)
    }

    @Test
    fun grammarCorrections() = runBlocking {
        val cases = listOf("i want make ai", "She go to school every day.", "I have went to London last year.", "I am agree with you.")
        for (text in cases) {
            val t0 = System.currentTimeMillis()
            val c = OfflineTutor.checkGrammar(context, text, "INTERMEDIATE")
            Log.i(TAG, "grammar '$text' -> '${c?.corrected}' / natural '${c?.natural}' " +
                "issues=${c?.issues?.map { it.ruleId }} (${System.currentTimeMillis() - t0} ms)")
            assertNotNull("no correction for '$text'", c)
            val result = LocalGrammarCompare.fromCorrection(text, c!!.corrected, c.natural, null, true, "goal")
            assertTrue(!result.isCorrectGrammar && result.correctedSentence == c.corrected && result.nativeness != null)
        }
        assertEquals(null, OfflineTutor.checkGrammar(context, "I usually order a latte with oat milk.", "INTERMEDIATE"))
    }

    private companion object {
        const val TAG = "LolaTutorTest"
    }
}
