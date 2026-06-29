package com.lolaspeak.lolaspeak.modules.words.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize
@Parcelize
data class WordsCountItem(
    val available: Boolean,
    val count: Int,
    val selected: Boolean
) : Parcelable
