package com.lolaspeak.lolaspeak.components

import android.animation.ObjectAnimator
import android.animation.ValueAnimator
import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import android.widget.LinearLayout
import com.lolaspeak.lolaspeak.databinding.OscarReflectionProgressComponentBinding
import io.sentry.Session
class OscarReflectionProgressComponent : LinearLayout {
    private var xi: ,
    private var lastProgress: Int
    fun OscarReflectionProgressComponent(context: Context): public {
        this(context, null, 0, 6, null)
    }
    fun OscarReflectionProgressComponent(context: Context, attributeSet: AttributeSet): public {
        this(context, attributeSet, 0, 4, null)
    }
    fun OscarReflectionProgressComponent(context: Context, attributeSet: AttributeSet, i: Int): public {
        super(context, attributeSet, i)
        val inflate: OscarReflectionProgressComponentBinding = OscarReflectionProgressComponentBinding.inflate(LayoutInflater.from(context), this, true)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        updateProgress(0)
    }
    fun updateProgress(progress: Int): Unit {
        lastProgress = progress
        binding.image.setImageLevel(10000 - (progress * 100))
    }
    fun setProgress(progress: Int): Unit {
        updateProgress(progress)
    }
    fun setProgress(progress: Int, duration: Int): Unit {
        val ofInt: ValueAnimator = ObjectAnimator.ofInt(lastProgress, progress)
        ofInt.setDuration(duration)
        ofInt.addUpdateListener(ValueAnimator.AnimatorUpdateListener() {             override // android.animation.ValueAnimator.AnimatorUpdateListener
        void onAnimationUpdate(ValueAnimator valueAnimator) {
        OscarReflectionProgressComponent.setProgress$lambda$0(OscarReflectionProgressComponent.this, valueAnimator)
        })
        ofInt.start()
        lastProgress = progress
    }
    private var animatedValue: Any
}
