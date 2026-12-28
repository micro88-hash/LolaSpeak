package com.lolaspeak.lolaspeak.database.entity.tutor

import com.lolaspeak.engine.bridge.VectorCacheStore
import com.lolaspeak.engine.content.CategoryDef
import com.lolaspeak.engine.content.ContentBundle
import com.lolaspeak.engine.content.EntityDef
import com.lolaspeak.engine.content.ErrorPatternDef
import com.lolaspeak.engine.content.GrammarContent
import com.lolaspeak.engine.content.GrammarRuleDef
import com.lolaspeak.engine.content.IntentDef
import com.lolaspeak.engine.content.LexiconDef
import com.lolaspeak.engine.content.QuestionDef
import com.lolaspeak.engine.content.ScenarioDef
import com.lolaspeak.engine.content.TemplateDef
import com.lolaspeak.engine.content.TopicContent
import com.lolaspeak.engine.content.TopicDef
import com.lolaspeak.engine.content.VocabDef
import com.lolaspeak.lolaspeak.database.BackendDatabase
import kotlinx.coroutines.runBlocking
import kotlinx.serialization.KSerializer
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonElement

/**
 * Builds the offline tutor engine's content (ContentBundle) from the tutor_* tables of the local DB (v13),
 * and keeps the engine's sentence vector cache in tutor_vector_cache.
 */
class TutorContentLoader(private val db: BackendDatabase) {

    private val dao by lazy { db.tutorContentDao() }
    private val json = ContentBundle.json

    class Stats(val topics: Int, val scenarios: Int, val questions: Int, val templates: Int, val intents: Int,
                val entities: Int, val vocabulary: Int, val grammarRules: Int, val millis: Long) {
        override fun toString() = "topics=$topics scenarios=$scenarios questions=$questions templates=$templates " +
            "intents=$intents entities=$entities vocabulary=$vocabulary grammar=$grammarRules in $millis ms"
    }

    /** True when the content tables have been filled. */
    suspend fun hasContent(): Boolean = dao.countQuestions() > 0

    suspend fun load(): Pair<ContentBundle, Stats> {
        val t0 = System.currentTimeMillis()
        val topics = dao.topics().map { decode(TopicDef.serializer(), it.data, "topic ${it.id}") }
        val scenarioRows = dao.scenarios()
        val questionRows = dao.questions()

        // questions + scenarios per topic, in authored order (the engine's TopicContent)
        val order = LinkedHashSet<String>()
        questionRows.forEach { order += it.topic }
        scenarioRows.forEach { order += it.topic }
        val questionsByTopic = questionRows.groupBy({ it.topic }) { decode(QuestionDef.serializer(), it.data, "question ${it.id}") }
        val scenariosByTopic = scenarioRows.groupBy({ it.topic }) { decode(ScenarioDef.serializer(), it.data, "scenario ${it.id}") }
        val topicContents = order.map { topic ->
            TopicContent(topic = topic, scenarios = scenariosByTopic[topic].orEmpty(), questions = questionsByTopic[topic].orEmpty())
        }

        val templates = dao.templates().map { decode(TemplateDef.serializer(), it.data, "template ${it.id}") }
        val intents = dao.intents().map { decode(IntentDef.serializer(), it.data, "intent ${it.id}") }
        val categories = dao.entityCategories().map { decode(CategoryDef.serializer(), it.data, "category ${it.id}") }
        val entities = dao.entities().map { decode(EntityDef.serializer(), it.data, "entity ${it.id}") }
        val vocabulary = dao.vocabulary().map { decode(VocabDef.serializer(), it.data, "word ${it.word}") }
        val grammar = GrammarContent(
            rules = dao.grammarRules().map { decode(GrammarRuleDef.serializer(), it.data, "rule ${it.id}") },
            patterns = dao.grammarPatterns().map { decode(ErrorPatternDef.serializer(), it.data, "pattern ${it.id}") },
        )
        // the lexicon is stored one word list / map per row
        val lexiconFields: Map<String, JsonElement> = dao.lexicon().associate { it.name to json.parseToJsonElement(it.data) }
        val lexicon = json.decodeFromJsonElement(LexiconDef.serializer(), JsonObject(lexiconFields))
        val version = dao.info(INFO_VERSION)?.toIntOrNull() ?: 1

        val bundle = ContentBundle(
            version = version,
            topics = topics,
            topicContents = topicContents,
            templates = templates,
            intents = intents,
            categories = categories,
            entities = entities,
            vocabulary = vocabulary,
            grammar = grammar,
            lexicon = lexicon,
        )
        val stats = Stats(topics.size, scenarioRows.size, questionRows.size, templates.size, intents.size, entities.size,
            vocabulary.size, grammar.rules.size, System.currentTimeMillis() - t0)
        return bundle to stats
    }

    /** The engine's vector cache in tutor_vector_cache (called from the engine's own thread). */
    fun vectorCache(): VectorCacheStore = object : VectorCacheStore {
        override fun read(modelId: String): ByteArray? = runBlocking { dao.vectorCache(modelId)?.data }
        override fun write(modelId: String, bytes: ByteArray) = runBlocking {
            dao.saveVectorCache(TutorVectorCacheRow(modelId, bytes, System.currentTimeMillis()))
        }
    }

    private fun <T> decode(serializer: KSerializer<T>, data: String, what: String): T =
        try {
            json.decodeFromString(serializer, data)
        } catch (e: Exception) {
            throw IllegalStateException("tutor content: bad $what: ${e.message}", e)
        }

    companion object {
        const val INFO_VERSION = "version"
    }
}
