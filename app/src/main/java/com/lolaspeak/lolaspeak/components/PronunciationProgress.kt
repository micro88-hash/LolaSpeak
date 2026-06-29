package com.lolaspeak.lolaspeak.components

import android.animation.ObjectAnimator
import android.animation.ValueAnimator
import android.content.Context
import android.content.res.Resources
import android.util.AttributeSet
import android.view.LayoutInflater
import android.widget.LinearLayout
import com.lolaspeak.lolaspeak.databinding.PronunciationProgressComponentBinding
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import io.sentry.Session
class PronunciationProgress : LinearLayout {
    private var xi: ,
    private val binding: PronunciationProgressComponentBinding
    private var duration: Int
    private var progressAnimation: ObjectAnimator
    fun PronunciationProgress(context: Context): public {
        this(context, null, 0, 6, null)
    }
    fun PronunciationProgress(context: Context, attributeSet: AttributeSet): public {
        this(context, attributeSet, 0, 4, null)
    }
    fun PronunciationProgress(context: Context, attributeSet: AttributeSet, i: Int): public {
        super(context, attributeSet, i)
        val inflate: PronunciationProgressComponentBinding = PronunciationProgressComponentBinding.inflate(LayoutInflater.from(context), this, true)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        duration = 1000
        inflate.getRoot().setBackground(BackgroundFactory.INSTANCE.normalTextInput(context, 58.0f, 1.0f))
    }
    fun get_progress(): Int {
        return _progress
    }
    fun setProgress(i: Int): Unit {
        if (i < 0 || i == _progress) {
        val bitmapShaderTextView: BitmapShaderTextView = binding.progressLabel
        val resources: Resources = getResources()
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)")
        val isRtl: Boolean = ResourcesExtKt.isRtl(resources)
        val i2: Int = _progress
        bitmapShaderTextView.setText((isRtl ? StringBuilder("%").append(i2) : StringBuilder().append(i2).append("%")).toString())
        return
        _progress = i
        onProgressChanged()
    }
    fun onProgressChanged(): Unit {
        val objectAnimator: ObjectAnimator = progressAnimation
        if (objectAnimator != null) {
        objectAnimator.end()
        val ofInt: ObjectAnimator = ObjectAnimator.ofInt(binding.progressBar, "progress", binding.progressBar.getProgress(), _progress * 1000)
        progressAnimation = ofInt
        if (ofInt != null) {
        ofInt.addUpdateListener(ValueAnimator.AnimatorUpdateListener() {                 override // android.animation.ValueAnimator.AnimatorUpdateListener
        void onAnimationUpdate(ValueAnimator valueAnimator) {
        PronunciationProgress.onProgressChanged$lambda$0(PronunciationProgress.this, valueAnimator)
        })
        val objectAnimator2: ObjectAnimator = progressAnimation
        if (objectAnimator2 != null) {
        objectAnimator2.setDuration(duration)
        val objectAnimator3: ObjectAnimator = progressAnimation
        if (objectAnimator3 != null) {
        objectAnimator3.start()
    }
    private var animatedValue: Any
    private var intValue: Int
    private var bitmapShaderTextView: BitmapShaderTextView
    private var resources: Resources
}
