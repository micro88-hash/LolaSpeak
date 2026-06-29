package com.lolaspeak.lolaspeak.components

import android.animation.ValueAnimator
import android.content.Context
import android.content.res.TypedArray
import android.util.AttributeSet
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.LinearInterpolator
import android.widget.FrameLayout
import androidx.core.view.ViewGroupKt
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.helpers.UIHelper
import io.sentry.Session
import java.util.List
import kotlin.collections.CollectionsKt
import kotlin.ranges.RangesKt
import kotlin.sequences.SequencesKt
class ScalingAmplitudeCirclesView : FrameLayout {
    private var xi: ,
    private val MIN_AMPLITUDE: Int
    private var amplitudeAnimator: ValueAnimator
    private val maxSize: Int
    private var minSize: Int
    private var previousVolume: Float
    private var sizeDifference: Int
    private val views: List<View>
    private var volume: Float
    fun ScalingAmplitudeCirclesView(context: Context): public {
        this(context, null, 0, 6, null)
    }
    fun ScalingAmplitudeCirclesView(context: Context, attributeSet: AttributeSet): public {
        this(context, attributeSet, 0, 4, null)
    }
    fun ScalingAmplitudeCirclesView(context: Context, attributeSet: AttributeSet, i: Int): public {
        super(context, attributeSet, i)
        setClipChildren(false)
        setClipToPadding(false)
        minSize = UIHelper.dip2px(context, 72.0f)
        sizeDifference = UIHelper.dip2px(context, 48.0f)
        val i2: Int = R.layout.scaling_amplitude_circles_view
        val ScalingAmplitudeCirclesView: Array<Int> = R.styleable.ScalingAmplitudeCirclesView
        Intrinsics.checkNotNullExpressionValue(ScalingAmplitudeCirclesView, "ScalingAmplitudeCirclesView")
        val obtainStyledAttributes: TypedArray = context.obtainStyledAttributes(attributeSet, ScalingAmplitudeCirclesView, i, 0)
        minSize = RangesKt.coerceAtLeast(obtainStyledAttributes.getDimensionPixelSize(R.styleable.ScalingAmplitudeCirclesView_minCircleSize, minSize), 1)
        sizeDifference = obtainStyledAttributes.getDimensionPixelSize(R.styleable.ScalingAmplitudeCirclesView_sizeDifference, sizeDifference)
        val resourceId: Int = obtainStyledAttributes.getResourceId(R.styleable.ScalingAmplitudeCirclesView_circleLayout, i2)
        obtainStyledAttributes.recycle()
        val scalingAmplitudeCirclesView: ScalingAmplitudeCirclesView = this
        LayoutInflater.from(context).inflate(resourceId, scalingAmplitudeCirclesView)
        val list: List<View> = SequencesKt.toList(ViewGroupKt.getChildren(scalingAmplitudeCirclesView))
        views = list
        maxSize = minSize + (list.size() * sizeDifference)
        for (View view : list) {
        val layoutParams: LayoutParams = view.getLayoutParams()
        if (layoutParams != null) {
        layoutParams.width = minSize
        layoutParams.height = minSize
        view.setLayoutParams(layoutParams)
        view.setPivotX(minSize / 2.0f)
        view.setPivotY(minSize / 2.0f)
        } else {
        throw NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams")
        resetVisualAppearance()
    }
    fun setAmplitude(value: Int): Unit {
        if (amplitudeAnimator != null) {
        val log10: Float = (20 * ((float) Math.log10(RangesKt.coerceAtLeast(value - 500, 1) / 32767.0f))) + 40
        volume = log10
        if (Float.isNaN(log10) || volume < 0.0f) {
        volume = 0.0f
        if (volume > previousVolume) {
        val valueAnimator: ValueAnimator = amplitudeAnimator
        if (valueAnimator != null) {
        valueAnimator.cancel()
        val valueAnimator2: ValueAnimator = amplitudeAnimator
        if (valueAnimator2 != null) {
        valueAnimator2.setFloatValues(previousVolume, volume)
        val valueAnimator3: ValueAnimator = amplitudeAnimator
        if (valueAnimator3 != null) {
        valueAnimator3.start()
        return
        return
        val valueAnimator4: ValueAnimator = amplitudeAnimator
        if (valueAnimator4 != null) {
        valueAnimator4.cancel()
        val valueAnimator5: ValueAnimator = amplitudeAnimator
        if (valueAnimator5 != null) {
        valueAnimator5.setFloatValues(previousVolume, 0.0f)
        val valueAnimator6: ValueAnimator = amplitudeAnimator
        if (valueAnimator6 != null) {
        valueAnimator6.start()
    }
    fun startAnimation(): Unit {
        stopAnimation()
        createAnimator()
    }
    fun createAnimator(): Unit {
        previousVolume = 0.0f
        val ofFloat: ValueAnimator = ValueAnimator.ofFloat(0.0f, volume)
        amplitudeAnimator = ofFloat
        Intrinsics.checkNotNull(ofFloat)
        ofFloat.setInterpolator(LinearInterpolator())
        val valueAnimator: ValueAnimator = amplitudeAnimator
        Intrinsics.checkNotNull(valueAnimator)
        valueAnimator.setDuration(ANIMATION_DURATION)
        val valueAnimator2: ValueAnimator = amplitudeAnimator
        Intrinsics.checkNotNull(valueAnimator2)
        valueAnimator2.addUpdateListener(ValueAnimator.AnimatorUpdateListener() {             override // android.animation.ValueAnimator.AnimatorUpdateListener
        void onAnimationUpdate(ValueAnimator valueAnimator3) {
        ScalingAmplitudeCirclesView.createAnimator$lambda$0(ScalingAmplitudeCirclesView.this, valueAnimator3)
        })
        val valueAnimator3: ValueAnimator = amplitudeAnimator
        if (valueAnimator3 != null) {
        valueAnimator3.start()
    }
    private var animatedValue: Any
    private var floatValue: Float
    private var min: Int
    private var i: Int
    private var i2: Int
    private var view: View
    private var max: Int
    private var i3: Int
    private var f: Float
    fun stopAnimation(): Unit {
        val valueAnimator: ValueAnimator = amplitudeAnimator
        if (valueAnimator != null) {
        valueAnimator.cancel()
        amplitudeAnimator = null
        resetVisualAppearance()
    }
    fun resetVisualAppearance(): Unit {
        for (View view : views) {
        view.setScaleX(1.0f)
        view.setScaleY(1.0f)
    }
}
