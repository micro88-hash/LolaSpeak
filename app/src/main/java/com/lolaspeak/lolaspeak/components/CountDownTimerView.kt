package com.lolaspeak.lolaspeak.components

import android.content.Context
import android.os.CountDownTimer
import android.util.AttributeSet
import androidx.appcompat.widget.AppCompatTextView
import com.facebook.appevents.AppEventsConstants
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs
import com.lolaspeak.lolaspeak.R
import com.revenuecat.purchases.common.Constants
import io.sentry.Session
import kotlin.Unit
import kotlin.jvm.functions.Function0
class CountDownTimerView : AppCompatTextView {
    private var xi: ,
    private var timer: CountDownTimer
    fun CountDownTimerView(context: Context): public {
        this(context, null, 0, 6, null)
    }
    fun CountDownTimerView(context: Context, attributeSet: AttributeSet): public {
        this(context, attributeSet, 0, 4, null)
    }
    fun CountDownTimerView(context: Context, attributeSet: AttributeSet, i: Int): public {
        super(context, attributeSet, i)
    }
    fun start(expiresInMillis: Long, warnUntilExpiredMillis: Long): Unit {
        val countDownTimer: CountDownTimer = timer
        if (countDownTimer != null) {
        countDownTimer.cancel()
        if (expiresInMillis > 0) {
        setTextColor(-1)
        timer = CountDownTimer(expiresInMillis) {                 override // android.os.CountDownTimer
        void onTick(long millisUntilFinished) {
        val j: Long = 60
        val j2: Long = j * 1000
        val j3: Long = j * j2
        val j4: Long = millisUntilFinished / j3
        val j5: Long = millisUntilFinished % j3
        val j6: Long = j5 / j2
        val j7: Long = (j5 % j2) / 1000
        setText((j4 < 10 ? AppEventsConstants.EVENT_PARAM_VALUE_NO + j4 : String.valueOf(j4)) + Constants.SUBS_ID_BASE_PLAN_ID_SEPARATOR + (j6 < 10 ? AppEventsConstants.EVENT_PARAM_VALUE_NO + j6 : String.valueOf(j6)) + Constants.SUBS_ID_BASE_PLAN_ID_SEPARATOR + (j7 < 10 ? AppEventsConstants.EVENT_PARAM_VALUE_NO + j7 : String.valueOf(j7)))
        if (millisUntilFinished < warnUntilExpiredMillis) {
        val countDownTimerView: CountDownTimerView = this
        countDownTimerView.setTextColor(countDownTimerView.getContext().getColor(R.color.warnings_red))
        override // android.os.CountDownTimer
        void onFinish() {
        onFinish()
        }.start()
        } else {
        onFinish()
    }
    fun stop(): Unit {
        val countDownTimer: CountDownTimer = timer
        if (countDownTimer != null) {
        countDownTimer.cancel()
    }
    fun onFinish(): Unit {
        setText("00:00:00")
        setTextColor(getContext().getColor(R.color.warnings_red))
        val function0: Function0<Unit> = onFinishListener
        if (function0 != null) {
        function0.invoke()
    }
    fun setOnFinishListener(listener: Function0<Unit>): Unit {
        onFinishListener = listener
    }
    fun onDetachedFromWindow(): Unit {
        super.onDetachedFromWindow()
        val countDownTimer: CountDownTimer = timer
        if (countDownTimer != null) {
        countDownTimer.cancel()
    }
}
