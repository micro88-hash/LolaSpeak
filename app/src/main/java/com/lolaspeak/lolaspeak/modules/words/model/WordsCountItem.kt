package com.lolaspeak.lolaspeak.modules.words.model

import android.os.Parcel
import android.os.Parcelable

data class WordsCountItem(
    val count: Int,
    val selected: Boolean,
    val available: Boolean
) : Parcelable {

    constructor(parcel: Parcel) : this(
        parcel.readInt(),
        parcel.readByte() != 0.toByte(),
        parcel.readByte() != 0.toByte()
    )

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeInt(count)
        parcel.writeByte(if (selected) 1 else 0)
        parcel.writeByte(if (available) 1 else 0)
    }

    override fun describeContents(): Int = 0

    companion object CREATOR : Parcelable.Creator<WordsCountItem> {
        override fun createFromParcel(parcel: Parcel): WordsCountItem {
            return WordsCountItem(parcel)
        }

        override fun newArray(size: Int): Array<WordsCountItem?> {
            return arrayOfNulls(size)
        }
    }
}
