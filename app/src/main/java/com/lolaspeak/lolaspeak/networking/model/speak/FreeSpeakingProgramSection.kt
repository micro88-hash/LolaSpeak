package com.lolaspeak.lolaspeak.networking.model.speak

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest
import java.util.List
data class FreeSpeakingProgramSection(
    val available: Boolean,
    val completed: Boolean,
    val id: Int,
    val image: String,
    val items: List<FreeSpeakingProgramItem>,
    val locked: Boolean,
    val name: String,
    val smallImage: String
)
