package com.lolaspeak.lolaspeak.modules.grammarspeaking.model

import com.facebook.appevents.iap.InAppPurchaseConstants
data class GrammarSpeakingTaskItem(
    val correct: Boolean,
    val id: Int,
    val recognizedText: String,
    val targetSentence: String,
    val textLocalized: String,
    val textSource: String,
    val textToShow: String
)
