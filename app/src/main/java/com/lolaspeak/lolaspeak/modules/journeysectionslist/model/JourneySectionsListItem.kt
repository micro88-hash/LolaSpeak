package com.lolaspeak.lolaspeak.modules.journeysectionslist.model

import com.facebook.appevents.iap.InAppPurchaseConstants
import kotlin.enums.EnumEntries
import kotlin.enums.EnumEntriesKt
data class JourneySectionsListItem(
    val completedLessons: Int,
    val description: String,
    val id: Int,
    val image: String,
    val name: String,
    val position: Int,
    val totalLessons: Int
)
