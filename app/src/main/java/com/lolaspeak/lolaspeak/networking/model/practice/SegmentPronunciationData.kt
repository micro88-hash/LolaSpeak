package com.lolaspeak.lolaspeak.networking.model.practice

import android.os.Parcel
import android.os.Parcelable
import com.facebook.appevents.iap.InAppPurchaseConstants
import com.mixpanel.android.util.MPConstants
data class SegmentPronunciationData(
    val id: Int,
    val text: String,
    val transcription: String
)
