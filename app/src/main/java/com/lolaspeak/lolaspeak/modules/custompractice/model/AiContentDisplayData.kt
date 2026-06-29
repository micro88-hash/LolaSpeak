package com.lolaspeak.lolaspeak.modules.custompractice.model

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest
data class AiContentDisplayData(
    val completed: Int,
    val image: String,
    val started: Boolean,
    val title: String,
    val total: Int,
    val type: AiContentType
)
