package com.lolaspeak.lolaspeak.networking.model.chatpractice

import androidx.media3.common.MimeTypes
import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
import com.lolaspeak.lolaspeak.services.grammar.model.GrammarResult
import java.util.List
data class FreeSpeakingChatMessage(
    val audio: String,
    @SerializedName("corrected_text")
    val correctedText: String,
    val deletions: List<Deletion>,
    val equals: List<Equal>,
    val id: Int,
    @SerializedName("improved_sentence_list")
    val improvedSentenceList: List<String>,
    val inserts: List<Insert>,
    @SerializedName("is_user_phrase")
    val isUserPhrase: Boolean,
    val message: String,
    val nativeness: Nativeness,
    val preview: String,
    val quality: Float,
    @SerializedName("recognized_sentence_list")
    val recognizedSentenceList: List<String>,
    val replaces: List<Replace>,
    val similarity: Float,
    val video: String
)
