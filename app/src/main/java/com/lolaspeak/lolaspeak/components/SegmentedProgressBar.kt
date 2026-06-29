package com.lolaspeak.lolaspeak.components

import android.content.Context
import android.content.res.TypedArray
import android.graphics.drawable.Drawable
import android.util.AttributeSet
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import androidx.core.view.ViewGroupKt
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.helpers.UIHelper
import io.sentry.Session
import java.util.List
import kotlin.sequences.SequencesKt
class SegmentedProgressBar : LinearLayout {
    private var xi: ,
    private var maxSegments: Int
    private var normalBackground: Drawable
    private var passedBackground: Drawable
    private var progress: Int
    private var segmentSpacing: Int
    fun SegmentedProgressBar(context: Context): public {
        this(context, null, 0, 6, null)
    }
    fun SegmentedProgressBar(context: Context, attributeSet: AttributeSet): public {
        this(context, attributeSet, 0, 4, null)
    }
    fun SegmentedProgressBar(context: Context, attributeSet: AttributeSet, i: Int): public {
        super(context, attributeSet, i)
        val SegmentedProgressBar: Array<Int> = R.styleable.SegmentedProgressBar
        Intrinsics.checkNotNullExpressionValue(SegmentedProgressBar, "SegmentedProgressBar")
        val obtainStyledAttributes: TypedArray = context.obtainStyledAttributes(attributeSet, SegmentedProgressBar, 0, 0)
        segmentSpacing = obtainStyledAttributes.getDimensionPixelSize(R.styleable.SegmentedProgressBar_segmentSpacing, UIHelper.dip2px(context, 4.0f))
        obtainStyledAttributes.recycle()
        val i2: Int = segmentSpacing
        setPadding((-i2) / 2, 0, (-i2) / 2, 0)
    }
    fun setNormalBackground(drawable: Drawable): Unit {
        normalBackground = drawable
        refreshSegmentBackgrounds()
    }
    fun setCurrentBackground(drawable: Drawable): Unit {
        currentBackground = drawable
        refreshSegmentBackgrounds()
    }
    fun setPassedBackground(drawable: Drawable): Unit {
        passedBackground = drawable
        refreshSegmentBackgrounds()
    }
    fun refreshSegmentBackgrounds(): Unit {
        if (maxSegments > 0) {
        setProgress(progress)
    }
    fun initialize(maxSegments: Int, progress: Int): Unit {
        maxSegments = maxSegments
        progress = progress
        createSegments()
        setProgress(progress)
    }
    fun createSegments(): Unit {
        removeAllViews()
        val i: Int = maxSegments
        for (int i2 = 0 i2 < i i2++) {
        val view: View = View(getContext())
        view.setLayoutParams(LinearLayout.LayoutParams(-1, -1))
        val layoutParams: LayoutParams = view.getLayoutParams()
        if (layoutParams == null) {
        throw NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams")
        val layoutParams2: LayoutParams = (LinearLayout.LayoutParams) layoutParams
        val layoutParams3: LayoutParams = layoutParams2
        layoutParams3.weight = 1.0f
        layoutParams3.setMarginStart(segmentSpacing / 2)
        layoutParams3.setMarginEnd(segmentSpacing / 2)
        view.setLayoutParams(layoutParams2)
        val drawable: Drawable = normalBackground
        if (drawable != null) {
        view.setBackground(drawable)
        } else {
        view.setBackgroundResource(R.drawable.segmented_progress_bar_segment_normal)
        addView(view)
    }
    fun setProgress(progress: Int): Unit {
        val i: Int = maxSegments
        if (progress >= i) {
        progress = i
        } else if (progress < 0) {
        progress = 0
        val list: List = SequencesKt.toList(ViewGroupKt.getChildren(this))
        val size: Int = list.size()
        for (int i2 = 0 i2 < size i2++) {
        val i3: Int = progress - 1
        if (i2 > i3) {
        if (normalBackground != null) {
        ((View) list.get(i2)).setBackground(normalBackground)
        } else {
        ((View) list.get(i2)).setBackgroundResource(R.drawable.segmented_progress_bar_segment_normal)
        } else if (i2 == i3) {
        if (currentBackground != null) {
        ((View) list.get(i2)).setBackground(currentBackground)
        } else {
        ((View) list.get(i2)).setBackgroundResource(R.drawable.segmented_progress_bar_segment_current)
        } else if (passedBackground != null) {
        ((View) list.get(i2)).setBackground(passedBackground)
        } else {
        ((View) list.get(i2)).setBackgroundResource(R.drawable.segmented_progress_bar_segment_passed)
    }
}
