package com.lolaspeak.lolaspeak.modules.contentfilter.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class ContentFilterRequest(
    val kind: ContentFilterKind,
    val categories: List<ContentCategory>?
) : Parcelable
