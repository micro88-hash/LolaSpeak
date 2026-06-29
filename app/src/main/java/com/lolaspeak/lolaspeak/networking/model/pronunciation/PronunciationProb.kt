package com.lolaspeak.lolaspeak.networking.model.pronunciation

import android.os.Parcel
import android.os.Parcelable
import com.facebook.appevents.iap.InAppPurchaseConstants
import com.mixpanel.android.util.MPConstants
data class PronunciationProb(
    val prob: Double,
    val symb: String
)
