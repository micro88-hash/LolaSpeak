package com.lolaspeak.lolaspeak.networking.model.episodeinfo

import android.os.Parcel
import android.os.Parcelable
import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
import com.mixpanel.android.util.MPConstants
data class EpisodeInfoData(
    @SerializedName("course_id")
    val courseId: Int,
    @SerializedName("course_title")
    val courseTitle: String,
    val id: Int,
    val name: String,
    val progress: EpisodeInfoProgress,
    @SerializedName("tips_count")
    val tipsCount: Int
)
