package com.lolaspeak.lolaspeak.modules.contentfilter.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class ContentFilter(
    val kind: ContentFilterKind,
    val id: String,
    val categoryId: String = "",
    val titleText: String = "",
    val titleResId: Int = 0,
    val imageUrl: String = "",
    val imageResId: Int = 0
) : Parcelable
