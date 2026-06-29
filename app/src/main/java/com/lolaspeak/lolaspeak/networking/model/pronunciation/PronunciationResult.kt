package com.lolaspeak.lolaspeak.networking.model.pronunciation

import android.os.Parcel
import android.os.Parcelable
import com.facebook.appevents.iap.InAppPurchaseConstants
import com.mixpanel.android.util.MPConstants
import java.util.List
data class PronunciationResult(
    val probs: List<PronunciationProb>,
    val word: String
)
