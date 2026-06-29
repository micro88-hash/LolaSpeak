package com.lolaspeak.lolaspeak.networking.model.streak

import android.os.Parcelable
import kotlinx.parcelize.Parcelize
import com.google.gson.annotations.SerializedName
@Parcelize
data class StreakData(
    val date: String,
    @SerializedName("is_freeze")
    val isFreeze: Boolean,
    val state: String
) : Parcelable
