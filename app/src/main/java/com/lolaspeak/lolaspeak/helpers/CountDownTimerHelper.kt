package com.lolaspeak.lolaspeak.helpers

import android.os.CountDownTimer
import com.facebook.appevents.AppEventsConstants
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs
import kotlin.Unit
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function4
class CountDownTimerHelper {
    private var xi: ,
    private var onTickListener: Unit>
    private var timer: CountDownTimer
    fun start(expiresInMillis: Long, warnUntilExpiredMillis: Long): Unit {
        val countDownTimer: CountDownTimer = timer
        if (countDownTimer != null) {
        countDownTimer.cancel()
        if (expiresInMillis > 0) {
        timer = CountDownTimer(expiresInMillis) {                 override // android.os.CountDownTimer
        void onTick(long millisUntilFinished) {
        Function4 function4
        val j: Long = 60
        val j2: Long = j * 1000
        val j3: Long = j * j2
        val j4: Long = millisUntilFinished / j3
        val j5: Long = millisUntilFinished % j3
        val j6: Long = j5 / j2
        val j7: Long = (j5 % j2) / 1000
        val valueOf: String = j7 < 10 ? AppEventsConstants.EVENT_PARAM_VALUE_NO + j7 : String.valueOf(j7)
        val valueOf2: String = j6 < 10 ? AppEventsConstants.EVENT_PARAM_VALUE_NO + j6 : String.valueOf(j6)
        val valueOf3: String = j4 < 10 ? AppEventsConstants.EVENT_PARAM_VALUE_NO + j4 : String.valueOf(j4)
        function4 = onTickListener
        if (function4 != null) {
        function4.invoke(valueOf3, valueOf2, valueOf, Boolean.valueOf(millisUntilFinished < warnUntilExpiredMillis))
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
        Function4<? super String, ? super String, ? super String, ? super Boolean, Unit> function4 = onTickListener
        if (function4 != null) {
        function4.invoke("00", "00", "00", true)
        val function0: Function0<Unit> = onFinishListener
        if (function0 != null) {
        function0.invoke()
    }
    fun setOnFinishListener(listener: Function0<Unit>): Unit {
        onFinishListener = listener
    }
    fun setOnTickListener(listener: Function4<String, String, String, Boolean, Unit>): Unit {
        onTickListener = listener
    }
}
