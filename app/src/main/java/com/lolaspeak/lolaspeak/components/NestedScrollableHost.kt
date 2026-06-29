package com.lolaspeak.lolaspeak.components

import android.content.Context
import android.util.AttributeSet
import android.view.MotionEvent
import android.view.View
import android.view.ViewConfiguration
import android.widget.FrameLayout
import androidx.viewpager2.widget.ViewPager2
import io.sentry.Session
import io.sentry.protocol.Device
class NestedScrollableHost : FrameLayout {
    private var xi: ,
    private var initialY: Float
    private var touchSlop: Int
    fun NestedScrollableHost(context: Context): public {
        super(context)
        touchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop()
    }
    fun NestedScrollableHost(context: Context, attributeSet: AttributeSet): public {
        super(context, attributeSet)
        touchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop()
    }
    fun getParentViewPager(): ViewPager2 {
        /*
        r2 = this
        val r2: ViewParent = r2.getParent()
        val r0: Boolean = r2 instanceof android.view.View
        r1 = 0
        if (r0 == 0) goto Lc
        val r2: View = (android.view.View) r2
        goto Ld
        Lc:
        r2 = r1
        Ld:
        if (r2 == 0) goto L1e
        val r0: Boolean = r2 instanceof androidx.viewpager2.widget.ViewPager2
        if (r0 != 0) goto L1e
        val r2: ViewParent = r2.getParent()
        val r0: Boolean = r2 instanceof android.view.View
        if (r0 == 0) goto Lc
        val r2: View = (android.view.View) r2
        goto Ld
        L1e:
        val r0: Boolean = r2 instanceof androidx.viewpager2.widget.ViewPager2
        if (r0 == 0) goto L25
        val r2: ViewPager2 = (androidx.viewpager2.widget.ViewPager2) r2
        return r2
        L25:
        return r1
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.components.NestedScrollableHost.getParentViewPager():androidx.viewpager2.widget.ViewPager2")
    }
    fun getChild(): View {
        if (getChildCount() > 0) {
        return getChildAt(0)
        return null
    }
    fun canChildScroll(orientation: Int, delta: Float): Boolean {
        val i: Int = -((int) Math.signum(delta))
        if (orientation == 0) {
        val child: View = getChild()
        if (child != null) {
        return child.canScrollHorizontally(i)
        return false
        if (orientation == 1) {
        val child2: View = getChild()
        if (child2 != null) {
        return child2.canScrollVertically(i)
        return false
        throw IllegalArgumentException()
    }
    fun onInterceptTouchEvent(e: MotionEvent): Boolean {
        handleInterceptTouchEvent(e)
        return super.onInterceptTouchEvent(e)
    }
    fun handleInterceptTouchEvent(e: MotionEvent): Unit {
        val parentViewPager: ViewPager2 = getParentViewPager()
        if (parentViewPager != null) {
        val orientation: Int = parentViewPager.getOrientation()
        if (canChildScroll(orientation, -1.0f) || canChildScroll(orientation, 1.0f)) {
        if (e.getAction() == 0) {
        initialX = e.getX()
        initialY = e.getY()
        getParent().requestDisallowInterceptTouchEvent(true)
        return
        if (e.getAction() == 2) {
        val x: Float = e.getX() - initialX
        val y: Float = e.getY() - initialY
        val z: Boolean = orientation == 0
        val abs: Float = Math.abs(x) * (z ? 0.5f : 1.0f)
        val abs2: Float = Math.abs(y) * (z ? 1.0f : 0.5f)
        val i: Int = touchSlop
        if (abs > i || abs2 > i) {
        if (z == (abs2 > abs)) {
        getParent().requestDisallowInterceptTouchEvent(false)
        return
        if (!z) {
        x = y
        if (canChildScroll(orientation, x)) {
        getParent().requestDisallowInterceptTouchEvent(true)
    }
}
