package com.lolaspeak.lolaspeak.extensions

import android.content.res.TypedArray

inline fun <reified T : Enum<T>> TypedArray.getEnum(index: Int, default: T): T {
    val value = getInt(index, -1)
    return if (value >= 0) {
        enumValues<T>()[value]
    } else {
        default
    }
}
