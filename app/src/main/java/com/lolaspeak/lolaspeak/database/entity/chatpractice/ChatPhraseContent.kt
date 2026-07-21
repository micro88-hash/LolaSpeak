package com.lolaspeak.lolaspeak.database.entity.chatpractice

import androidx.room.ColumnInfo
import com.lolaspeak.lolaspeak.database.entity.common.AlignedTextItem

data class ChatPhraseContent(
    @ColumnInfo("file_source")
    val fileSource: String?,
    @ColumnInfo("cover_source")
    val coverSource: String?,
    @ColumnInfo("text_source")
    val textSource: String?,
    @ColumnInfo("text_localized")
    val textLocalized: String?,
    @ColumnInfo("audio_source")
    val audioSource: String?,
    @ColumnInfo("listen_and_speak_words")
    val listenAndSpeakWords: List<String>?,
    @ColumnInfo("hidden_words")
    val hiddenWords: List<String>?,
    @ColumnInfo("recognition_words")
    val recognitionWords: Map<String, List<String>>?,
    val transcription: String?,
    @ColumnInfo("linking_type")
    val linkingType: String?,
    @ColumnInfo("sounds_to_evaluate")
    val soundsToEvaluate: List<String>?,
    @ColumnInfo("aligned_text")
    val alignedText: List<AlignedTextItem>?,
    val id: Int?,
    val preview: String?,
    val duration: Float?,
    val name: String?,
) {
    val targetSymbols: List<String>
        get() = soundsToEvaluate?.map { it.trim() } ?: emptyList()
}
