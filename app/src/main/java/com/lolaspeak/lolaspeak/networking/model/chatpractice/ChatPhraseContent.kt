package com.lolaspeak.lolaspeak.networking.model.chatpractice

import com.google.gson.annotations.SerializedName
import com.lolaspeak.lolaspeak.networking.model.common.AlignedTextItem

data class ChatPhraseContent(
    @SerializedName("file_source")
    val fileSource: String?,
    @SerializedName("cover_source")
    val coverSource: String?,
    @SerializedName("text_source")
    val textSource: String?,
    @SerializedName("text_localized")
    val textLocalized: String?,
    @SerializedName("audio_source")
    val audioSource: String?,
    @SerializedName("listen_and_speak_words")
    val listenAndSpeakWords: List<String>?,
    @SerializedName("hidden_words")
    val hiddenWords: List<String>?,
    @SerializedName("recognition_words")
    val recognitionWords: Map<String, List<String>>?,
    val transcription: String?,
    @SerializedName("linking_type")
    val linkingType: String?,
    @SerializedName("sounds_to_evaluate")
    val soundsToEvaluate: List<String>?,
    @SerializedName("aligned_text")
    val alignedText: List<AlignedTextItem>?,
    // for WATCH_VIDEO
    val id: Int? = null,
    val preview: String? = null,
    val duration: Float? = null,
    val name: String? = null,
) {
    val targetSymbols: List<String>
        get() = soundsToEvaluate?.map { it.trim() } ?: emptyList()
}
