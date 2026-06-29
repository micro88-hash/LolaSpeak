package com.lolaspeak.lolaspeak.networking.model.feedbacks

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.firebase.analytics.FirebaseAnalytics
import com.google.firebase.remoteconfig.RemoteConfigConstants
import com.google.gson.annotations.SerializedName
import io.sentry.ProfilingTraceData
import io.sentry.protocol.App
import java.util.List
data class UniversalFeedbackRequestData(
    @SerializedName(App.JsonKeys.APP_VERSION)
    val appVersion: String,
    @SerializedName("container_id")
    val containerId: Integer,
    @SerializedName(ProfilingTraceData.JsonKeys.DEVICE_MODEL)
    val deviceModel: String,
    @SerializedName(FirebaseAnalytics.Param.ITEM_ID)
    val itemId: Int,
    val kind: String,
    @SerializedName("os_version")
    val osVersion: String,
    val platform: String,
    val rate: Int,
    val reasons: List<String>,
    val text: String
)
