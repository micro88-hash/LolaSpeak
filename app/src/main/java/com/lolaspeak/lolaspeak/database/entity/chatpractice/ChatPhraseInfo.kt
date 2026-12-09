package com.lolaspeak.lolaspeak.database.entity.chatpractice

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity("chat_phrase_info",
    primaryKeys = ["id", "chatDifficulty"],
    foreignKeys = [
        ForeignKey(
            entity = ChatPhraseProgress::class,
            parentColumns = ["id"],
            childColumns = ["progressId"],
            onDelete = ForeignKey.SET_NULL
        )
    ],
    indices = [
        Index("progressId"),
        Index(value = ["chatId", "chatDifficulty", "chatPhrasePos"])
    ]
)
data class ChatPhraseInfo(
    val id: Int,                        // phrase id: I think it same with PronunciationPhrase.id
    val chatDifficulty: String,         // added for relation, it seems like ChatDifficulty
    val chatId: Int,                    // added for relation
    val chatPhrasePos: Int,             // added for position in the chat
    val isUserPhrase: Boolean,
    val contentType: String,
    val pronunciationId: Int,           // val pronunciation: Pronunciation,
    val maxMicrophoneDurationMillis: Int?,
    val progressId: Long? = null,              // added for relation
)
