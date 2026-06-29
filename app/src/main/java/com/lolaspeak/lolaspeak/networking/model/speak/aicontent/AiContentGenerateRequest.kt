package com.lolaspeak.lolaspeak.networking.model.speak.aicontent

import com.facebook.appevents.iap.InAppPurchaseConstants
data class AiContentGenerateRequest(
    val id: Integer,
    val phrase: String,
    val topic: String
)
