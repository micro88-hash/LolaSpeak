package com.lolaspeak.lolaspeak.networking.model.favorites

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
data class AddWordToCollectionRequest(
    @SerializedName("word_id")
    val wordId: Int
)
