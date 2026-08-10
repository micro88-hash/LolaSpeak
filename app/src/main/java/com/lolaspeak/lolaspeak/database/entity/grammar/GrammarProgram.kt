package com.lolaspeak.lolaspeak.database.entity.grammar

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "grammar_program")
data class GrammarProgram(
    @PrimaryKey
    val id: Int,
    val name: String,
    val cefrLevel: Int,          // added from api
    val position: Int,           // added from api
    val published: Boolean,      // added from api
    val locked: Boolean = false
)
