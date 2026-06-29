package com.lolaspeak.lolaspeak.modules.phrasepacklist.model

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest
import java.util.List
data class PhrasePackListItem(
    val available: Boolean,
    val categories: List<Integer>,
    val completed: Boolean,
    val completedPhrasesCount: Int,
    val cover: String,
    val id: Int,
    val level: String,
    val phrasesCount: Int,
    val position: Int,
    val title: String
)
