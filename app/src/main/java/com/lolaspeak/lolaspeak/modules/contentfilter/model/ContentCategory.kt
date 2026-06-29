package com.lolaspeak.lolaspeak.modules.contentfilter.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize
import java.util.LinkedHashMap
import java.util.Map
@Parcelize
data class ContentCategory(
    val categoryId: String,
    val id: String,
    val image: String,
    val position: Int,
    val titleLocalized: Map<String, String>
) : Parcelable
