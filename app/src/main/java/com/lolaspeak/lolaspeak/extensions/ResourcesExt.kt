package com.lolaspeak.lolaspeak.extensions

import android.content.res.Resources
import android.view.View

val Resources.isRtl: Boolean
    get() = configuration.layoutDirection == View.LAYOUT_DIRECTION_RTL

val Resources.layoutDirectionSign: Int
    get() = if (isRtl) -1 else 1
