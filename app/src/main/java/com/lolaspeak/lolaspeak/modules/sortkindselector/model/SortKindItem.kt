package com.lolaspeak.lolaspeak.modules.sortkindselector.model

import android.os.Parcel
import android.os.Parcelable

data class SortKindItem(
    val kind: SortKind,
    val isSelected: Boolean
) : Parcelable {

    constructor(parcel: Parcel) : this(
        (parcel.readSerializable() as? SortKind) ?: SortKind.CREATED_DESC,
        parcel.readByte() != 0.toByte()
    )

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeSerializable(kind)
        parcel.writeByte(if (isSelected) 1 else 0)
    }

    override fun describeContents(): Int = 0

    companion object CREATOR : Parcelable.Creator<SortKindItem> {
        override fun createFromParcel(parcel: Parcel): SortKindItem = SortKindItem(parcel)

        override fun newArray(size: Int): Array<SortKindItem?> = arrayOfNulls(size)
    }
}
