package com.lolaspeak.lolaspeak.modules.contentfilter.model

import android.os.Parcel
import android.os.Parcelable

data class ContentFilterRequest(
    val kind: ContentFilterKind,
    val categories: List<ContentCategory>?
) : Parcelable {

    constructor(parcel: Parcel) : this(
        kind = ContentFilterKind.valueOf(parcel.readString() ?: ""),
        categories = parcel.createTypedArrayList(ContentCategory.CREATOR)
    )

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeString(kind.toString())
        parcel.writeTypedList(categories)
    }

    override fun describeContents(): Int = 0

    companion object CREATOR : Parcelable.Creator<ContentFilterRequest> {
        override fun createFromParcel(parcel: Parcel): ContentFilterRequest =
            ContentFilterRequest(parcel)

        override fun newArray(size: Int): Array<ContentFilterRequest?> = arrayOfNulls(size)
    }
}
