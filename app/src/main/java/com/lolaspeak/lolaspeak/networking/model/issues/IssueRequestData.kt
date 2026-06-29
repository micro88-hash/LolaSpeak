package com.lolaspeak.lolaspeak.networking.model.issues

import androidx.media3.exoplayer.offline.DownloadService
import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.firebase.remoteconfig.RemoteConfigConstants
import com.google.gson.annotations.SerializedName
import io.sentry.ProfilingTraceData
import io.sentry.protocol.App
data class IssueRequestData(
    @SerializedName("app_name")
    val appName: String,
    @SerializedName(App.JsonKeys.APP_VERSION)
    val appVersion: String,
    @SerializedName(DownloadService.KEY_CONTENT_ID)
    val contentId: Integer,
    @SerializedName(ProfilingTraceData.JsonKeys.DEVICE_MODEL)
    val deviceModel: String,
    @SerializedName("english_level")
    val englishLevel: String,
    @SerializedName("extended_content")
    val extendedContent: String,
    @SerializedName("extended_type")
    val extendedType: String,
    @SerializedName("kind_of_issue")
    val kindOfIssue: String,
    val message: String,
    @SerializedName("os_version")
    val osVersion: String,
    @SerializedName("phrase_id")
    val phraseId: Integer,
    val platform: String,
    @SerializedName("word_id")
    val wordId: Integer
)
