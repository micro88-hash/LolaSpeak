package com.lolaspeak.lolaspeak.networking.model.feedbacks

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.firebase.remoteconfig.RemoteConfigConstants
import com.google.gson.annotations.SerializedName
import io.sentry.protocol.App
data class ChatFeedbackRequestData(
    @SerializedName("app_name")
    val appName: String,
    @SerializedName(App.JsonKeys.APP_VERSION)
    val appVersion: String,
    @SerializedName("chat")
    val chatId: Int,
    @SerializedName("english_level")
    val englishLevel: String,
    val platform: String,
    val rate: Integer,
    val text: String
)
