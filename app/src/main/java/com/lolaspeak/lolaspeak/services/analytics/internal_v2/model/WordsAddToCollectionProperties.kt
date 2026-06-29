package com.lolaspeak.lolaspeak.services.analytics.internal_v2.model

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
data class WordsAddToCollectionProperties(
    @SerializedName("collection_id")
    val collectionId: Integer,
    @SerializedName("word_id")
    val wordId: Int
)
