package com.lolaspeak.lolaspeak.modules.moreaboutcourse.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

class StatsItem(
    @StringRes val labelId: Int,
    @DrawableRes val gradientId: Int,
    val value: Int,
    val percentage: Int
)
