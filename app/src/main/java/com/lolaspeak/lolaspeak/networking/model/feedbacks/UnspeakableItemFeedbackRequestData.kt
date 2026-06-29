package com.lolaspeak.lolaspeak.networking.model.feedbacks

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.firebase.remoteconfig.RemoteConfigConstants
import com.google.gson.annotations.SerializedName
import io.sentry.protocol.App
import java.util.List
data class UnspeakableItemFeedbackRequestData(
    @SerializedName("app_name")
    val appName: String,
    @SerializedName(App.JsonKeys.APP_VERSION)
    val appVersion: String,
    val pack: Integer,
    val platform: String,
    val rate: Integer,
    val words: List<Integer>
)
