package com.lolaspeak.lolaspeak.database.entity.grammar

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeItem
import com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeItemData

@Entity(
    tableName = "grammar_topic_exercise_item",
    indices = [Index("topicId")]
)
data class GrammarTopicExerciseItem(
    @PrimaryKey
    val id: Int,
    val topicId: Int,
    val name: String,
) {
    fun toPracticeModel(data: WordsPracticeItemData?) = WordsPracticeItem(
        id = id,
        name = name,
        type = "FILL_IN_BLANKS",
        data = data
    )
}
