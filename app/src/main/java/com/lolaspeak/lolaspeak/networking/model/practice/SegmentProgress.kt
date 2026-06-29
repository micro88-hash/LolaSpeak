package com.lolaspeak.lolaspeak.networking.model.practice

import android.os.Parcel
import android.os.Parcelable
import com.facebook.appevents.iap.InAppPurchaseConstants
import com.facebook.share.internal.ShareInternalUtility
import com.google.gson.annotations.SerializedName
import com.mixpanel.android.util.MPConstants
import io.sentry.rrweb.RRWebVideoEvent
data class SegmentProgress(
    val quality: Float,
    @SerializedName("segment_id")
    val segmentId: Int
)
