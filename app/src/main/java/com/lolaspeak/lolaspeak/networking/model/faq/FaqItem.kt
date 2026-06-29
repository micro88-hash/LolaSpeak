package com.lolaspeak.lolaspeak.networking.model.faq

import android.os.Parcelable
import kotlinx.parcelize.Parcelize
@Parcelize
data class FaqItem(
    val description: String,
    val id: Int,
    val keywords: String,
    val name: String,
    val position: Int
) : Parcelable
