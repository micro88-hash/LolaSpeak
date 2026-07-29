package com.lolaspeak.lolaspeak.modules.sortkindselector.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class SortKindItem(
    val kind: SortKind,
    val isSelected: Boolean
) : Parcelable
