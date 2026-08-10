package com.lolaspeak.lolaspeak.database.entity.chatpractice

import com.lolaspeak.lolaspeak.services.grammar.model.GrammarResult

data class FreeSpeakingChatMessage(
    val id: Int,
    val isUserPhrase: Boolean,
    val audio: String?,
    val video: String?,
    val preview: String?,
    val message: String,
    val correctedText: String?,
    val similarity: Float?,
    val inserts: List<GrammarResult.Insert>?,
    val deletions: List<GrammarResult.Deletion>?,
    val replaces: List<GrammarResult.Replace>?,
    val equals: List<GrammarResult.Equal>?,
    val recognizedSentenceList: List<String>?,
    val improvedSentenceList: List<String>?,
    val quality: Float?,
    val nativeness: GrammarResult.Nativeness?
)
