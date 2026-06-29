package com.lolaspeak.lolaspeak.components

import android.animation.ValueAnimator
import android.content.Context
import android.content.res.TypedArray
import android.util.AttributeSet
import android.view.LayoutInflater
import android.view.ViewGroup
import android.view.animation.LinearInterpolator
import android.widget.FrameLayout
import android.widget.RelativeLayout
import androidx.cardview.widget.CardView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.ComponentGradientProgressBinding
import com.lolaspeak.lolaspeak.helpers.UIHelper
import io.sentry.Session
import kotlin.Unit
import kotlin.jvm.functions.Function1
class GradientProgress : RelativeLayout {
    private var xi: ,
    private val binding: ComponentGradientProgressBinding
    private var previousProgress: Float
    private var progress: Float
    fun GradientProgress(context: Context): public {
        this(context, null, 0, 6, null)
    }
    fun GradientProgress(context: Context, attributeSet: AttributeSet): public {
        this(context, attributeSet, 0, 4, null)
    }
    fun GradientProgress(context: Context, attributeSet: AttributeSet, i: Int): public {
        super(context, attributeSet, i)
        val inflate: ComponentGradientProgressBinding = ComponentGradientProgressBinding.inflate(LayoutInflater.from(context), this, true)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        setClipChildren(false)
        setClipToPadding(false)
        val GradientProgress: Array<Int> = R.styleable.GradientProgress
        Intrinsics.checkNotNullExpressionValue(GradientProgress, "GradientProgress")
        val obtainStyledAttributes: TypedArray = context.obtainStyledAttributes(attributeSet, GradientProgress, i, 0)
        progress = obtainStyledAttributes.getFloat(R.styleable.GradientProgress_gpProgress, 0.0f)
        setGradientDrawable(obtainStyledAttributes.getResourceId(R.styleable.GradientProgress_gradientDrawable, R.drawable.background_progress_gradient))
        val dip2px: Int = UIHelper.dip2px(context, obtainStyledAttributes.getFloat(R.styleable.GradientProgress_gpRadius, 2.0f))
        val gradientProgressContainer: FrameLayout = inflate.gradientProgressContainer
        Intrinsics.checkNotNullExpressionValue(gradientProgressContainer, "gradientProgressContainer")
        val frameLayout: FrameLayout = gradientProgressContainer
        val layoutParams: LayoutParams = frameLayout.getLayoutParams()
        if (layoutParams != null) {
        layoutParams.height = dip2px * 2
        frameLayout.setLayoutParams(layoutParams)
        val f: Float = dip2px
        inflate.gradientProgressProgress.setRadius(f)
        inflate.gradientProgressBackground.setRadius(f)
        inflate.gradientProgressBackground.setCardBackgroundColor(obtainStyledAttributes.getColor(R.styleable.GradientProgress_gpBackgroundColor, context.getColor(R.color.interface_int04)))
        obtainStyledAttributes.recycle()
        return
        throw NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams")
    }
    fun setProgress(r3: Float, r4: Long, r6: Function1<Integer, Unit>): Unit {
        /*
        r2 = this
        val r0: Float = r2.progress
        r2.previousProgress = r0
        r0 = 0
        val r1: Int = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
        if (r1 >= 0) goto Lb
        L9:
        r3 = r0
        goto L12
        Lb:
        r0 = 1120403456(0x42c80000, float:100.0)
        val r1: Int = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
        if (r1 <= 0) goto L12
        goto L9
        L12:
        r2.progress = r3
        val r3: GradientProgress$$ExternalSyntheticLambda1 = com.lolaspeak.lolaspeak.components.GradientProgress$$ExternalSyntheticLambda1
        r3.<init>()
        r2.drawProgress(r4, r3)
        return
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.components.GradientProgress.setProgress(float, long, kotlin.jvm.functions.Function1):void")
    }
    fun setGradientDrawable(gradientId: Int): Unit {
        binding.gradient.setBackgroundResource(gradientId)
    }
}
