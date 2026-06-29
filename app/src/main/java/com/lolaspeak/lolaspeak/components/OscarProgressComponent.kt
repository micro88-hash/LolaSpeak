package com.lolaspeak.lolaspeak.components

import android.animation.ObjectAnimator
import android.animation.ValueAnimator
import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import android.widget.LinearLayout
import com.lolaspeak.lolaspeak.databinding.OscarProgressComponentBinding
import io.sentry.Session
class OscarProgressComponent : LinearLayout {
    private var xi: ,
    private var lastProgress: Int
    fun OscarProgressComponent(context: Context): public {
        this(context, null, 0, 6, null)
    }
    fun OscarProgressComponent(context: Context, attributeSet: AttributeSet): public {
        this(context, attributeSet, 0, 4, null)
    }
    fun OscarProgressComponent(context: Context, attributeSet: AttributeSet, i: Int): public {
        super(context, attributeSet, i)
        val inflate: OscarProgressComponentBinding = OscarProgressComponentBinding.inflate(LayoutInflater.from(context), this, true)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
    }
    fun setProgress(progress: Int): Unit {
        lastProgress = progress
        binding.image.setImageLevel(progress * 100)
    }
    fun setProgress(progress: Int, duration: Int): Unit {
        val ofInt: ValueAnimator = ObjectAnimator.ofInt(lastProgress, progress)
        ofInt.setDuration(duration)
        ofInt.addUpdateListener(ValueAnimator.AnimatorUpdateListener() {             override // android.animation.ValueAnimator.AnimatorUpdateListener
        void onAnimationUpdate(ValueAnimator valueAnimator) {
        OscarProgressComponent.setProgress$lambda$0(OscarProgressComponent.this, valueAnimator)
        })
        ofInt.start()
        lastProgress = progress
    }
    private var animatedValue: Any
}
