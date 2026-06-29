package com.lolaspeak.lolaspeak.modules.favoritesadd.model

import com.facebook.appevents.iap.InAppPurchaseConstants
data class SentenceToWordsItem(
    val description: String,
    val favorites: Boolean,
    val id: Int,
    val lemmaBase: String,
    val lemmaType: String,
    val positionInData: Int,
    val transcription: String,
    val translation: String,
    val voiceOver: String,
    val word: String
)
