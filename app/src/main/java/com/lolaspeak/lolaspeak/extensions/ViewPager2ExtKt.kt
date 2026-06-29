package com.lolaspeak.lolaspeak.extensions

import android.view.View
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.widget.ViewPager2
fun getCurrentView(viewPager2: ViewPager2) {
    val childAt: View = viewPager2.getChildAt(0)
    Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView")
    val layoutManager: LayoutManager = ((RecyclerView) childAt).getLayoutManager()
    if (layoutManager != null) {
    return layoutManager.getChildAt(viewPager2.getCurrentItem())
    return null
}
