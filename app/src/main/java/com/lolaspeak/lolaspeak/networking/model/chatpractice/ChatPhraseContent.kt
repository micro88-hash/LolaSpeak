package com.lolaspeak.lolaspeak.networking.model.chatpractice

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
import com.lolaspeak.lolaspeak.networking.model.common.AlignedTextItem
import java.util.ArrayList
import java.util.Iterator
import java.util.List
import java.util.Map
import kotlin.collections.CollectionsKt
import kotlin.text.StringsKt
data class ChatPhraseContent(
    @SerializedName("aligned_text")
    val alignedText: List<AlignedTextItem>,
    @SerializedName("audio_source")
    val audioSource: String,
    @SerializedName("cover_source")
    val coverSource: String,
    val duration: Float,
    @SerializedName("file_source")
    val fileSource: String,
    @SerializedName("hidden_words")
    val hiddenWords: List<String>,
    val id: Integer,
    @SerializedName("linking_type")
    val linkingType: String,
    @SerializedName("listen_and_speak_words")
    val listenAndSpeakWords: List<String>,
    val name: String,
    val preview: String,
    @SerializedName("recognition_words")
    val recognitionWords: Map<String, List<String>>,
    @SerializedName("sounds_to_evaluate")
    val soundsToEvaluate: List<String>,
    @SerializedName("text_localized")
    val textLocalized: String,
    @SerializedName("text_source")
    val textSource: String,
    val transcription: String
)
