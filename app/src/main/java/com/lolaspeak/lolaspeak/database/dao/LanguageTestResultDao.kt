package com.lolaspeak.lolaspeak.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.lolaspeak.lolaspeak.database.entity.languagetest.LanguageTestResultRow

@Dao
interface LanguageTestResultDao {

    /** Inserts a new run (id 0) or replaces an existing one; returns its id. */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun save(row: LanguageTestResultRow): Long

    @Query("SELECT * FROM language_test_result ORDER BY started_at DESC, id DESC LIMIT 1")
    suspend fun latest(): LanguageTestResultRow?

    @Query("SELECT * FROM language_test_result ORDER BY started_at DESC, id DESC")
    suspend fun all(): List<LanguageTestResultRow>
}
