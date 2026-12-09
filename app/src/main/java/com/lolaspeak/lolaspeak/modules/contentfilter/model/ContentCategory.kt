package com.lolaspeak.lolaspeak.modules.contentfilter.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class ContentCategory(
    val categoryId: String = "",
    val id: String = "",
    val image: String = "",
    val position: Int = 0,
    var title: String = "",
    val titleLocalized: Map<String, String> = LinkedHashMap()
) : Parcelable
