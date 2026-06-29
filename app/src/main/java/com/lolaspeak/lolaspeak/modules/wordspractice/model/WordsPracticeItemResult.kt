package com.lolaspeak.lolaspeak.modules.wordspractice.model

import com.facebook.appevents.iap.InAppPurchaseConstants
data class WordsPracticeItemResult(
    val isCorrect: Boolean,
    val itemId: Int,
    val wordId: Int
)
