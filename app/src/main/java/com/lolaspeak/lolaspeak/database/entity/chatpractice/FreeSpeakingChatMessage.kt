package com.lolaspeak.lolaspeak.database.entity.chatpractice

import androidx.room.ColumnInfo
import com.lolaspeak.lolaspeak.services.grammar.model.GrammarResult

data class FreeSpeakingChatMessage(
    val id: Int,
    @ColumnInfo("is_user_phrase")
    val isUserPhrase: Boolean,
    val audio: String?,
    val video: String?,
    val preview: String?,
    val message: String,
    @ColumnInfo("corrected_text")
    val correctedText: String?,
    val similarity: Float?,
    val inserts: List<GrammarResult.Insert>?,
    val deletions: List<GrammarResult.Deletion>?,
    val replaces: List<GrammarResult.Replace>?,
    val equals: List<GrammarResult.Equal>?,
    @ColumnInfo("recognized_sentence_list")
    val recognizedSentenceList: List<String>?,
    @ColumnInfo("improved_sentence_list")
    val improvedSentenceList: List<String>?,
    val quality: Float?,
    val nativeness: GrammarResult.Nativeness?
)
