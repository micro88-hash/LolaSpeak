package com.lolaspeak.lolaspeak.networking.model.streak

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class StreaksReachedGoal(
    val goal: Int,
    val type: String,
    val count: Int,
    val id: Int?
) : Parcelable
