package com.lolaspeak.lolaspeak.modules.sortkindselector.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize
@Parcelize
data class SortKindItem(
    val isSelected: Boolean,
    val kind: SortKind
) : Parcelable
