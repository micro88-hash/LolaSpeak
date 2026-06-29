package com.lolaspeak.lolaspeak.extensions

import android.content.res.Resources
fun isRtl(resources: Resources) {
    return resources.getConfiguration().getLayoutDirection() == 1
}

fun getLayoutDirectionSign(resources: Resources) {
    return isRtl(resources) ? -1 : 1
}
