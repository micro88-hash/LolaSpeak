package com.lolaspeak.lolaspeak.networking.model.inbox

import com.facebook.appevents.iap.InAppPurchaseConstants
data class InboxPreviewData(
    val cover: String,
    val description: String,
    val id: Int,
    val name: String,
    val viewed: Boolean
)
