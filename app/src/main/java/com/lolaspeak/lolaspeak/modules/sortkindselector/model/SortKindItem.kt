package com.lolaspeak.lolaspeak.modules.sortkindselector.model

import android.os.Parcel
import android.os.Parcelable
import com.facebook.appevents.iap.InAppPurchaseConstants
import com.mixpanel.android.util.MPConstants
data class SortKindItem(
    val isSelected: Boolean,
    val kind: SortKind
)
