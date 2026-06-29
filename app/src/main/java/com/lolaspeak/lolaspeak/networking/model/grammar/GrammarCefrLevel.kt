package com.lolaspeak.lolaspeak.networking.model.grammar

import android.os.Parcelable
import kotlinx.parcelize.Parcelize
@Parcelize
data class GrammarCefrLevel(
    val id: Int,
    val name: String
) : Parcelable
