package com.lolaspeak.lolaspeak.networking.model.practice

import android.os.Parcelable
import kotlinx.parcelize.Parcelize
@Parcelize
data class SegmentPronunciationData(
    val id: Int,
    val text: String,
    val transcription: String
) : Parcelable
