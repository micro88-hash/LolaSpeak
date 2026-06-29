package com.lolaspeak.lolaspeak.listeners

import android.content.Context
import android.view.MotionEvent
import android.view.View
import android.view.ViewConfiguration
import androidx.core.app.NotificationCompat
import com.facebook.appevents.internal.ViewHierarchyConstants
import kotlin.Unit
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
class TouchClickListener {
    private var k: ,
    private val clickTimeThreshold: Long
    private val onClick: Function0<Unit>
    private var onTouch: Unit>
    private var startX: Float
    private var startY: Float
    fun TouchClickListener(context: Context, onTouch: Function1<MotionEvent, Unit>, onClick: Function0<Unit>): public {
        onTouch = onTouch
        onClick = onClick
        clickTimeThreshold = 100L
        clickPositionThreshold = ViewConfiguration.get(context).getScaledTouchSlop()
    }
    fun onTouch(view: View, motionEvent: MotionEvent): Boolean {
        onTouch.invoke(motionEvent)
        val action: Int = motionEvent.getAction()
        if (action == 0) {
        startX = motionEvent.getX()
        startY = motionEvent.getY()
        } else if (action == 1 && isAClick(motionEvent)) {
        onClick.invoke()
        return true
    }
    fun isAClick(event: MotionEvent): Boolean {
        if (event.getEventTime() - event.getDownTime() >= clickTimeThreshold) {
        return Math.abs(event.getX() - startX) < ((float) clickPositionThreshold) && Math.abs(event.getY() - startY) < ((float) clickPositionThreshold)
        return true
    }
}
