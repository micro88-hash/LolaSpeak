package com.lolaspeak.lolaspeak.networking.model.speak

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
import java.util.List
data class FreeSpeakingCategory(
    val id: Int,
    val image: String,
    val name: String,
    val position: Int,
    val progress: FreeSpeakingCategoryProgress,
    @SerializedName("small_image")
    val smallImage: String,
    val topics: List<FreeSpeakingTopicItem>
)
