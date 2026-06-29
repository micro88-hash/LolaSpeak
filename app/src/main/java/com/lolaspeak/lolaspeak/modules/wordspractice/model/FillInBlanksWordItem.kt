package com.lolaspeak.lolaspeak.modules.wordspractice.model

import com.facebook.appevents.iap.InAppPurchaseConstants
import java.util.List
import kotlin.collections.CollectionsKt
import kotlin.enums.EnumEntries
import kotlin.enums.EnumEntriesKt
data class FillInBlanksWordItem(
    val id: Int,
    val isBlank: Boolean,
    val options: List<String>,
    val state: State,
    val text: String
)
