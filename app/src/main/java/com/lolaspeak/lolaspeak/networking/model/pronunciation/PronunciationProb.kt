package com.lolaspeak.lolaspeak.networking.model.pronunciation

import android.os.Parcelable
import kotlinx.parcelize.Parcelize
@Parcelize
data class PronunciationProb(
    val prob: Double,
    val symb: String
) : Parcelable
