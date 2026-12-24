package com.lolaspeak.lolaspeak.database.entity.tutor

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

/*
 * Offline tutor (AI Speaking partner) content, schema v13.
 *
 * Every content item is one row: the columns the app / tools search by (id, topic, category, level ...) are real
 * columns, `data` holds the item's definition as JSON in the engine's content format (the @Serializable classes
 * of com.lolaspeak.engine.content). `position` keeps the authored order, which the engine's random choices use.
 * OfflineTutor builds the engine's ContentBundle from these tables (TutorContentLoader).
 */

@Entity(tableName = "tutor_topic")
data class TutorTopicRow(
    @PrimaryKey val id: String,
    val position: Int,
    val data: String,
)

@Entity(tableName = "tutor_scenario", indices = [Index("topic")])
data class TutorScenarioRow(
    @PrimaryKey val id: String,
    val topic: String,
    val position: Int,
    val data: String,
)

@Entity(tableName = "tutor_question", indices = [Index("topic")])
data class TutorQuestionRow(
    @PrimaryKey val id: String,
    val topic: String,
    val position: Int,
    val data: String,
)

@Entity(tableName = "tutor_template", indices = [Index("category")])
data class TutorTemplateRow(
    @PrimaryKey val id: String,
    val category: String,
    val position: Int,
    val data: String,
)

@Entity(tableName = "tutor_intent")
data class TutorIntentRow(
    @PrimaryKey val id: String,
    val kind: String,
    val position: Int,
    val data: String,
)

@Entity(tableName = "tutor_entity_category")
data class TutorEntityCategoryRow(
    @PrimaryKey val id: String,
    val position: Int,
    val data: String,
)

@Entity(tableName = "tutor_entity", indices = [Index("category")])
data class TutorEntityRow(
    @PrimaryKey val id: String,
    val category: String,
    val position: Int,
    val data: String,
)

@Entity(tableName = "tutor_vocabulary", indices = [Index("topic")])
data class TutorVocabularyRow(
    @PrimaryKey val position: Int,
    val word: String,
    val topic: String,
    val level: String,
    val data: String,
)

@Entity(tableName = "tutor_grammar_rule")
data class TutorGrammarRuleRow(
    @PrimaryKey val id: String,
    val position: Int,
    val data: String,
)

@Entity(tableName = "tutor_grammar_pattern")
data class TutorGrammarPatternRow(
    @PrimaryKey val id: String,
    val rule: String,
    val position: Int,
    val data: String,
)

/** One word list / map of the lexicon (verbs, nouns, stopwords, contractions ...). */
@Entity(tableName = "tutor_lexicon")
data class TutorLexiconRow(
    @PrimaryKey val name: String,
    val data: String,
)

/** Content metadata: version, source. */
@Entity(tableName = "tutor_info")
data class TutorInfoRow(
    @PrimaryKey val key: String,
    val value: String,
)

/** Sentence vectors the engine computed (embedding cache), per sentence model. */
@Entity(tableName = "tutor_vector_cache")
data class TutorVectorCacheRow(
    @PrimaryKey val modelId: String,
    @ColumnInfo(typeAffinity = ColumnInfo.BLOB) val data: ByteArray,
    val updatedAt: Long,
) {
    override fun equals(other: Any?) = other is TutorVectorCacheRow && other.modelId == modelId && other.updatedAt == updatedAt
    override fun hashCode() = modelId.hashCode()
}
