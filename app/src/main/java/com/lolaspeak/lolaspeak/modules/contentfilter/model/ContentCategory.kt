package com.lolaspeak.lolaspeak.modules.contentfilter.model

import android.os.Parcel
import android.os.Parcelable

data class ContentCategory(
    val categoryId: String = "",
    val id: String = "",
    val image: String = "",
    val position: Int = 0,
    var title: String = "",
    val titleLocalized: Map<String, String> = LinkedHashMap()
) : Parcelable {

    constructor(parcel: Parcel) : this(
        categoryId = parcel.readString() ?: "",
        id = parcel.readString() ?: "",
        image = parcel.readString() ?: "",
        position = parcel.readInt(),
        title = parcel.readString() ?: ""
    )

    fun localize(language: String) {
        title = titleLocalized[language] ?: title
    }

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeString(categoryId)
        parcel.writeString(id)
        parcel.writeString(image)
        parcel.writeInt(position)
        parcel.writeString(title)
    }

    override fun describeContents(): Int = 0

    companion object CREATOR : Parcelable.Creator<ContentCategory> {
        override fun createFromParcel(parcel: Parcel): ContentCategory = ContentCategory(parcel)

        override fun newArray(size: Int): Array<ContentCategory?> = arrayOfNulls(size)
    }
}
