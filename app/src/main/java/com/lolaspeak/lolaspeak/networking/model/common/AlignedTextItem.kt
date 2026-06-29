package com.lolaspeak.lolaspeak.networking.model.common

import android.os.Parcelable
import kotlinx.parcelize.Parcelize
@Parcelize
data class AlignedTextItem(
    val end: Float,
    val start: Float,
    val word: String
) : Parcelable
