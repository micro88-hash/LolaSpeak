package com.lolaspeak.lolaspeak.modules.contentfilter.model

import android.os.Parcel
import android.os.Parcelable

data class ContentFilter(
    val kind: ContentFilterKind,
    val id: String,
    val categoryId: String = "",
    val titleText: String = "",
    val titleResId: Int = 0,
    val imageUrl: String = "",
    val imageResId: Int = 0
) : Parcelable {

    constructor(parcel: Parcel) : this(
        kind = ContentFilterKind.valueOf(parcel.readString() ?: ""),
        id = parcel.readString() ?: "",
        categoryId = parcel.readString() ?: "",
        titleText = parcel.readString() ?: "",
        titleResId = parcel.readInt(),
        imageUrl = parcel.readString() ?: "",
        imageResId = parcel.readInt()
    )

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeString(kind.toString())
        parcel.writeString(id)
        parcel.writeString(categoryId)
        parcel.writeString(titleText)
        parcel.writeInt(titleResId)
        parcel.writeString(imageUrl)
        parcel.writeInt(imageResId)
    }

    override fun describeContents(): Int = 0

    companion object CREATOR : Parcelable.Creator<ContentFilter> {
        override fun createFromParcel(parcel: Parcel): ContentFilter = ContentFilter(parcel)

        override fun newArray(size: Int): Array<ContentFilter?> = arrayOfNulls(size)
    }
}
