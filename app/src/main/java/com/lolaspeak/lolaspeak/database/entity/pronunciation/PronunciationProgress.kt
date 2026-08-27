package com.lolaspeak.lolaspeak.database.entity.pronunciation

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationProgressRequestData
import com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationResult
import com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationProgress as PronunciationProgressModel


@Entity(
    "pronunciation_progress",
    indices = [
        Index("phraseId", unique = true)
    ]
)
data class PronunciationProgress(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,                    // added it manually
    val phraseId: Int = -1,                  // added for relation
    val pronunciationQuality: Float = 0f,
    val fluencyQuality: Float = 0f,
    val intonationQuality: Float = 0f,
//    val charsPerSecond: Float = 0f,
    val audioFile: String?,
    val results: List<PronunciationResult>?,
    val phonemesProbabilities: List<Float>?,
    val englishLevel: String,
) {
    fun toModel(): PronunciationProgressModel {
        return PronunciationProgressModel(
            pronunciationQuality = pronunciationQuality,
            audioFile = audioFile,
            results = results ?: emptyList(),
            phonemesProbabilities = phonemesProbabilities ?: emptyList(),
            englishLevel = englishLevel
        )
    }
}

fun PronunciationProgressRequestData.toPronunciationProgressEntity() = PronunciationProgress(
    phraseId = phraseID,
    pronunciationQuality = quality,
    fluencyQuality = fluencyQuality,
    intonationQuality = intonationQuality,
    audioFile = audioFile,
    results = results,
//    charsPerSecond = charsPerSecond,
    phonemesProbabilities = phonemesProbabilities,
    englishLevel = englishLevel,
)

