package com.lolaspeak.lolaspeak.listeners

import android.os.Handler
import android.os.Looper
import android.view.MotionEvent
import android.view.View
import androidx.core.app.NotificationCompat
class LongTapAndReleaseListener {
    private var xi: ,
    private val handler: Handler
    fun onTouch(v: View, event: MotionEvent): Boolean {
        val action: Int = event.getAction()
        if (action == 0) {
        handler.removeCallbacksAndMessages(null)
        handler.postDelayed(Runnable() {                 override // java.lang.Runnable
        void run() {
        LongTapAndReleaseListener.onActionStart()
        }, clickThreshold)
        } else if (action == 1) {
        if (isAClick(event)) {
        handler.removeCallbacksAndMessages(null)
        v.performClick()
        } else {
        onActionEnd()
        return true
    }
    fun isAClick(event: MotionEvent): Boolean {
        return event.getEventTime() - event.getDownTime() < clickThreshold
    }
}
