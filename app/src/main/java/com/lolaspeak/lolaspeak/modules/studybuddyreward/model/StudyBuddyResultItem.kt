package com.lolaspeak.lolaspeak.modules.studybuddyreward.model

import android.os.Parcel
import android.os.Parcelable
import com.facebook.appevents.iap.InAppPurchaseConstants
import com.mixpanel.android.util.MPConstants
data class StudyBuddyResultItem(
    val isCorrect: Boolean,
    val text: String
)
