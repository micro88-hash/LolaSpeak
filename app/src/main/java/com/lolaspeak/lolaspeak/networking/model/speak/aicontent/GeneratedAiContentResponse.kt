package com.lolaspeak.lolaspeak.networking.model.speak.aicontent

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.firebase.analytics.FirebaseAnalytics
import com.google.gson.annotations.SerializedName
data class GeneratedAiContentResponse(
    val available: Boolean,
    val content: GeneratedAiContent,
    @SerializedName("content_type")
    val contentType: String,
    @SerializedName("exceeded_limit")
    val exceededLimit: Boolean,
    val limit: Int
)
