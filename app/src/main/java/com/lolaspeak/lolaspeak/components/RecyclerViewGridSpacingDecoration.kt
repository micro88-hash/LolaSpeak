package com.lolaspeak.lolaspeak.components

import android.content.res.Resources
import android.graphics.Rect
import android.view.View
import androidx.recyclerview.widget.RecyclerView
import com.facebook.appevents.internal.ViewHierarchyConstants
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt
class RecyclerViewGridSpacingDecoration {
    private var xi: ,
    private val spanCount: Int
    private val verticalSpacing: Int
    fun RecyclerViewGridSpacingDecoration(i: Int, i2: Int, i3: Int): public {
        spanCount = i
        verticalSpacing = i2
        horizontalSpacing = i3
    }
    fun getItemOffsets(outRect: Rect, view: View, parent: RecyclerView, state: State): Unit {
        val childAdapterPosition: Int = parent.getChildAdapterPosition(view)
        if (childAdapterPosition == -1) {
        return
        val i: Int = spanCount
        val i2: Int = childAdapterPosition % i
        val i3: Int = horizontalSpacing
        val i4: Int = (i2 * i3) / i
        val i5: Int = i3 - (((i2 + 1) * i3) / i)
        val resources: Resources = view.getResources()
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)")
        if (ResourcesExtKt.getLayoutDirectionSign(resources) == 1) {
        outRect.left = i4
        outRect.right = i5
        } else {
        outRect.left = i5
        outRect.right = i4
        if (childAdapterPosition >= spanCount) {
        outRect.top = verticalSpacing
    }
}
