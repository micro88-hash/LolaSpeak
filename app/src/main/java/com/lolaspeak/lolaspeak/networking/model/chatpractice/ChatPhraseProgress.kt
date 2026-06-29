package com.lolaspeak.lolaspeak.networking.model.chatpractice

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
import com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationResult
import com.lolaspeak.lolaspeak.services.grammar.model.GrammarResult
import com.lolaspeak.lolaspeak.compat.MixpanelDbKeys
import java.util.List
data class ChatPhraseProgress(
    @SerializedName("audio_source")
    val audioSource: String,
    @SerializedName(MixpanelDbKeys.KEY_CREATED_AT)
    val createdAt: String,
    @SerializedName("guided_speaking_corrected_text")
    val guidedSpeakingCorrectedText: String,
    @SerializedName("guided_speaking_deletions")
    val guidedSpeakingDeletions: List<Deletion>,
    @SerializedName("guided_speaking_equals")
    val guidedSpeakingEquals: List<Equal>,
    @SerializedName("guided_speaking_improved_sentence_list")
    val guidedSpeakingImprovedSentenceList: List<String>,
    @SerializedName("guided_speaking_inserts")
    val guidedSpeakingInserts: List<Insert>,
    @SerializedName("guided_speaking_recognized_sentence_list")
    val guidedSpeakingRecognizedSentenceList: List<String>,
    @SerializedName("guided_speaking_replaces")
    val guidedSpeakingReplaces: List<Replace>,
    @SerializedName("guided_speaking_similarity")
    val guidedSpeakingSimilarity: Float,
    @SerializedName("phonemes_probabilities")
    val phonemesProbabilities: List<Float>,
    @SerializedName("phrase_id")
    val phraseId: Int,
    val preview: String,
    @SerializedName("pronunciation_result")
    val pronunciationResult: List<PronunciationResult>,
    val quality: Float,
    @SerializedName("recognized_text")
    val recognizedText: String,
    @SerializedName("video_source")
    val videoSource: String
)
