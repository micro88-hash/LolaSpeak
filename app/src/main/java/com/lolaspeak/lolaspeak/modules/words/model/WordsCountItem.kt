package com.lolaspeak.lolaspeak.modules.words.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class WordsCountItem(
    val count: Int,
    val selected: Boolean,
    val available: Boolean
) : Parcelable
