package com.lolaspeak.lolaspeak.database.entity.chatpractice

import androidx.room.ColumnInfo
import com.lolaspeak.lolaspeak.database.entity.pronunciation.PronunciationResult
import com.lolaspeak.lolaspeak.services.grammar.model.GrammarResult

data class ChatPhraseProgress(
    @ColumnInfo("phrase_id")
    val phraseId: Int,
    @ColumnInfo("recognized_text")
    val recognizedText: String?,
    val quality: Float,
    @ColumnInfo("audio_source")
    val audioSource: String,
    @ColumnInfo("video_source")
    val videoSource: String?,
    val preview: String?,
    @ColumnInfo("created_at")
    val createdAt: String,
    @ColumnInfo("pronunciation_result")
    val pronunciationResult: List<PronunciationResult>?,
    @ColumnInfo("phonemes_probabilities")
    val phonemesProbabilities: List<Float>?,
    @ColumnInfo("guided_speaking_corrected_text")
    val guidedSpeakingCorrectedText: String?,
    @ColumnInfo("guided_speaking_similarity")
    val guidedSpeakingSimilarity: Float?,
    @ColumnInfo("guided_speaking_inserts")
    val guidedSpeakingInserts: List<GrammarResult.Insert>?,
    @ColumnInfo("guided_speaking_deletions")
    val guidedSpeakingDeletions: List<GrammarResult.Deletion>?,
    @ColumnInfo("guided_speaking_replaces")
    val guidedSpeakingReplaces: List<GrammarResult.Replace>?,
    @ColumnInfo("guided_speaking_equals")
    val guidedSpeakingEquals: List<GrammarResult.Equal>?,
    @ColumnInfo("guided_speaking_recognized_sentence_list")
    val guidedSpeakingRecognizedSentenceList: List<String>?,
    @ColumnInfo("guided_speaking_improved_sentence_list")
    val guidedSpeakingImprovedSentenceList: List<String>?,
)
