package com.lolaspeak.lolaspeak.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.lolaspeak.lolaspeak.database.entity.tutor.TutorEntityCategoryRow
import com.lolaspeak.lolaspeak.database.entity.tutor.TutorEntityRow
import com.lolaspeak.lolaspeak.database.entity.tutor.TutorGrammarPatternRow
import com.lolaspeak.lolaspeak.database.entity.tutor.TutorGrammarRuleRow
import com.lolaspeak.lolaspeak.database.entity.tutor.TutorIntentRow
import com.lolaspeak.lolaspeak.database.entity.tutor.TutorLexiconRow
import com.lolaspeak.lolaspeak.database.entity.tutor.TutorQuestionRow
import com.lolaspeak.lolaspeak.database.entity.tutor.TutorScenarioRow
import com.lolaspeak.lolaspeak.database.entity.tutor.TutorTemplateRow
import com.lolaspeak.lolaspeak.database.entity.tutor.TutorTopicRow
import com.lolaspeak.lolaspeak.database.entity.tutor.TutorVectorCacheRow
import com.lolaspeak.lolaspeak.database.entity.tutor.TutorVocabularyRow

/** Read access to the offline tutor's content tables (v13) + its sentence vector cache. */
@Dao
interface TutorContentDao {
    @Query("SELECT * FROM tutor_topic ORDER BY position")
    suspend fun topics(): List<TutorTopicRow>

    @Query("SELECT * FROM tutor_scenario ORDER BY position")
    suspend fun scenarios(): List<TutorScenarioRow>

    @Query("SELECT * FROM tutor_question ORDER BY position")
    suspend fun questions(): List<TutorQuestionRow>

    @Query("SELECT * FROM tutor_template ORDER BY position")
    suspend fun templates(): List<TutorTemplateRow>

    @Query("SELECT * FROM tutor_intent ORDER BY position")
    suspend fun intents(): List<TutorIntentRow>

    @Query("SELECT * FROM tutor_entity_category ORDER BY position")
    suspend fun entityCategories(): List<TutorEntityCategoryRow>

    @Query("SELECT * FROM tutor_entity ORDER BY position")
    suspend fun entities(): List<TutorEntityRow>

    @Query("SELECT * FROM tutor_vocabulary ORDER BY position")
    suspend fun vocabulary(): List<TutorVocabularyRow>

    @Query("SELECT * FROM tutor_grammar_rule ORDER BY position")
    suspend fun grammarRules(): List<TutorGrammarRuleRow>

    @Query("SELECT * FROM tutor_grammar_pattern ORDER BY position")
    suspend fun grammarPatterns(): List<TutorGrammarPatternRow>

    @Query("SELECT * FROM tutor_lexicon")
    suspend fun lexicon(): List<TutorLexiconRow>

    @Query("SELECT value FROM tutor_info WHERE `key` = :key")
    suspend fun info(key: String): String?

    @Query("SELECT COUNT(*) FROM tutor_question")
    suspend fun countQuestions(): Int

    @Query("SELECT * FROM tutor_scenario WHERE id = :id")
    suspend fun scenario(id: String): TutorScenarioRow?

    @Query("SELECT * FROM tutor_vector_cache WHERE modelId = :modelId")
    suspend fun vectorCache(modelId: String): TutorVectorCacheRow?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveVectorCache(row: TutorVectorCacheRow)
}
