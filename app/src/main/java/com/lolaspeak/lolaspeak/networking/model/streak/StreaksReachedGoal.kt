package com.lolaspeak.lolaspeak.networking.model.streak

import android.os.Parcelable
import kotlinx.parcelize.Parcelize
@Parcelize
data class StreaksReachedGoal(
    val count: Int,
    val goal: Int,
    val id: Integer,
    val type: String
) : Parcelable
