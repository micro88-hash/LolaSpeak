package com.lolaspeak.lolaspeak.extensions

import android.animation.Animator
import android.animation.AnimatorListenerAdapter
import android.app.Activity
import android.content.Context
import android.content.res.Resources
import android.graphics.Rect
import android.view.HapticFeedbackConstants
import android.view.MotionEvent
import android.view.View
import android.view.inputmethod.InputMethodManager
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat

@JvmOverloads
fun View.visible(animate: Boolean = true, duration: Long = 200L) {
    if (animate) {
        this.animate()
            .alpha(1f)
            .setDuration(duration)
            .setListener(object : AnimatorListenerAdapter() {
                override fun onAnimationStart(animation: Animator) {
                    visibility = View.VISIBLE
                }
            })
    } else {
        visibility = View.VISIBLE
        alpha = 1f
    }
}

@JvmOverloads
fun View.invisible(animate: Boolean = true, duration: Long = 200L) {
    hide(View.INVISIBLE, animate, duration)
}

@JvmOverloads
fun View.gone(animate: Boolean = true, duration: Long = 200L) {
    hide(View.GONE, animate, duration)
}

private fun View.hide(visibility: Int, animate: Boolean, duration: Long) {
    if (animate) {
        this.animate()
            .alpha(0f)
            .setDuration(duration)
            .setListener(object : AnimatorListenerAdapter() {
                override fun onAnimationEnd(animation: Animator) {
                    this@hide.visibility = visibility
                }
            })
    } else {
        this.visibility = visibility
        alpha = 0f
    }
}

fun View.performHapticFeedback() {
    performHapticFeedback(
        HapticFeedbackConstants.LONG_PRESS,
        HapticFeedbackConstants.FLAG_IGNORE_VIEW_SETTING,
    )
}

fun View.isVisibleOnScreen(): Boolean {
    val rect = Rect()
    return getGlobalVisibleRect(rect) &&
        Rect.intersects(
            rect,
            Rect(
                0,
                0,
                Resources.getSystem().displayMetrics.widthPixels,
                Resources.getSystem().displayMetrics.heightPixels,
            ),
        )
}

fun View.isTouchEventInsideView(event: MotionEvent): Boolean {
    val location = IntArray(2)
    getLocationOnScreen(location)
    val left = location[0]
    val top = location[1]
    val right = left + width
    val bottom = top + height
    val rawX = event.rawX
    val rawY = event.rawY
    return rawX >= left && rawX <= right && rawY >= top && rawY <= bottom
}

fun View.showKeyboard() {
    isFocusable = true
    isFocusableInTouchMode = true
    post {
        requestFocus()
        val window = (context as? Activity)?.window
        if (window != null) {
            WindowInsetsControllerCompat(window, this).show(WindowInsetsCompat.Type.ime())
        } else {
            val inputMethodManager =
                context.getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
            inputMethodManager.showSoftInput(this, InputMethodManager.SHOW_IMPLICIT)
        }
    }
}

fun View.hideKeyboard() {
    clearFocus()
    val window = (context as? Activity)?.window
    if (window != null) {
        WindowInsetsControllerCompat(window, this).hide(WindowInsetsCompat.Type.ime())
    } else {
        val inputMethodManager =
            context.getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
        inputMethodManager.hideSoftInputFromWindow(windowToken, 0)
    }
}
