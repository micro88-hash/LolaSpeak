package com.lolaspeak.lolaspeak.networking.model.firstlaunch

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
import java.util.List
data class HowDidYouFindAndAgeResponse(
    val data: Data,
    val age: List<Item>,
    @SerializedName("how_you_find")
    val howYouFind: List<Item>,
    val id: Int,
    val image: String,
    val position: Int,
    val published: Boolean,
    val selected: Boolean,
    val title: String
)
