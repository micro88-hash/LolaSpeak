package com.lolaspeak.lolaspeak.networking.model.cancelsubscription

import com.google.gson.annotations.SerializedName

data class CancelSubscriptionFeedbackData(
    val reasons: List<String>,
    val text: String,
    @SerializedName("os_version")
    val osVersion: String,
    @SerializedName("app_version")
    val appVersion: String,
    @SerializedName("device_model")
    val deviceModel: String,
    val source: String,
    val platform: String = "ANDROID"
)
