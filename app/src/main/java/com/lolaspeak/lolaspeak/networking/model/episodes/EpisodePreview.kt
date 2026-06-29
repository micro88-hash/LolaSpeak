package com.lolaspeak.lolaspeak.networking.model.episodes

import android.os.Parcel
import android.os.Parcelable
import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
import com.mixpanel.android.util.MPConstants
data class EpisodePreview(
    val available: Boolean,
    val cover: String,
    val duration: Float,
    val id: Int,
    val name: String,
    val progress: EpisodePreviewProgress,
    @SerializedName("tips_count")
    val tipsCount: Int
)
