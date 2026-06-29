package com.lolaspeak.lolaspeak.extensions

import android.animation.Animator
import android.animation.AnimatorListenerAdapter
import android.app.Activity
import android.content.Context
import android.content.res.Resources
import android.graphics.Rect
import android.view.MotionEvent
import android.view.View
import android.view.Window
import android.view.inputmethod.InputMethodManager
import androidx.core.app.NotificationCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
fun gone(view: View) {
    gone$default(view, false, 0L, 3, null)
}

fun gone(view: View, z: Boolean) {
    gone$default(view, z, 0L, 2, null)
}

fun invisible(view: View) {
    invisible$default(view, false, 0L, 3, null)
}

fun invisible(view: View, z: Boolean) {
    invisible$default(view, z, 0L, 2, null)
}

fun visible(view: View) {
    visible$default(view, false, 0L, 3, null)
}

fun visible(view: View, z: Boolean) {
    visible$default(view, z, 0L, 2, null)
}

fun visible(view: View, z: Boolean, j: Long) {
    if (z) {
    Intrinsics.checkNotNull(view.animate().alpha(1.0f).setDuration(j).setListener(AnimatorListenerAdapter() {                 override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    void onAnimationStart(Animator animation) {
    super.onAnimationStart(animation)
    view.setVisibility(0)
    }))
    } else {
    view.setVisibility(0)
    view.setAlpha(1.0f)
}

fun invisible(view: View, z: Boolean, j: Long) {
    hide(view, 4, z, j)
}

fun gone(view: View, z: Boolean, j: Long) {
    hide(view, 8, z, j)
}

fun performHapticFeedback(view: View) {
    view.performHapticFeedback(0, 3)
}

fun isVisibleOnScreen(view: View) {
    val rect: Rect = Rect()
    return view.getGlobalVisibleRect(rect) && Rect.intersects(rect, Rect(0, 0, Resources.getSystem().getDisplayMetrics().widthPixels, Resources.getSystem().getDisplayMetrics().heightPixels))
}

fun isTouchEventInsideView(view: View, event: MotionEvent) {
    val iArr: Array<Int> = int[2]
    view.getLocationOnScreen(iArr)
    val i: Int = iArr[0]
    val i2: Int = iArr[1]
    val width: Int = view.getWidth() + i
    val height: Int = view.getHeight() + i2
    val rawX: Float = event.getRawX()
    val rawY: Float = event.getRawY()
    return rawX >= ((float) i) && rawX <= ((float) width) && rawY >= ((float) i2) && rawY <= ((float) height)
}

fun showKeyboard(view: View) {
    view.setFocusable(true)
    view.setFocusableInTouchMode(true)
    view.post(Runnable() {             override // java.lang.Runnable
    void run() {
    ViewExtKt.showKeyboard$lambda$0(view)
    })
}

fun hideKeyboard(view: View) {
    view.clearFocus()
    val context: Context = view.getContext()
    val activity: Activity = context instanceof Activity ? (Activity) context : null
    val window: Window = activity != null ? activity.getWindow() : null
    if (window != null) {
    WindowInsetsControllerCompat(window, view).hide(WindowInsetsCompat.Type.ime())
    return
    val systemService: Any = view.getContext().getSystemService("input_method")
    Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager")
    ((InputMethodManager) systemService).hideSoftInputFromWindow(view.getWindowToken(), 0)
}
