package com.lolaspeak.lolaspeak.services.tutor

import android.content.Context
import android.util.Log
import com.lolaspeak.lolaspeak.services.obb.ObbAssets
import com.lolaspeak.engine.bridge.EngineConfig
import com.lolaspeak.engine.bridge.EngineHost
import com.lolaspeak.lolaspeak.database.BackendDatabase
import com.lolaspeak.lolaspeak.database.entity.tutor.TutorContentLoader
import com.lolaspeak.lolaspeak.database.entity.tutor.TutorCustomContent
import com.lolaspeak.engine.dialogue.LearnerContext
import com.lolaspeak.engine.dialogue.SessionParams
import com.lolaspeak.engine.dialogue.SessionState
import com.lolaspeak.engine.dialogue.TurnResult
import com.lolaspeak.engine.grammar.GrammarCorrection
import com.lolaspeak.engine.model.CefrLevel
import com.lolaspeak.engine.model.CorrectionFrequency
import com.lolaspeak.engine.model.EngineSettings
import com.lolaspeak.engine.onnx.OrtOnnxFactory
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import java.io.File

/**
 * LolaSpeak's offline AI Speaking partner and grammar checker: the LolaSpeak Tutor conversation engine
 * (AI_chatting/lola_chatting, Kotlin engine) running in-process. No language model and no server: replies come
 * from authored content (question banks, 10k templates, entity follow-ups); grammar = rules + T5-small model.
 *
 * Content: the tutor_* tables of the local DB (v13; tutor content + one scenario per AI Speaking item,
 * "lola.<itemId>", built by tools/tutor/build_tutor_content.py), read by TutorContentLoader; the sentence vectors
 * the engine computes are cached in tutor_vector_cache. Models: assets/tutor/models (MiniLM sentence encoder,
 * T5 grammar model), copied to app storage once per install because ONNX Runtime reads files.
 *
 * The engine is stateless: every turn returns the new [SessionState], which the caller stores (JSON).
 */
object OfflineTutor {

    private const val TAG = "LolaTutor"
    private const val ASSET_ROOT = "tutor"
    private val mutex = Mutex()
    @Volatile private var host: EngineHost? = null

    class Turn(val text: String, val stateJson: String, val correction: GrammarCorrection?, val ended: Boolean)

    /** LolaSpeak level (BEGINNER / INTERMEDIATE / ADVANCED) -> CEFR level of the tutor. */
    fun cefr(level: String?): CefrLevel = when (level?.uppercase()) {
        "BEGINNER" -> CefrLevel.A2
        "ADVANCED" -> CefrLevel.C1
        else -> CefrLevel.B1
    }

    private fun context(level: String?, frequency: CorrectionFrequency = CorrectionFrequency.MEDIUM) =
        LearnerContext(settings = EngineSettings(level = cefr(level), correctionFrequency = frequency))

    /** Loads content + models once (first call takes a few seconds; call [warmUp] early). */
    private suspend fun host(context: Context): EngineHost = host ?: mutex.withLock {
        host ?: withContext(Dispatchers.IO) { load(context.applicationContext) }.also { host = it }
    }

