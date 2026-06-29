package com.lolaspeak.lolaspeak.networking.model.tips

import android.os.Parcel
import android.os.Parcelable
import com.facebook.appevents.iap.InAppPurchaseConstants
import com.lolaspeak.lolaspeak.networking.model.practice.SegmentData
import com.mixpanel.android.util.MPConstants
import java.util.List
data class TipData(
    val duration: Float,
    val id: Int,
    val name: String,
    val timeline: List<SegmentData>,
    val video: String
)
