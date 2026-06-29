package com.lolaspeak.lolaspeak.networking.model.pronunciation

import com.google.gson.annotations.SerializedName
import java.util.List
class PronunciationProgress {
    private var xi: ,
    private val englishLevel: String
    private val phonemesProbabilities: List<Float>
    private val pronunciationQuality: Float
    private val results: List<PronunciationResult>
    fun PronunciationProgress(f: Float, str: String, results: List<PronunciationResult>, phonemesProbabilities: List<Float>, englishLevel: String): public {
        pronunciationQuality = f
        audioFile = str
        results = results
        phonemesProbabilities = phonemesProbabilities
        englishLevel = englishLevel
    }
    fun getPronunciationQuality(): Float {
        return pronunciationQuality
    }
    fun getAudioFile(): String {
        return audioFile
    }
    fun getResults(): List<PronunciationResult> {
        return results
    }
    fun getPhonemesProbabilities(): List<Float> {
        return phonemesProbabilities
    }
    fun getEnglishLevel(): String {
        return englishLevel
    }
}
