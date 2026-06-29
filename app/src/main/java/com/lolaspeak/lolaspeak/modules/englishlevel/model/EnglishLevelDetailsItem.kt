package com.lolaspeak.lolaspeak.modules.englishlevel.model

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest
import kotlin.enums.EnumEntries
import kotlin.enums.EnumEntriesKt
data class EnglishLevelDetailsItem(
    val animation: AnimationType,
    val textResId: Int,
    val source: String
)
