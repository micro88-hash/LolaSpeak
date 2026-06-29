package com.lolaspeak.lolaspeak.services.pronunciation.model

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import java.util.List
data class ProcessedPronunciationResult(
    val correctIndices: List<WordIndex>,
    val errorIndices: List<WordIndex>,
    val incorrectIndices: List<WordIndex>,
    val score: Float,
    val transcription: String
)
