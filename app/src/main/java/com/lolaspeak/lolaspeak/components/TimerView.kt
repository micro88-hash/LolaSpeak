package com.lolaspeak.lolaspeak.components

import android.content.Context
import android.os.Handler
import android.os.Looper
import android.util.AttributeSet
import androidx.appcompat.widget.AppCompatTextView
import com.facebook.appevents.AppEventsConstants
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs
import com.revenuecat.purchases.common.Constants
import io.sentry.Session
import kotlin.Unit
import kotlin.jvm.functions.Function2
class TimerView : AppCompatTextView {
    private var xi: ,
    private var isPaused: Boolean
    private var isRunning: Boolean
    private var onTickListener: Unit>
    private var pausedTime: Long
    private var runnable: Runnable
    private var startTime: Long
    fun TimerView(context: Context): public {
        this(context, null, 0, 6, null)
    }
    fun TimerView(context: Context, attributeSet: AttributeSet): public {
        this(context, attributeSet, 0, 4, null)
    }
    fun TimerView(context: Context, attributeSet: AttributeSet, i: Int): public {
        super(context, attributeSet, i)
        setText("00:00")
        handler = Handler(Looper.getMainLooper())
    }
    fun getIsPaused(): Boolean {
        return isPaused
    }
    fun getElapsedTimeMillis(): Long {
        if (!isRunning) {
        return 0L
        if (isPaused) {
        return pausedTime
        return System.currentTimeMillis() - startTime
    }
    fun getElapsedTimeSeconds(): Int {
        return (int) (getElapsedTimeMillis() / 1000)
    }
    fun setOnTickListener(listener: Function2<Integer, Integer, Unit>): Unit {
        onTickListener = listener
    }
    fun startTicking(): Unit {
        val runnable: Runnable = Runnable() {             override // java.lang.Runnable
        void run() {
        boolean z
        boolean z2
        long j
        Function2 function2
        Handler handler
        z = TimerView.isRunning
        if (z) {
        z2 = TimerView.isPaused
        if (z2) {
        return
        val currentTimeMillis: Long = System.currentTimeMillis()
        j = TimerView.startTime
        val i: Int = (int) ((currentTimeMillis - j) / 1000)
        val i2: Int = i / 60
        val i3: Int = i % 60
        TimerView.updateDisplay(i2, i3)
        function2 = TimerView.onTickListener
        if (function2 != null) {
        function2.invoke(Integer.valueOf(i2), Integer.valueOf(i3))
        handler = TimerView.handler
        if (handler != null) {
        handler.postDelayed(this, 1000L)
        }
        runnable = runnable
        val handler: Handler = handler
        if (handler != null) {
        handler.post(runnable)
    }
    fun updateDisplay(minutes: Int, seconds: Int): Unit {
        setText((minutes < 10 ? AppEventsConstants.EVENT_PARAM_VALUE_NO + minutes : String.valueOf(minutes)) + Constants.SUBS_ID_BASE_PLAN_ID_SEPARATOR + (seconds < 10 ? AppEventsConstants.EVENT_PARAM_VALUE_NO + seconds : String.valueOf(seconds)))
    }
    fun onDetachedFromWindow(): Unit {
        Handler handler
        super.onDetachedFromWindow()
        val runnable: Runnable = runnable
        if (runnable == null || (handler = handler) == null) {
        return
        handler.removeCallbacks(runnable)
    }
}
