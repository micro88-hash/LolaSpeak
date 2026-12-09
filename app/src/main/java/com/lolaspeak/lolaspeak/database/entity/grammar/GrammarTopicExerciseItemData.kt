package com.lolaspeak.lolaspeak.database.entity.grammar

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeItemData
import com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeItemOption
import kotlin.Int

@Entity(tableName = "grammar_topic_exercise_item_data")
data class GrammarTopicExerciseItemData(
    @PrimaryKey
    val id: Int,
    val sentence: String,
    val optionWords: String,
) {
    fun toPracticeItemData(): WordsPracticeItemData {
        val options = optionWords.split("|")
        val correct = options.first()
        val randomized = options.shuffled()
        val correctId = randomized.indexOfFirst { it == correct }
        return WordsPracticeItemData(
            sentence = sentence,
            correctId = correctId,
            options = randomized.mapIndexed { i, s ->  WordsPracticeItemOption(i, s, s, null) },
            task = null,
            translation = null,
            word = null,
            audio = null,
        )
    }
}

