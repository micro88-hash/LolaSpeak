package com.lolaspeak.lolaspeak.networking.model.speak.aicontent

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
data class AiContentGenerateResponse(
    @SerializedName("exceeded_limit")
    val exceededLimit: Boolean,
    val limit: Int,
    val ok: Boolean
)
