package com.lolaspeak.lolaspeak.modules.contentfilter.model

import android.os.Parcel
import android.os.Parcelable
import com.facebook.appevents.iap.InAppPurchaseConstants
import com.mixpanel.android.util.MPConstants
import java.util.LinkedHashMap
import java.util.Map
data class ContentCategory(
    val categoryId: String,
    val id: String,
    val image: String,
    val position: Int,
    val titleLocalized: Map<String, String>
)
