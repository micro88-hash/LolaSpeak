package com.lolaspeak.lolaspeak.networking.model.pronunciation

import android.os.Parcelable
import kotlinx.parcelize.Parcelize
@Parcelize
data class PronunciationResult(
    val probs: List<PronunciationProb>,
    val word: String
) : Parcelable
