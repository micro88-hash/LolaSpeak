package com.lolaspeak.lolaspeak.database.entity.grammar

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "grammar_topic_progress")
data class GrammarTopicProgress(
    @PrimaryKey
    val exerciseItem: Int,
    val trainTotal: Int,
    val mistakeTotal: Int,
)
