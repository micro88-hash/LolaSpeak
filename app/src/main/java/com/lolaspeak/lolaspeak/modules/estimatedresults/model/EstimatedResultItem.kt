package com.lolaspeak.lolaspeak.modules.estimatedresults.model

import androidx.annotation.DrawableRes
import androidx.annotation.PluralsRes
import androidx.annotation.StringRes

data class EstimatedResultItem(
    val position: Int,
    @StringRes val periodRes: Int,
    val periodValue: Int,
    val resultColor: String,
    val resultValue: Int,
    @DrawableRes val coverImage: Int,
    @PluralsRes val resultDescription: Int,
    @StringRes val learnToText: Int
)
