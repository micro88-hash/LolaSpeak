package com.lolaspeak.lolaspeak.components

import android.content.Context
import android.util.DisplayMetrics
import android.view.View
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.LinearSmoothScroller
import androidx.recyclerview.widget.LinearSnapHelper
import androidx.recyclerview.widget.RecyclerView
import com.facebook.appevents.internal.ViewHierarchyConstants
import kotlin.Unit
import kotlin.jvm.functions.Function1
class SliderLayoutManager : LinearLayoutManager {
    private var k: ,
    private var onItemSelected: Unit>
    private var recyclerView: RecyclerView
    fun SliderLayoutManager(context: Context, onItemSelected: Function1<Integer, Unit>): public {
        super(context)
        onItemSelected = onItemSelected
        setOrientation(0)
        lastSelectedPosition = -1
    }
    fun onAttachedToWindow(view: RecyclerView): Unit {
        super.onAttachedToWindow(view)
        Intrinsics.checkNotNull(view)
        recyclerView = view
        val linearSnapHelper: LinearSnapHelper = LinearSnapHelper()
        val recyclerView: RecyclerView = recyclerView
        if (recyclerView == null) {
        Intrinsics.throwUninitializedPropertyAccessException("recyclerView")
        recyclerView = null
        linearSnapHelper.attachToRecyclerView(recyclerView)
    }
    fun onLayoutChildren(recycler: Recycler, state: State): Unit {
        super.onLayoutChildren(recycler, state)
        scaleDownView()
    }
    fun scrollHorizontallyBy(dx: Int, recycler: Recycler, state: State): Int {
        if (getOrientation() != 0) {
        return 0
        val scrollHorizontallyBy: Int = super.scrollHorizontallyBy(dx, recycler, state)
        scaleDownView()
        return scrollHorizontallyBy
    }
    fun scaleDownView(): Unit {
        val width: Float = getWidth() / 2.0f
        val f: Float = 0.95f * width
        val childCount: Int = getChildCount()
        for (int i = 0 i < childCount i++) {
        val childAt: View = getChildAt(i)
        if (childAt == null) {
        return
        val abs: Float = Math.abs(width - ((getDecoratedLeft(childAt) + getDecoratedRight(childAt)) / 2.0f))
        val f2: Float = 1
        val min: Float = 1.0f - ((Math.min(f, abs) * f2) / f)
        val min2: Float = 1.0f - ((Math.min(f, abs) * 0.4f) / f)
        val min3: Float = 1.0f - ((f2 * Math.min(f, abs)) / f)
        childAt.setScaleX(min)
        childAt.setScaleY(min2)
        childAt.setAlpha(min3)
    }
    fun onScrollStateChanged(state: Int): Unit {
        super.onScrollStateChanged(state)
        if (state == 0) {
        val recyclerViewCenterX: Int = getRecyclerViewCenterX()
        val recyclerView: RecyclerView = recyclerView
        if (recyclerView == null) {
        Intrinsics.throwUninitializedPropertyAccessException("recyclerView")
        recyclerView = null
        val width: Int = recyclerView.getWidth()
        val recyclerView2: RecyclerView = recyclerView
        if (recyclerView2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("recyclerView")
        recyclerView2 = null
        val childCount: Int = recyclerView2.getChildCount()
        val i: Int = -1
        for (int i2 = 0 i2 < childCount i2++) {
        val recyclerView3: RecyclerView = recyclerView
        if (recyclerView3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("recyclerView")
        recyclerView3 = null
        val childAt: View = recyclerView3.getChildAt(i2)
        val abs: Int = Math.abs((getDecoratedLeft(childAt) + ((getDecoratedRight(childAt) - getDecoratedLeft(childAt)) / 2)) - recyclerViewCenterX)
        if (abs < width) {
        val recyclerView4: RecyclerView = recyclerView
        if (recyclerView4 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("recyclerView")
        recyclerView4 = null
        i = recyclerView4.getChildLayoutPosition(childAt)
        width = abs
        if (lastSelectedPosition != i) {
        lastSelectedPosition = i
        onItemSelected.invoke(Integer.valueOf(i))
    }
    fun getRecyclerViewCenterX(): Int {
        val recyclerView: RecyclerView = recyclerView
        val recyclerView2: RecyclerView = null
        if (recyclerView == null) {
        Intrinsics.throwUninitializedPropertyAccessException("recyclerView")
        recyclerView = null
        val right: Int = recyclerView.getRight()
        val recyclerView3: RecyclerView = recyclerView
        if (recyclerView3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("recyclerView")
        recyclerView3 = null
        val left: Int = (right - recyclerView3.getLeft()) / 2
        val recyclerView4: RecyclerView = recyclerView
        if (recyclerView4 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("recyclerView")
        } else {
        recyclerView2 = recyclerView4
        return left + recyclerView2.getLeft()
    }
    fun smoothScrollToPosition(recyclerView: RecyclerView, state: State, position: Int): Unit {
        Intrinsics.checkNotNull(recyclerView)
        val context: Context = recyclerView.getContext()
        val linearSmoothScroller: LinearSmoothScroller = LinearSmoothScroller(context) {             override // androidx.recyclerview.widget.LinearSmoothScroller
        protected int getHorizontalSnapPreference() {
        return -1
        override // androidx.recyclerview.widget.LinearSmoothScroller
        protected float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
        return 100.0f / displayMetrics.densityDpi
        }
        linearSmoothScroller.setTargetPosition(position)
        startSmoothScroll(linearSmoothScroller)
    }
}
