package com.lolaspeak.lolaspeak.networking.model.firstlaunch

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
import java.util.List
data class TopicsRequest(
    @SerializedName("favorite_topics")
    val favoriteTopics: List<Integer>
)
