package com.lolaspeak.lolaspeak.modules.pronunciationdetails.model

import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import com.lolaspeak.lolaspeak.networking.model.pronunciation.TranscriptionElement

class TranscriptionElementItem(
    val symb: String,
    val audio: String,
    val watchVideoId: Int,
    val watchVideoCover: String,
    val watchImageCover: String,
    var startIndex: Int = 0,
    var endIndex: Int = 0,
    var recognitionState: RecognitionState = RecognitionState.NONE
) {
    enum class RecognitionState {
        CORRECT,
        ERROR,
        INCORRECT,
        NONE
    }

    fun isIn(indices: List<WordIndex>): Boolean {
        return indices.any { it.start <= startIndex && it.end >= endIndex }
    }

    companion object {
        fun createFromModel(element: TranscriptionElement): TranscriptionElementItem {
            return TranscriptionElementItem(
                element.symb,
                element.audio,
                element.watchVideoId,
                element.watchVideoCover ?: "",
                element.watchImageCover ?: ""
            )
        }
    }
}
