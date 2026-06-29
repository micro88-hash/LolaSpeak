package com.lolaspeak.lolaspeak.helpers

import android.content.Context
import android.view.View
import com.facebook.appevents.AppEventsConstants
import com.revenuecat.purchases.common.Constants
import kotlin.Pair
import kotlin.jvm.JvmStatic
object UIHelper {
    private var xi: ,
    fun px2dip(context: Context, pxValue: Float): Int {
        return (int) ((pxValue / context.getResources().getDisplayMetrics().density) + 0.5f)
    }
    fun getRelativeTop(theView: View, topView: View): Int {
        if (Intrinsics.areEqual(theView.getParent(), topView)) {
        return theView.getTop()
        val top: Int = theView.getTop()
        val parent: Any = theView.getParent()
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View")
        return top + getRelativeTop((View) parent, topView)
    }
    fun formatSecondsTo_mm_ss(durationInSeconds: Int): String {
        val i: Int = durationInSeconds / 60
        val i2: Int = durationInSeconds % 60
        return i + Constants.SUBS_ID_BASE_PLAN_ID_SEPARATOR + (i2 < 10 ? AppEventsConstants.EVENT_PARAM_VALUE_NO + i2 : String.valueOf(i2))
    }
    fun calculateSizeToFit(originalWidth: Int, originalHeight: Int, maxWidth: Int, maxHeight: Int): Integer> {
        val f: Float = originalWidth / originalHeight
        if (originalWidth > maxWidth) {
        originalHeight = (int) (maxWidth / f)
        originalWidth = maxWidth
        if (originalHeight > maxHeight) {
        originalWidth = (int) (maxHeight * f)
        } else {
        maxHeight = originalHeight
        return Pair<>(Integer.valueOf(originalWidth), Integer.valueOf(maxHeight))
    }
}
