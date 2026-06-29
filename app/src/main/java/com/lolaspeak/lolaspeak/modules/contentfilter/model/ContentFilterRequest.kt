package com.lolaspeak.lolaspeak.modules.contentfilter.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize
@Parcelize
data class ContentFilterRequest(
    val categories: List<ContentCategory>,
    val kind: ContentFilterKind
) : Parcelable
