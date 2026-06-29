package com.lolaspeak.lolaspeak.extensions

import android.view.View
import android.view.ViewGroup
fun getGroupEnabled(viewGroup: ViewGroup) {
    return viewGroup.isEnabled()
}

fun setGroupEnabled(viewGroup: ViewGroup, z: Boolean) {
    viewGroup.setEnabled(z)
    val childCount: Int = viewGroup.getChildCount()
    for (int i = 0 i < childCount i++) {
    val childAt: View = viewGroup.getChildAt(i)
    childAt.setEnabled(z)
    if (childAt instanceof ViewGroup) {
    setGroupEnabled((ViewGroup) childAt, z)
}
