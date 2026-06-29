package com.lolaspeak.lolaspeak.modules.custompractice.model

import com.facebook.appevents.iap.InAppPurchaseConstants
data class SearchPromptItem(
    val contentDisplayData: AiContentDisplayData,
    val isContentItem: Boolean,
    val promptText: String
)
