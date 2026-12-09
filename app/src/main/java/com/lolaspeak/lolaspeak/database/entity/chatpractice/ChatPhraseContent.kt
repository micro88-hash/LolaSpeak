package com.lolaspeak.lolaspeak.database.entity.chatpractice

import androidx.room.Entity
import com.lolaspeak.lolaspeak.networking.model.common.AlignedTextItem
import com.lolaspeak.lolaspeak.networking.model.chatpractice.ChatPhraseContent as ChatPhraseContentModel

@Entity("chat_phrase_content",
    primaryKeys = ["phraseId", "chatDifficulty"]
)
data class ChatPhraseContent(
    val phraseId: Int,                                  // added for relation with reading chat phrase
    val chatDifficulty: String,                           // added for relation, it seems like ChatDifficulty
    val fileSource: String?,
    val coverSource: String?,
    val textSource: String?,
    val textLocalized: String?,
    val audioSource: String?,
    val listenAndSpeakWords: List<String>?,
    val hiddenWords: List<String>?,
    //val recognitionWords: Map<String, List<String>>?,  // no need
    val transcription: String?,
    val linkingType: String?,
    val soundsToEvaluate: List<String>?,
    val alignedText: List<AlignedTextItem>?,
    // for WATCH_VIDEO
    val id: Int?,
    val preview: String?,
    val duration: Float?,
    val name: String?,
) {
    val targetSymbols: List<String>
        get() = soundsToEvaluate?.map { it.trim() } ?: emptyList()

    fun toModel() = ChatPhraseContentModel(
        fileSource = fileSource,
        coverSource = coverSource,
        textSource = textSource,
        textLocalized = textLocalized,
        audioSource = audioSource,
        listenAndSpeakWords = listenAndSpeakWords,
        hiddenWords = hiddenWords,
        recognitionWords = null,
        transcription = transcription,
        linkingType = linkingType,
        soundsToEvaluate = soundsToEvaluate,
        alignedText = alignedText,
    )
}
