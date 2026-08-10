package com.lolaspeak.lolaspeak.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import com.lolaspeak.lolaspeak.database.entity.grammar.GrammarCefrLevel
import com.lolaspeak.lolaspeak.database.entity.grammar.GrammarHistory
import com.lolaspeak.lolaspeak.database.entity.grammar.GrammarProgram
import com.lolaspeak.lolaspeak.database.entity.grammar.GrammarProgramPractice
import com.lolaspeak.lolaspeak.database.entity.grammar.GrammarSpeaking
import com.lolaspeak.lolaspeak.database.entity.grammar.GrammarSpeakingPhrase
import com.lolaspeak.lolaspeak.database.entity.grammar.GrammarSpeakingPhraseContent
import com.lolaspeak.lolaspeak.database.entity.grammar.GrammarSpeakingPhraseInfo
import com.lolaspeak.lolaspeak.database.entity.grammar.GrammarSpeakingPhraseProgress
import com.lolaspeak.lolaspeak.database.entity.grammar.GrammarTheory
import com.lolaspeak.lolaspeak.database.entity.grammar.GrammarTheoryProgress
import com.lolaspeak.lolaspeak.database.entity.grammar.GrammarTopic
import com.lolaspeak.lolaspeak.database.entity.grammar.GrammarTopicExerciseItem
import com.lolaspeak.lolaspeak.database.entity.grammar.GrammarTopicExerciseItemData
import com.lolaspeak.lolaspeak.database.entity.grammar.GrammarTopicProgress
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarExerciseType

@Dao
interface GrammarDataDao {

    /**
     * main methods
     * */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addHistory(entity: GrammarHistory)

    @Query("SELECT * FROM grammar_history ORDER BY updatedAt DESC LIMIT 1")
    suspend fun getLastHistory(): GrammarHistory?

    @Query("SELECT * FROM grammar_history WHERE programId IN (:ids) ORDER BY updatedAt DESC LIMIT 1")
    suspend fun getLastHistoryInRange(ids: List<Int>): GrammarHistory?

    @Query("SELECT * FROM grammar_cefr_level WHERE id=:id")
    suspend fun getCefrLevel(id: Int): GrammarCefrLevel

    @Query("SELECT * FROM grammar_cefr_level")
    suspend fun getCefrLevels(): List<GrammarCefrLevel>

    @Query("SELECT * FROM grammar_program WHERE id=:id")
    suspend fun getProgram(id: Int): GrammarProgram?

    @Query("SELECT * FROM grammar_program WHERE cefrLevel=:levelId")
    suspend fun getProgramListForLevel(levelId: Int): List<GrammarProgram>

    @Query("SELECT * FROM grammar_program WHERE cefrLevel=:level ORDER BY position")
    suspend fun getProgramsByLevel(level: Int): List<GrammarProgram>

    @Query("SELECT * FROM grammar_program_practice WHERE programId=:programId AND exerciseId=:exerciseId AND exerciseType=:exerciseType")
    suspend fun getProgramPractice(programId: Int, exerciseId: Int, exerciseType: GrammarExerciseType): GrammarProgramPractice?

    @Query("SELECT * FROM grammar_program_practice WHERE programId=:programId")
    suspend fun getProgramPracticeList(programId: Int): List<GrammarProgramPractice>

    @Query("SELECT * FROM grammar_program_practice WHERE id=:id")
    suspend fun getProgramPracticeById(id: Int): GrammarProgramPractice?

    @Query("SELECT * FROM grammar_theory WHERE id=:id")
    suspend fun getTheory(id: Int): GrammarTheory?

    @Query("SELECT * FROM grammar_theory_progress WHERE theoryId=:id")
    suspend fun getTheoryProgress(id: Int): GrammarTheoryProgress?

    @Query("SELECT * FROM grammar_topic WHERE id=:topicId")
    suspend fun getTopic(topicId: Int): GrammarTopic?

    @Query("SELECT * FROM grammar_topic_exercise_item WHERE topicId=:topicId")
    suspend fun getTopicItem(topicId: Int): List<GrammarTopicExerciseItem>

    @Query("SELECT * FROM grammar_topic_exercise_item_data WHERE id=:exerciseId")
    suspend fun getTopicItemData(exerciseId: Int): GrammarTopicExerciseItemData?

    @Query("SELECT * FROM grammar_topic_progress WHERE exerciseItem=:exerciseId")
    suspend fun getTopicProgress(exerciseId: Int): GrammarTopicProgress?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun setTopicProgress(progress: GrammarTopicProgress)

    @Transaction
    @Query("SELECT * FROM grammar_sp_info WHERE id = :phraseId")
    suspend fun getSpeakingPhrase(phraseId: Int): GrammarSpeakingPhrase?

    @Query("SELECT * FROM grammar_sp_content WHERE phraseId = :phraseId")
    suspend fun getSpeakingPhraseContent(phraseId: Int): GrammarSpeakingPhraseContent?

    @Query("SELECT * FROM grammar_speaking WHERE id = :id")
    suspend fun getSpeakingInfo(id: Int): GrammarSpeaking?

    @Transaction
    @Query("SELECT * FROM grammar_sp_info WHERE speakingId = :speakingId ORDER BY id")
    suspend fun getSpeakingPhrases(speakingId: Int): List<GrammarSpeakingPhrase>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveGrammarTheoryProgress(entity: GrammarTheoryProgress)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveSpeakingPhraseProgress(entity: GrammarSpeakingPhraseProgress)


    // onetime method
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(entity: GrammarCefrLevel)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun saveTheory(entity: GrammarTheory)

    @Query("UPDATE grammar_theory SET data = COALESCE(:data, data), dataEn = COALESCE(:dataEn, dataEn) WHERE id = :id")
    suspend fun updateTheory(id: Int, data: String?, dataEn: String?)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun saveProgram(entity: GrammarProgram)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun saveProgramPractice(entity: GrammarProgramPractice)

    @Query("UPDATE grammar_program_practice SET nextPracticeId = :nextId WHERE id = :practiceId")
    suspend fun updateNextProgramPractice(practiceId: Int, nextId: Int)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun saveSpeaking(entity: GrammarSpeaking)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun saveSpeakingPhraseInfo(entity: GrammarSpeakingPhraseInfo)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun saveSpeakingPhraseContent(entity: GrammarSpeakingPhraseContent)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun saveTopic(entity: GrammarTopic)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun saveTopicPracticeItem(entity: GrammarTopicExerciseItem)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveTopicPracticeItemData(entity: GrammarTopicExerciseItemData)
}
