package com.lolaspeak.lolaspeak.components

import android.content.res.Resources
import android.graphics.Rect
import android.view.View
import androidx.recyclerview.widget.RecyclerView
import com.facebook.appevents.internal.ViewHierarchyConstants
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt
class RecyclerViewSpacerItemDecoration {
    private var xi: ,
    private val skipFirstItem: Boolean
    private val verticalSpacing: Int
    fun RecyclerViewSpacerItemDecoration(): public {
        this(0, 0, false, 7, null)
    }
    fun RecyclerViewSpacerItemDecoration(i: Int, i2: Int, z: Boolean): public {
        verticalSpacing = i
        horizontalSpacing = i2
        skipFirstItem = z
    }
    fun getItemOffsets(outRect: Rect, view: View, parent: RecyclerView, state: State): Unit {
        super.getItemOffsets(outRect, view, parent, state)
        val adapter: Adapter = parent.getAdapter()
        val itemCount: Int = adapter != null ? adapter.getItemCount() : 0
        val childAdapterPosition: Int = parent.getChildAdapterPosition(view)
        if (childAdapterPosition != itemCount - 1) {
        if (skipFirstItem && childAdapterPosition == 0) {
        return
        outRect.bottom = verticalSpacing
        val resources: Resources = view.getResources()
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)")
        if (ResourcesExtKt.isRtl(resources)) {
        outRect.left = horizontalSpacing
        } else {
        outRect.right = horizontalSpacing
    }
}
