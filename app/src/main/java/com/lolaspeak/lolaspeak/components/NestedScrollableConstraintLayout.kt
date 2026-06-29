package com.lolaspeak.lolaspeak.components

import android.content.Context
import android.util.AttributeSet
import android.view.MotionEvent
import androidx.constraintlayout.widget.ConstraintLayout
import io.sentry.Session
class NestedScrollableConstraintLayout : ConstraintLayout {
    private var xi: ,
    fun NestedScrollableConstraintLayout(context: Context, attrs: AttributeSet): public {
        super(context, attrs)
    }
    fun onInterceptTouchEvent(e: MotionEvent): Boolean {
        getParent().requestDisallowInterceptTouchEvent(true)
        return super.onInterceptTouchEvent(e)
    }
}
