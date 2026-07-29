package com.lolaspeak.lolaspeak.extensions

import android.view.View
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.widget.ViewPager2

val ViewPager2.currentView: View?
    get() {
        val recyclerView = getChildAt(0) as RecyclerView
        return recyclerView.layoutManager?.getChildAt(currentItem)
    }

fun ViewPager2.getViewHolderAt(position: Int): RecyclerView.ViewHolder? {
    val recyclerView = getChildAt(0) as? RecyclerView ?: return null
    return recyclerView.findViewHolderForAdapterPosition(position)
}
