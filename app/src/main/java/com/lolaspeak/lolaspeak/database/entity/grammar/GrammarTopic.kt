package com.lolaspeak.lolaspeak.database.entity.grammar

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "grammar_topic")
data class GrammarTopic(
    @PrimaryKey
    val id: Int,
    val theoryId: Int? = null
)

