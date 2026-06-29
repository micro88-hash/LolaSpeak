package com.lolaspeak.lolaspeak.modules.words.model

import android.os.Parcel
import android.os.Parcelable
import com.facebook.appevents.iap.InAppPurchaseConstants
import com.mixpanel.android.util.MPConstants
data class WordsCountItem(
    val available: Boolean,
    val count: Int,
    val selected: Boolean
)
