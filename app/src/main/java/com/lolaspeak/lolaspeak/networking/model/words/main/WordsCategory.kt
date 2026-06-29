package com.lolaspeak.lolaspeak.networking.model.words.main

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
import java.util.List
data class WordsCategory(
    @SerializedName("available_for_free")
    val availableForFree: Boolean,
    val id: Int,
    val packs: List<WordsBuildInPack>,
    val position: Int,
    val title: String,
    val translation: String
)
