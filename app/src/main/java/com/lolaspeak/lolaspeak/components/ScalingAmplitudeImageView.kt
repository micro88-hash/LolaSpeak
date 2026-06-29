package com.lolaspeak.lolaspeak.components

import android.animation.ValueAnimator
import android.content.Context
import android.util.AttributeSet
import android.view.View
import androidx.appcompat.widget.AppCompatImageView
import io.sentry.Session
import kotlin.ranges.RangesKt
class ScalingAmplitudeImageView : AppCompatImageView {
    private var xi: ,
    private val LOG_VALUE_AT_MIN_THRESHOLD: Float
    private val MAX_EXPECTED_LOG_VALUE_FROM_ZERO: Float
    private val MIN_AMPLITUDE_THRESHOLD: Int
    private var amplitudeAnimator: ValueAnimator
    private var previousVolume: Float
    private var volume: Float
    fun ScalingAmplitudeImageView(context: Context): public {
        this(context, null, 0, 6, null)
    }
    fun ScalingAmplitudeImageView(context: Context, attributeSet: AttributeSet): public {
        this(context, attributeSet, 0, 4, null)
    }
    fun ScalingAmplitudeImageView(context: Context, attributeSet: AttributeSet, i: Int): public {
        super(context, attributeSet, i)
        val scalingAmplitudeImageView: ScalingAmplitudeImageView = this
        if (scalingAmplitudeImageView.isLaidOut() && !scalingAmplitudeImageView.isLayoutRequested()) {
        setTranslationY(getHeight() / 2.0f)
        } else {
        scalingAmplitudeImageView.addOnLayoutChangeListener(View.OnLayoutChangeListener() {                 override // android.view.View.OnLayoutChangeListener
        void onLayoutChange(View view, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
        view.removeOnLayoutChangeListener(this)
        ScalingAmplitudeImageView.setTranslationY(r0.getHeight() / 2.0f)
        })
    }
    fun calculateNormalizedAmplitude(rawValue: Int): Float {
        if (rawValue < 500) {
        return 0.0f
        return RangesKt.coerceIn((((float) Math.log10(rawValue + 1)) - LOG_VALUE_AT_MIN_THRESHOLD) / 1.8151999f, 0.0f, 1.0f)
    }
    fun setAmplitude(value: Int): Unit {
        val calculateNormalizedAmplitude: Float = calculateNormalizedAmplitude(value)
        volume = calculateNormalizedAmplitude
        if (amplitudeAnimator != null) {
        val coerceIn: Float = RangesKt.coerceIn(calculateNormalizedAmplitude - previousVolume, -0.2f, 0.2f)
        if (coerceIn > 0.0f) {
        val valueAnimator: ValueAnimator = amplitudeAnimator
        if (valueAnimator != null) {
        valueAnimator.cancel()
        val valueAnimator2: ValueAnimator = amplitudeAnimator
        if (valueAnimator2 != null) {
        val f: Float = previousVolume
        valueAnimator2.setFloatValues(f, coerceIn + f)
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
        valueAnimator5.setFloatValues(previousVolume, volume)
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
        ofFloat.setDuration(100L)
        ofFloat.addUpdateListener(ValueAnimator.AnimatorUpdateListener() {             override // android.animation.ValueAnimator.AnimatorUpdateListener
        void onAnimationUpdate(ValueAnimator valueAnimator) {
        ScalingAmplitudeImageView.createAnimator$lambda$0$0(ScalingAmplitudeImageView.this, valueAnimator)
        })
        ofFloat.start()
        amplitudeAnimator = ofFloat
    }
    private var animatedValue: Any
    private var floatValue: Float
    fun stopAnimation(): Unit {
        val valueAnimator: ValueAnimator = amplitudeAnimator
        if (valueAnimator != null) {
        valueAnimator.cancel()
        amplitudeAnimator = null
        resetVisualAppearance()
    }
    fun resetVisualAppearance(): Unit {
        setTranslationY(getHeight() / 2.0f)
    }
}
