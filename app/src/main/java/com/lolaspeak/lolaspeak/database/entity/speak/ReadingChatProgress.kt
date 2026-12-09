package com.lolaspeak.lolaspeak.database.entity.speak

import androidx.room.Entity
import com.lolaspeak.lolaspeak.networking.model.speak.ReadingChatPreviewProgress as ReadingChatPreviewProgressModel
import com.lolaspeak.lolaspeak.database.entity.chatpractice.ChatPhrase
import com.lolaspeak.lolaspeak.database.entity.chatpractice.ChatPhraseProgress

/***
 * TODO: no need this class, we can produce it from [ChatPhraseProgress], [ChatPhrase]
 * */
@Entity("reading_chat_preview_progress",
    primaryKeys = ["chatId", "englishLevel"]
)
data class ReadingChatProgress(
    val chatId: Int,            // added for relation
    val englishLevel: String,   // BEGINNER, INTERMEDIATE, ADVANCED
    val isGuidedSpeaking: Boolean,
    val quality: Float,
    val completed: Boolean
) {
    fun toModel() = ReadingChatPreviewProgressModel (
        englishLevel = englishLevel,
        isGuidedSpeaking = isGuidedSpeaking,
        quality = quality,
        completed = completed,
    )
}
