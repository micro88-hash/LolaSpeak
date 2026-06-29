package com.lolaspeak.lolaspeak.components

import android.animation.Animator
import android.animation.ObjectAnimator
import android.animation.ValueAnimator
import android.content.Context
import android.content.res.TypedArray
import android.graphics.drawable.Drawable
import android.util.AttributeSet
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.FrameLayout
import android.widget.ProgressBar
import android.widget.TextView
import androidx.core.content.ContextCompat
import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.RewardProgressComponentBinding
import io.sentry.Session
import io.sentry.profilemeasurements.ProfileMeasurement
import kotlin.Pair
import kotlin.math.MathKt
class RewardProgress {
    private var k: ,
    private var _progress: Int
    private val binding: RewardProgressComponentBinding
    private var duration: Int
    private var listener: OnRewardProgressListener
    private var parentWasNotified: Boolean
    fun RewardProgress(context: Context): public {
        this(context, null, 0, 6, null)
    }
    fun RewardProgress(context: Context, attributeSet: AttributeSet): public {
        this(context, attributeSet, 0, 4, null)
    }
    fun onAnimationCancel(p0: Animator): Unit {
    }
    fun onAnimationEnd(p0: Animator): Unit {
    }
    fun onAnimationRepeat(p0: Animator): Unit {
    }
    fun onAnimationStart(p0: Animator): Unit {
    }
    fun RewardProgress(context: Context, attributeSet: AttributeSet, i: Int): public {
        super(context, attributeSet, i)
        val inflate: RewardProgressComponentBinding = RewardProgressComponentBinding.inflate(LayoutInflater.from(context), this, true)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        duration = 1000
        val RewardProgress: Array<Int> = R.styleable.RewardProgress
        Intrinsics.checkNotNullExpressionValue(RewardProgress, "RewardProgress")
        val obtainStyledAttributes: TypedArray = context.obtainStyledAttributes(attributeSet, RewardProgress, i, 0)
        val string: String = obtainStyledAttributes.getString(R.styleable.RewardProgress_progressDescription)
        val textView: TextView = inflate.progressDescription
        if (string == null) {
        string = context.getString(R.string.screen_reward_practice_correct)
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)")
        textView.setText(string)
        val drawable: Drawable = obtainStyledAttributes.getDrawable(R.styleable.RewardProgress_progressDrawable)
        drawable = drawable == null ? ContextCompat.getDrawable(context, R.drawable.bg_oscar_progress) : drawable
        inflate.progressBar.setProgressDrawable(drawable)
        if (drawable != null) {
        val intrinsicWidth: Int = drawable.getIntrinsicWidth()
        val intrinsicHeight: Int = drawable.getIntrinsicHeight()
        if (intrinsicWidth > 0 || intrinsicHeight > 0) {
        val progressBar: ProgressBar = inflate.progressBar
        Intrinsics.checkNotNullExpressionValue(progressBar, "progressBar")
        val progressBar2: ProgressBar = progressBar
        val layoutParams: LayoutParams = progressBar2.getLayoutParams()
        if (layoutParams != null) {
        layoutParams.width = intrinsicWidth
        layoutParams.height = intrinsicHeight
        progressBar2.setLayoutParams(layoutParams)
        requestLayout()
        } else {
        throw NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams")
        obtainStyledAttributes.recycle()
    }
    fun get_progress(): Int {
        return _progress
    }
    fun setProgress(i: Int): Unit {
        if (i < 0 || i == _progress) {
        val onRewardProgressListener: OnRewardProgressListener = listener
        if (onRewardProgressListener != null) {
        Pair<Double, Double> positionOfProgress = getPositionOfProgress(_progress)
        onRewardProgressListener.onProgressAnimationEnd(positionOfProgress.getFirst().doubleValue(), positionOfProgress.getSecond().doubleValue())
        binding.progressLabel.setText(String.valueOf(_progress))
        return
        _progress = i
        onProgressChanged()
    }
    fun onProgressChanged(): Unit {
        parentWasNotified = false
        val ofInt: ObjectAnimator = ObjectAnimator.ofInt(binding.progressBar, "progress", binding.progressBar.getProgress(), _progress * 1000)
        ofInt.addUpdateListener(ValueAnimator.AnimatorUpdateListener() {             override // android.animation.ValueAnimator.AnimatorUpdateListener
        void onAnimationUpdate(ValueAnimator valueAnimator) {
        RewardProgress.onProgressChanged$lambda$0(RewardProgress.this, valueAnimator)
        })
        ofInt.setDuration(duration)
        ofInt.addListener(this)
        ofInt.start()
    }
    private var intValue: Float
    private var i: Int
    private var onRewardProgressListener: OnRewardProgressListener
    private var positionOfProgress: Double>
    fun getPositionOfProgress(percent: Double): Double> {
        val d: Double = 90 - ((percent * 360) / 100)
        val d2: Double = 1
        val d3: Double = binding.progressBar.getLayoutParams().width / 2
        return Pair<>(Double.valueOf((Math.cos(Math.toRadians(d)) + d2) * d3), Double.valueOf((d2 - Math.sin(Math.toRadians(d))) * d3))
    }
    fun setListener(listener: OnRewardProgressListener): Unit {
        listener = listener
    }
}
