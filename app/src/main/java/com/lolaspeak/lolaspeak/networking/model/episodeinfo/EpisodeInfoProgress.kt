package com.lolaspeak.lolaspeak.networking.model.episodeinfo

import android.os.Parcel
import android.os.Parcelable
import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
import com.lolaspeak.lolaspeak.networking.model.practice.SegmentProgress
import com.mixpanel.android.util.MPConstants
import java.util.List
data class EpisodeInfoProgress(
    @SerializedName("oscar_quality")
    val oscarQuality: Float,
    @SerializedName("pronunciation_quality")
    val pronunciationQuality: Float,
    @SerializedName("segments_progress")
    val segmentsProgress: List<SegmentProgress>,
    @SerializedName("tips_passed")
    val tipsPassed: Integer,
    @SerializedName("training_quality")
    val trainingQuality: Float
)
