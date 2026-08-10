package com.lolaspeak.lolaspeak.database.entity.chatpractice

import com.lolaspeak.lolaspeak.database.entity.common.AlignedTextItem

data class ChatPhraseContent(
    val fileSource: String?,
    val coverSource: String?,
    val textSource: String?,
    val textLocalized: String?,
    val audioSource: String?,
    val listenAndSpeakWords: List<String>?,
    val hiddenWords: List<String>?,
    val recognitionWords: Map<String, List<String>>?,
    val transcription: String?,
    val linkingType: String?,
    val soundsToEvaluate: List<String>?,
    val alignedText: List<AlignedTextItem>?,
    val id: Int?,
    val preview: String?,
    val duration: Float?,
    val name: String?,
) {
    val targetSymbols: List<String>
        get() = soundsToEvaluate?.map { it.trim() } ?: emptyList()
}
