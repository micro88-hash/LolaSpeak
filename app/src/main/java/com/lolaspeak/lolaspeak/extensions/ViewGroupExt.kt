package com.lolaspeak.lolaspeak.extensions

import android.view.ViewGroup

var ViewGroup.groupEnabled: Boolean
    get() = isEnabled
    set(value) {
        isEnabled = value
        for (i in 0 until childCount) {
            val child = getChildAt(i)
            child.isEnabled = value
            if (child is ViewGroup) {
                child.groupEnabled = value
            }
        }
    }
