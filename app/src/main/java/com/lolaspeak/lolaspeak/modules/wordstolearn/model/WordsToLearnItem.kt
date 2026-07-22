package com.lolaspeak.lolaspeak.modules.wordstolearn.model

import kotlin.random.Random
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.WordsToLearnItem as NetworkWordsToLearnItem

data class WordsToLearnItem(
    val id: Int,
    val word: String,
    val translation: String,
    val audio: String
) {
    constructor(model: NetworkWordsToLearnItem, showTranslation: Boolean) : this(
        model.id,
        model.word,
        if (showTranslation) {
            model.translation
        } else {
            model.description?.joinToString("\n") ?: ""
        },
        model.voiceOver ?: ""
    )

    companion object {
        fun createEmptyModel(): WordsToLearnItem {
            return WordsToLearnItem(
                Random.nextInt(Int.MIN_VALUE, 0),
                "",
                "",
                ""
            )
        }
    }
}
