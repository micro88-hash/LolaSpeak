package com.lolaspeak.lolaspeak.modules.studybuddyreward.model

import android.os.Parcel
import android.os.Parcelable

data class StudyBuddyResultItem(
    val text: String,
    val isCorrect: Boolean
) : Parcelable {

    constructor(parcel: Parcel) : this(
        parcel.readString() ?: "",
        parcel.readByte() != 0.toByte()
    )

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeString(text)
        parcel.writeByte(if (isCorrect) 1 else 0)
    }

    override fun describeContents(): Int = 0

    companion object CREATOR : Parcelable.Creator<StudyBuddyResultItem> {
        override fun createFromParcel(parcel: Parcel): StudyBuddyResultItem {
            return StudyBuddyResultItem(parcel)
        }

        override fun newArray(size: Int): Array<StudyBuddyResultItem?> {
            return arrayOfNulls(size)
        }
    }
}
