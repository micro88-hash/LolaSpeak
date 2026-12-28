package com.lolaspeak.lolaspeak.database.entity.tutor

import com.lolaspeak.engine.bridge.VectorCacheStore
import com.lolaspeak.engine.content.ContentBundle
import com.lolaspeak.lolaspeak.database.BackendDatabase
import kotlinx.coroutines.runBlocking

/**
 * Builds the offline tutor engine's content (ContentBundle) from the tutor_* tables of the local DB (v13),
 * and keeps the engine's sentence vector cache in tutor_vector_cache.
 */
class TutorContentLoader(private val db: BackendDatabase) {

    private val dao by lazy { db.tutorContentDao() }

    class Stats(val topics: Int, val scenarios: Int, val questions: Int, val templates: Int, val intents: Int,
                val entities: Int, val vocabulary: Int, val grammarRules: Int, val millis: Long) {
        override fun toString() = "topics=$topics scenarios=$scenarios questions=$questions templates=$templates " +
            "intents=$intents entities=$entities vocabulary=$vocabulary grammar=$grammarRules in $millis ms"
    }

    /** True when the content tables have been filled. */
    suspend fun hasContent(): Boolean = dao.countQuestions() > 0

    /**
     * The content of the DB, with the custom files (TutorCustomContent: the JSON files of the OBB folder tutor/custom/ and of the device
     * folder tutor_custom/) applied on top when [custom] is given.
     */
    suspend fun load(custom: List<TutorCustomFile> = emptyList()): Pair<ContentBundle, Stats> {
        val t0 = System.currentTimeMillis()
        val tables = TutorTables(
            topics = dao.topics().map { TutorRow(it.data) },
            scenarios = dao.scenarios().map { TutorRow(it.data, it.topic) },
            questions = dao.questions().map { TutorRow(it.data, it.topic) },
            templates = dao.templates().map { TutorRow(it.data) },
            intents = dao.intents().map { TutorRow(it.data) },
            entityCategories = dao.entityCategories().map { TutorRow(it.data) },
            entities = dao.entities().map { TutorRow(it.data) },
            vocabulary = dao.vocabulary().map { TutorRow(it.data) },
            grammarRules = dao.grammarRules().map { TutorRow(it.data) },
            grammarPatterns = dao.grammarPatterns().map { TutorRow(it.data) },
            lexicon = dao.lexicon().map { TutorRow(it.data, it.name) },
            version = dao.info(INFO_VERSION)?.toIntOrNull() ?: 1,
        )
        val bundle = TutorContentBuilder.build(tables, custom)
        val stats = Stats(bundle.topics.size, bundle.scenarioById.size, bundle.questions.size, bundle.templates.size,
            bundle.intents.size, bundle.entities.size, bundle.vocabulary.size, bundle.grammar.rules.size, System.currentTimeMillis() - t0)
        return bundle to stats
    }

    /** The engine's vector cache in tutor_vector_cache (called from the engine's own thread). */
    fun vectorCache(): VectorCacheStore = object : VectorCacheStore {
        override fun read(modelId: String): ByteArray? = runBlocking { dao.vectorCache(modelId)?.data }
        override fun write(modelId: String, bytes: ByteArray) = runBlocking {
            dao.saveVectorCache(TutorVectorCacheRow(modelId, bytes, System.currentTimeMillis()))
        }
    }

    companion object {
        const val INFO_VERSION = "version"
    }
}
