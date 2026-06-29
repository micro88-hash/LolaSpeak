package com.lolaspeak.lolaspeak.networking.model.faq

import android.os.Parcel
import android.os.Parcelable
import com.facebook.appevents.iap.InAppPurchaseConstants
import com.mixpanel.android.util.MPConstants
data class FaqItem(
    val description: String,
    val id: Int,
    val keywords: String,
    val name: String,
    val position: Int
)
