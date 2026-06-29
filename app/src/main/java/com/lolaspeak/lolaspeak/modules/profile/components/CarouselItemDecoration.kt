package com.lolaspeak.lolaspeak.modules.profile.components

import android.graphics.Rect
import android.view.View
import androidx.recyclerview.widget.RecyclerView
import com.facebook.appevents.internal.ViewHierarchyConstants
class CarouselItemDecoration {
    private var xi: ,
    fun CarouselItemDecoration(i: Int): public {
        spacing = i
    }
    fun getItemOffsets(outRect: Rect, view: View, parent: RecyclerView, state: State): Unit {
        outRect.left = spacing / 2
        outRect.right = spacing / 2
    }
}
