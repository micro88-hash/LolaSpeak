package com.lolaspeak.lolaspeak.networking.model.words.main

import com.facebook.appevents.iap.InAppPurchaseConstants
data class WordsUserPack(
    val emoji: String,
    val id: Int,
    val progress: WordsPackProgress,
    val title: String
)
