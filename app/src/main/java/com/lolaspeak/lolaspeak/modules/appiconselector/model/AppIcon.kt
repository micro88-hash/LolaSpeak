package com.lolaspeak.lolaspeak.modules.appiconselector.model

import androidx.annotation.DrawableRes

data class AppIcon(
    val id: Int,
    val component: String,
    @DrawableRes val iconResource: Int
)
