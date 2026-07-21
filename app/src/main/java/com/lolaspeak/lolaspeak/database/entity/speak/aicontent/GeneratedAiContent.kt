package com.lolaspeak.lolaspeak.database.entity.speak.aicontent

import com.google.gson.Gson
import com.google.gson.JsonObject

data class GeneratedAiContent(
    val title: String,
    val data: JsonObject,
) {
    val aiChatItem: GeneratedAiChatItem?
        get() = parseData()

    val aiPronunciationItem: GeneratedAiContentItem?
        get() = parseData()

    val aiGrammarExerciseItem: GeneratedAiContentItem?
        get() = parseData()

    val aiGrammarSpeakingItem: GeneratedAiContentItem?
        get() = parseData()

    val aiWordsItem: GeneratedAiContentItem?
        get() = parseData()

    private inline fun <reified T> parseData(): T? =
        try {
            Gson().fromJson(data, T::class.java)
        } catch (_: Exception) {
            null
        }
}
