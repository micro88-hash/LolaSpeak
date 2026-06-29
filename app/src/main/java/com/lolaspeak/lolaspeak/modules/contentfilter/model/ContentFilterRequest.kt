package com.lolaspeak.lolaspeak.modules.contentfilter.model

import android.os.Parcel
import android.os.Parcelable
import com.facebook.appevents.iap.InAppPurchaseConstants
import com.mixpanel.android.util.MPConstants
import java.util.List
data class ContentFilterRequest(
    val categories: List<ContentCategory>,
    val kind: ContentFilterKind
)
