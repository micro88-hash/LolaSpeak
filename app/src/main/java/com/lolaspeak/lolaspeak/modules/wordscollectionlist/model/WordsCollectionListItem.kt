package com.lolaspeak.lolaspeak.modules.wordscollectionlist.model

import com.facebook.appevents.iap.InAppPurchaseConstants
import kotlin.enums.EnumEntries
import kotlin.enums.EnumEntriesKt
data class WordsCollectionListItem(
    val emoji: String,
    val id: Int,
    val position: Int,
    val title: String,
    val type: Type
)
