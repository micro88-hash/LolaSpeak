package com.lolaspeak.lolaspeak.networking.model.common

import android.os.Parcel
import android.os.Parcelable
import com.facebook.appevents.iap.InAppPurchaseConstants
import com.mixpanel.android.util.MPConstants
data class AlignedTextItem(
    val end: Float,
    val start: Float,
    val word: String
)
