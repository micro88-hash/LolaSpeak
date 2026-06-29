package com.lolaspeak.lolaspeak.networking.model.words.main

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
data class WordsUserPackDataResponse(
    @SerializedName("category_id")
    val categoryId: Int,
    val ok: Boolean
)
