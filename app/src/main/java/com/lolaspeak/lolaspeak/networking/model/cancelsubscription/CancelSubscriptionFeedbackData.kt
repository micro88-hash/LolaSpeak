package com.lolaspeak.lolaspeak.networking.model.cancelsubscription

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.firebase.remoteconfig.RemoteConfigConstants
import com.google.gson.annotations.SerializedName
import io.sentry.ProfilingTraceData
import io.sentry.protocol.App
import java.util.List
data class CancelSubscriptionFeedbackData(
    @SerializedName(App.JsonKeys.APP_VERSION)
    val appVersion: String,
    @SerializedName(ProfilingTraceData.JsonKeys.DEVICE_MODEL)
    val deviceModel: String,
    @SerializedName("os_version")
    val osVersion: String,
    val platform: String,
    val reasons: List<String>,
    val source: String,
    val text: String
)
