package com.lolaspeak.lolaspeak.database.entity.practice

import android.os.Parcel

data class WordIndex(
    var start: Int,
    var end: Int,
) {
    constructor(parcel: Parcel) : this(parcel.readInt(), parcel.readInt())

    fun contains(other: WordIndex): Boolean =
        start <= other.start && end >= other.end
}
