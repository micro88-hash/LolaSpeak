package com.lolaspeak.lolaspeak.networking.model.leaderboard

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
data class LeaderboardAvatarRequest(
    @SerializedName("avatar_url")
    val avatarUrl: String
)
