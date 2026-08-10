package com.lolaspeak.lolaspeak.networking.model.common

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class AlignedTextItem(
    val start: Float,
    val end: Float,
    val word: String
) : Parcelable
