package com.lolaspeak.lolaspeak.modules.wordspractice.model

import com.facebook.appevents.iap.InAppPurchaseConstants
import kotlin.enums.EnumEntries
import kotlin.enums.EnumEntriesKt
data class SingleChoiceOption(
    val id: Int,
    val position: Int,
    val state: State,
    val word: String
)
