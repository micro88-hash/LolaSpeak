package com.lolaspeak.lolaspeak.database.entity.chatpractice

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import  com.lolaspeak.lolaspeak.networking.model.chatpractice.FreeSpeakingChatMessage as FreeSpeakingChatMessageModel
import com.lolaspeak.lolaspeak.services.grammar.model.GrammarResult

@Entity(tableName = "free_speaking_chat_message",
    indices = [ Index("chatId") ],
    foreignKeys = [
        ForeignKey(
            entity = FreeSpeakingItemChatMap::class,
            parentColumns = ["chatId"],
            childColumns = ["chatId"],
            onDelete = ForeignKey.CASCADE
        )
    ])
data class FreeSpeakingChatMessage(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val chatId: Int,                            // added for relation
    val isUserPhrase: Boolean = false,
    val audio: String? = null,
    val video: String? = null,
    val preview: String? = null,

    val message: String,
    val quality: Float? = null,

    val correctedText: String? = null,
    val similarity: Float? = null,
    val aiTask: String? = null,                 // added for ai msg
    val isAiTaskCompleted: Boolean = false,     // added from api
    val inserts: List<GrammarResult.Insert>? = null,
    val deletions: List<GrammarResult.Deletion>? = null,
    val replaces: List<GrammarResult.Replace>? = null,
    val equals: List<GrammarResult.Equal>? = null,
    val recognizedSentenceList: List<String>? = null,
    val improvedSentenceList: List<String>? = null,
    val nativeness: GrammarResult.Nativeness? = null,
) {
    fun toModel() = FreeSpeakingChatMessageModel(
        id = id,
        //chatId = chatId,
        isUserPhrase = isUserPhrase,
        audio = audio,
        video = video,
        preview = preview,
        message = message,
        quality = quality,
        correctedText = correctedText,
        similarity = similarity,
        //aiTask = aiTask,
        //isAiTaskCompleted = isAiTaskCompleted,
        inserts = inserts,
        deletions = deletions,
        replaces = replaces,
        equals = equals,
        recognizedSentenceList = recognizedSentenceList,
        improvedSentenceList = improvedSentenceList,
        nativeness = nativeness,
    )
}