    private suspend fun load(context: Context): EngineHost {
        val t0 = System.currentTimeMillis()
        val base = File(context.filesDir, ASSET_ROOT)
        // the ONNX models come from the OBB: extracted once per version of the OBB (ONNX Runtime reads files)
        File(base, "content").deleteRecursively()  // content files of older versions (content is in the DB now)
        File(base, "models/${EngineHost.CACHE_FILE}").delete()  // old file cache (vectors are in the DB now)
        ObbAssets.ensureExtracted(context, "$ASSET_ROOT/models/")
        Log.d(TAG, "tutor models ready in ${System.currentTimeMillis() - t0} ms")
        // content: the tutor_* tables of the local DB (v13)
        val loader = TutorContentLoader(BackendDatabase.getInstance(context))
        check(loader.hasContent()) { "tutor content tables are empty" }
        // your own templates / questions (docs/AI_CHAT_CONTENT.md) on top of the DB content
        val custom = TutorCustomContent.parse(TutorCustomContent.files(context))
        val (content, stats) = loader.load(custom)
        Log.d(TAG, "tutor content from DB + ${custom.size} custom files: $stats")
        val config = EngineConfig(
            contentDir = "",  // not used: content comes from the DB
            modelsDir = File(base, "models").absolutePath,
            cacheDir = File(base, "models").absolutePath,
            threads = if (Runtime.getRuntime().availableProcessors() >= 8) 4 else 2,
        )
        val engine = EngineHost.create(OrtOnnxFactory, config, content, loader.vectorCache())
        val info = engine.info
        if (info.contentProblems.isNotEmpty()) Log.w(TAG, "content problems: ${info.contentProblems.take(10)}")
        info.semanticError?.let { Log.w(TAG, "sentence model unavailable, lexical fallback: $it") }
        info.grammarError?.let { Log.w(TAG, "grammar model unavailable, rules only: $it") }
        Log.d(TAG, "tutor engine ${info.implementation} loaded in ${System.currentTimeMillis() - t0} ms " +
            "(semantic=${info.semantic}, grammar model=${info.grammarModel}, vectors ${info.precomputedVectors}+${info.computedVectors})")
        return engine
    }

    /** Frees the engine (ONNX models) on low memory; it is loaded again on the next use. */
    suspend fun release() = mutex.withLock {
        host?.close()
        host = null
        Log.d(TAG, "tutor engine released")
    }

    suspend fun warmUp(context: Context) {
        runCatching { host(context) }.onFailure { Log.e(TAG, "tutor warm-up failed", it) }
    }

    /** Content problems found when the content was loaded (empty when everything is valid). */
    suspend fun contentProblems(context: Context): List<String> = host(context).info.contentProblems

    fun scenarioId(itemId: Int) = "lola.$itemId"

    /** The learner's English level stored in the local DB (app_state_info "english_level"). */
    suspend fun userLevel(context: Context): String? = withContext(Dispatchers.IO) {
        runCatching {
            com.lolaspeak.lolaspeak.database.BackendDatabase.getInstance(context).appStateDao()
                .get(com.lolaspeak.lolaspeak.database.entity.appstate.AppStateRepository.KEY_ENGLISH_LEVEL)
        }.getOrNull()
    }

    /** True when the AI Speaking item has a tutor role play. */
    suspend fun hasScenario(context: Context, itemId: Int): Boolean =
        host(context).engine.content.scenarioById.containsKey(scenarioId(itemId))

    /** Starts the role play of an AI Speaking item; the first message is the item's opening line. */
    suspend fun start(context: Context, itemId: Int, level: String?, sessionIndex: Int = 0): Turn = withContext(Dispatchers.Default) {
        val h = host(context)
        mutex.withLock {
            val content = h.engine.content
            val scenario = scenarioId(itemId)
            val topic = content.scenarioTopic[scenario] ?: "free"
            val params = SessionParams(
                topics = listOf(topic),
                epochDay = System.currentTimeMillis() / 86_400_000L,
                hourOfDay = java.util.Calendar.getInstance().get(java.util.Calendar.HOUR_OF_DAY),
                sessionIndexToday = sessionIndex,
                sessionId = "lola-$itemId-${System.currentTimeMillis()}",
                scenarioId = scenario,
            )
            h.engine.startSession(params, context(level)).toTurn()
        }
    }

    /** The tutor's reply to the learner's message (reaction, correction note, next question). */
    suspend fun reply(context: Context, stateJson: String, text: String, level: String?): Turn = withContext(Dispatchers.Default) {
        val h = host(context)
        mutex.withLock {
            h.engine.respond(SessionState.fromJson(stateJson), text, context(level)).toTurn()
        }
    }

    /** Grammar check of a learner sentence (rules + T5 grammar model). Null when it is correct. */
    suspend fun checkGrammar(context: Context, text: String, level: String?): GrammarCorrection? = withContext(Dispatchers.Default) {
        val h = host(context)
        mutex.withLock { h.engine.checkGrammar(text, context(level, CorrectionFrequency.ALWAYS)) }
    }

    private fun TurnResult.toTurn() = Turn(message.text, state.toJson(), correction, ended)
}
