package com.lolaspeak.lolaspeak.database.entity.chatpractice

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.lolaspeak.lolaspeak.extensions.toFullDateString
import com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationResult
import com.lolaspeak.lolaspeak.services.grammar.model.GrammarResult
import java.util.Date
import com.lolaspeak.lolaspeak.networking.model.chatpractice.ChatPhraseProgress as ChatPhraseProgressModel

@Entity(tableName = "chat_phrase_progress")
data class ChatPhraseProgress(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val phraseId: Int,
    val recognizedText: String?,
    val quality: Float,
    val audioSource: String,
    val videoSource: String?,
    val preview: String?,
    val createdAt: Date = Date(),
    val pronunciationResult: List<PronunciationResult>?,
    val phonemesProbabilities: List<Float>?,
    val guidedSpeakingCorrectedText: String?,
    val guidedSpeakingSimilarity: Float?,
    val guidedSpeakingInserts: List<GrammarResult.Insert>?,
    val guidedSpeakingDeletions: List<GrammarResult.Deletion>?,
    val guidedSpeakingReplaces: List<GrammarResult.Replace>?,
    val guidedSpeakingEquals: List<GrammarResult.Equal>?,
    val guidedSpeakingRecognizedSentenceList: List<String>?,
    val guidedSpeakingImprovedSentenceList: List<String>?,
) {
    fun toModel() = ChatPhraseProgressModel(
        phraseId = phraseId,
        recognizedText = recognizedText,
        quality = quality,
        audioSource = audioSource,
        videoSource = videoSource,
        preview = preview,
        createdAt = createdAt.toFullDateString(),
        pronunciationResult = pronunciationResult,
        phonemesProbabilities = phonemesProbabilities,
        guidedSpeakingCorrectedText = guidedSpeakingCorrectedText,
        guidedSpeakingSimilarity = guidedSpeakingSimilarity,
        guidedSpeakingInserts = guidedSpeakingInserts,
        guidedSpeakingDeletions = guidedSpeakingDeletions,
        guidedSpeakingReplaces = guidedSpeakingReplaces,
        guidedSpeakingEquals = guidedSpeakingEquals,
        guidedSpeakingRecognizedSentenceList = guidedSpeakingRecognizedSentenceList,
        guidedSpeakingImprovedSentenceList = guidedSpeakingImprovedSentenceList,
    )
}
