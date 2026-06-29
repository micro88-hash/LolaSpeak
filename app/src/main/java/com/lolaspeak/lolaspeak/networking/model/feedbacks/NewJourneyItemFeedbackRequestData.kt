package com.lolaspeak.lolaspeak.networking.model.feedbacks

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.facebook.login.LoginLogger
import com.google.firebase.remoteconfig.RemoteConfigConstants
import com.google.gson.annotations.SerializedName
import io.sentry.protocol.App
data class NewJourneyItemFeedbackRequestData(
    @SerializedName("app_name")
    val appName: String,
    @SerializedName(App.JsonKeys.APP_VERSION)
    val appVersion: String,
    @SerializedName("current_global_position")
    val currentGlobalPosition: Int,
    @SerializedName("episode_tips")
    val episodeTips: Boolean,
    val item: Int,
    val platform: String,
    val rate: Integer,
    val skipped: Boolean,
    val text: String,
    val unit: Int
)
