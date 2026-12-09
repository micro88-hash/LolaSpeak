package com.lolaspeak.lolaspeak.networking.model.practice

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class WordIndex(
    var start: Int,
    var end: Int,
) : Parcelable {

    fun contains(other: WordIndex): Boolean =
        start <= other.start && end >= other.end
}
