package com.lolaspeak.lolaspeak.modules.leaderboardresult.model

import android.os.Parcel
import android.os.Parcelable
import com.facebook.appevents.iap.InAppPurchaseConstants
import com.mixpanel.android.util.MPConstants
import io.sentry.protocol.User
data class LeaderboardResultUser(
    val avatar: String,
    val username: String
)
