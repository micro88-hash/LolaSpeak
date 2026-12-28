package com.lolaspeak.lolaspeak.helpers

import android.os.CountDownTimer
import com.facebook.appevents.AppEventsConstants

class CountDownTimerHelper {
    private var onFinishListener: (() -> Unit)? = null
    private var onTickListener: ((hours: String, minutes: String, seconds: String, warning: Boolean) -> Unit)? = null
    private var timer: CountDownTimer? = null

    fun start(expiresInMillis: Long, warnUntilExpiredMillis: Long) {
        timer?.cancel()
        if (expiresInMillis <= 0) {
            onFinish()
            return
        }
        timer = object : CountDownTimer(expiresInMillis, 1000L) {
            override fun onTick(millisUntilFinished: Long) {
                val hours = millisUntilFinished / (60 * 60 * 1000)
                val minutes = (millisUntilFinished % (60 * 60 * 1000)) / (60 * 1000)
                val seconds = (millisUntilFinished % (60 * 1000)) / 1000
                onTickListener?.invoke(
                    formatTimeComponent(hours),
                    formatTimeComponent(minutes),
                    formatTimeComponent(seconds),
                    millisUntilFinished < warnUntilExpiredMillis,
                )
            }

            override fun onFinish() {
                this@CountDownTimerHelper.onFinish()
            }
        }.start()
    }

    fun stop() {
        timer?.cancel()
    }

    private fun onFinish() {
        onTickListener?.invoke("00", "00", "00", true)
        onFinishListener?.invoke()
    }

    fun setOnFinishListener(listener: () -> Unit) {
        onFinishListener = listener
    }

    fun setOnTickListener(
        listener: (hours: String, minutes: String, seconds: String, warning: Boolean) -> Unit,
    ) {
        onTickListener = listener
    }

    private fun formatTimeComponent(value: Long): String =
        if (value < 10) {
            AppEventsConstants.EVENT_PARAM_VALUE_NO + value
        } else {
            value.toString()
        }
}
