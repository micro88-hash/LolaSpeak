package com.lolaspeak.lolaspeak.networking.model.journey

import com.facebook.appevents.iap.InAppPurchaseConstants
import java.util.List
data class JourneyWordsProgressRequest(
    val action: String,
    val type: String,
    val words: List<Integer>
)
