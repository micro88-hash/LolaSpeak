package com.lolaspeak.lolaspeak.components

import android.content.Context
import android.content.res.Resources
import android.util.AttributeSet
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import androidx.viewpager.widget.PagerAdapter
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt
import io.sentry.Session
class StaticViewPager : RtlViewPager {
    private var xi: ,
    fun onInterceptTouchEvent(ev: MotionEvent): Boolean {
        return false
    }
    fun onTouchEvent(ev: MotionEvent): Boolean {
        return false
    }
    fun StaticViewPager(context: Context, attributeSet: AttributeSet): public {
        super(context, attributeSet)
    }
    fun onAttachedToWindow(): Unit {
        super.onAttachedToWindow()
        val childCount: Int = getChildCount()
        setOffscreenPageLimit(childCount - 1)
        setAdapter(PagerAdapter() {             override // androidx.viewpager.widget.PagerAdapter
        void destroyItem(ViewGroup container, int position, Object object) {
        override // androidx.viewpager.widget.PagerAdapter
        boolean isViewFromObject(View arg0, Object arg1) {
        val arg0: return == arg1
        override // androidx.viewpager.widget.PagerAdapter
        Object instantiateItem(ViewGroup container, int position) {
        val resources: Resources = StaticViewPager.getResources()
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)")
        if (ResourcesExtKt.isRtl(resources)) {
        position = (childCount - 1) - position
        val childAt: View = container.getChildAt(position)
        Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)")
        return childAt
        override // androidx.viewpager.widget.PagerAdapter
        /* renamed from: getCount, reason: from getter */
        int get$childrenCount() {
        return childCount
        })
        setCurrentItem(0)
    }
}
