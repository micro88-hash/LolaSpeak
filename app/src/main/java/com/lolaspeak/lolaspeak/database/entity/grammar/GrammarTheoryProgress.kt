package com.lolaspeak.lolaspeak.database.entity.grammar

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

@Entity(tableName = "grammar_theory_progress")
data class GrammarTheoryProgress(
    @PrimaryKey
    val theoryId: Int,
    val createdAt: Date = Date()
)
