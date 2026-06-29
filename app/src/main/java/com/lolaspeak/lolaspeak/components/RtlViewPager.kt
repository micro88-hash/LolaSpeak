package com.lolaspeak.lolaspeak.components

import android.content.Context
import android.content.res.Resources
import android.util.AttributeSet
import androidx.viewpager.widget.ViewPager
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt
import io.sentry.Session
class RtlViewPager : ViewPager {
    private var xi: ,
    fun RtlViewPager(context: Context, attributeSet: AttributeSet): public {
        super(context, attributeSet)
    }
    fun setCurrentItem(item: Int): Unit {
        val resources: Resources = getResources()
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)")
        if (ResourcesExtKt.isRtl(resources)) {
        item = (getChildCount() - 1) - item
        super.setCurrentItem(item)
    }
    fun setCurrentItem(item: Int, smoothScroll: Boolean): Unit {
        val resources: Resources = getResources()
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)")
        if (ResourcesExtKt.isRtl(resources)) {
        item = (getChildCount() - 1) - item
        super.setCurrentItem(item, smoothScroll)
    }
}
