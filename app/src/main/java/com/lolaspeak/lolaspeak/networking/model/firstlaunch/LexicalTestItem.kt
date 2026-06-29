package com.lolaspeak.lolaspeak.networking.model.firstlaunch

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
import io.sentry.protocol.DebugMeta
import java.util.List
data class LexicalTestItem(
    val id: Int,
    val image: String,
    val images: List<String>,
    @SerializedName("is_positive")
    val isPositive: Boolean,
    val options: List<LexicalTestItemOption>,
    val title: String,
    val type: LexicalTestItemType,
    val word: String
)
