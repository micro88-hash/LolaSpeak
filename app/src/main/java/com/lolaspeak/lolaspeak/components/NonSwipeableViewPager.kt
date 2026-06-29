package com.lolaspeak.lolaspeak.components

import android.content.Context
import android.util.AttributeSet
import android.view.MotionEvent
import androidx.core.app.NotificationCompat
import io.sentry.Session
class NonSwipeableViewPager : RtlViewPager {
    private var xi: ,
    fun NonSwipeableViewPager(context: Context): public {
        this(context, null, 2, 0 == true ? 1 : 0)
    }
    fun NonSwipeableViewPager(context: Context, attributeSet: AttributeSet): public {
        super(context, attributeSet)
    }
    fun onTouchEvent(event: MotionEvent): Boolean {
        return swipeEnabled && super.onTouchEvent(event)
    }
    fun onInterceptTouchEvent(event: MotionEvent): Boolean {
        return swipeEnabled && super.onInterceptTouchEvent(event)
    }
    fun setSwipeEnabled(enabled: Boolean): Unit {
        swipeEnabled = enabled
    }
}
