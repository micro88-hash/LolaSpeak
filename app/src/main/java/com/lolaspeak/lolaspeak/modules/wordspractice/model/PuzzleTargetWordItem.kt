package com.lolaspeak.lolaspeak.modules.wordspractice.model

import com.facebook.appevents.iap.InAppPurchaseConstants
import kotlin.enums.EnumEntries
import kotlin.enums.EnumEntriesKt
data class PuzzleTargetWordItem(
    val id: Int,
    val state: State,
    val text: String
)
