package com.lolaspeak.lolaspeak.components

import android.animation.Animator
import android.animation.AnimatorListenerAdapter
import android.animation.AnimatorSet
import android.animation.ObjectAnimator
import android.content.Context
import android.util.AttributeSet
import android.view.View
import android.widget.FrameLayout
import androidx.exifinterface.media.ExifInterface
import io.sentry.Session
import java.util.List
import kotlin.collections.CollectionsKt
import kotlin.jvm.functions.Function2
class SimpleViewPager {
    private var xi: ,
    private var currentView: View
    private var items: T>
    fun SimpleViewPager(context: Context): public {
        this(context, null, 0, 6, null)
    }
    fun SimpleViewPager(context: Context, attributeSet: AttributeSet): public {
        this(context, attributeSet, 0, 4, null)
    }
    fun SimpleViewPager(context: Context, attributeSet: AttributeSet, i: Int): public {
        super(context, attributeSet, i)
        items = emptyList()
    }
    fun setItems(data: List<T>): Unit {
        items = data
        val i: Int = 0
        if (data.isEmpty()) {
        currentItemIndex = 0
        removeAllViews()
        currentView = null
        return
        val orNull: Any = getOrNull(items, currentItemIndex)
        if (orNull != null) {
        val valueOf: Integer = Integer.valueOf(data.indexOf(orNull))
        val num: Integer = valueOf.intValue() >= 0 ? valueOf : null
        if (num != null) {
        i = num.intValue()
        val i2: Int = i
        currentItemIndex = i2
        displayItem$default(this, i2, false, false, 4, null)
    }
    fun nextItem(): Unit {
        if (items.isEmpty()) {
        return
        displayItem((currentItemIndex + 1) % items.size(), true, false)
    }
    fun previousItem(): Unit {
        if (items.isEmpty()) {
        return
        val i: Int = currentItemIndex
        if (i - 1 < 0) {
        i = items.size()
        displayItem(i - 1, true, true)
    }
    fun displayItem(index: Int, animate: Boolean, toLeft: Boolean): Unit {
        View view
        Function2<T, Context, View> itemBinder = getItemBinder()
        val t: T = items.get(index)
        val context: Context = getContext()
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)")
        val view2: View = (View) itemBinder.invoke(t, context)
        addView(view2)
        if (animate && (view = currentView) != null) {
        Intrinsics.checkNotNull(view)
        animateTransition(view, view2, toLeft)
        } else {
        removeAllViews()
        addView(view2)
        currentView = view2
        currentItemIndex = index
    }
    fun animateTransition(oldView: View, newView: View, toLeft: Boolean): Unit {
        if (getResources().getConfiguration().getLayoutDirection() == 1) {
        toLeft = !toLeft
        val width: Float = toLeft ? -getWidth() : getWidth()
        newView.setTranslationX(width)
        val animatorSet: AnimatorSet = AnimatorSet()
        animatorSet.playTogether(ObjectAnimator.ofFloat(oldView, "translationX", 0.0f, -width), ObjectAnimator.ofFloat(newView, "translationX", width, 0.0f))
        animatorSet.setDuration(200L)
        animatorSet.addListener(AnimatorListenerAdapter(this) {             final /* synthetic */ SimpleViewPager<T> this$0
        this$0 = this
        override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        void onAnimationEnd(Animator animation) {
        this$0.removeView(oldView)
        })
        animatorSet.start()
    }
}
