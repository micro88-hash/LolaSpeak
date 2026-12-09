package com.lolaspeak.lolaspeak.networking.model.faq

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class FaqItem(
    val id: Int,
    val name: String,
    val description: String,
    val keywords: String,
    val position: Int
) : Parcelable
