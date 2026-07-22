package com.lolaspeak.lolaspeak.services.analytics.internal_v2.model

import com.google.gson.annotations.SerializedName

data class WordsAddToCollectionProperties(
    @SerializedName("word_id")
    val wordId: Int,
    @SerializedName("collection_id")
    val collectionId: Int?
)
