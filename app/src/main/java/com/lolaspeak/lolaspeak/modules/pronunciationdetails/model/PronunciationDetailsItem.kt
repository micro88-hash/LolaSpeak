package com.lolaspeak.lolaspeak.modules.pronunciationdetails.model

import com.facebook.appevents.iap.InAppPurchaseConstants
import java.util.List
data class PronunciationDetailsItem(
    val transcription: String,
    val transcriptionElements: List<TranscriptionElementItem>,
    val word: String
)
