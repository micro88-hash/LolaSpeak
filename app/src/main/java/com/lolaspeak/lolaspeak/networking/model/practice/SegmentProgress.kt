package com.lolaspeak.lolaspeak.networking.model.practice

import android.os.Parcelable
import kotlinx.parcelize.Parcelize
import com.facebook.share.internal.ShareInternalUtility
import com.google.gson.annotations.SerializedName
import io.sentry.rrweb.RRWebVideoEvent
@Parcelize
data class SegmentProgress(
    val quality: Float,
    @SerializedName("segment_id")
    val segmentId: Int
) : Parcelable
