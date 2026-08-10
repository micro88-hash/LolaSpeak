package com.lolaspeak.lolaspeak.database.entity.grammar

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "grammar_theory")
data class GrammarTheory(
    @PrimaryKey
    val id: Int,
    val data: String? = null,
    val dataEn: String? = null,
)

