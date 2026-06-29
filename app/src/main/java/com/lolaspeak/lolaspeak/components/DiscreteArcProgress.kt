package com.lolaspeak.lolaspeak.components

import android.content.Context
import android.content.res.TypedArray
import android.util.AttributeSet
import android.view.LayoutInflater
import android.widget.ImageView
import android.widget.TextView
import androidx.constraintlayout.widget.ConstraintLayout
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.DiscreteArcProgressBinding
import io.sentry.Session
import java.util.List
import kotlin.Unit
import kotlin.collections.CollectionsKt
import kotlin.jvm.functions.Function0
class DiscreteArcProgress : ConstraintLayout {
    private var xi: ,
    private val binding: DiscreteArcProgressBinding
    fun DiscreteArcProgress(context: Context): public {
        this(context, null, 0, 6, null)
    }
    fun DiscreteArcProgress(context: Context, attributeSet: AttributeSet): public {
        this(context, attributeSet, 0, 4, null)
    }
    fun DiscreteArcProgress(context: Context, attributeSet: AttributeSet, i: Int): public {
        super(context, attributeSet, i)
        val inflate: DiscreteArcProgressBinding = DiscreteArcProgressBinding.inflate(LayoutInflater.from(context), this)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        val DiscreteArcProgress: Array<Int> = R.styleable.DiscreteArcProgress
        Intrinsics.checkNotNullExpressionValue(DiscreteArcProgress, "DiscreteArcProgress")
        val obtainStyledAttributes: TypedArray = context.obtainStyledAttributes(attributeSet, DiscreteArcProgress, i, 0)
        setLabel(obtainStyledAttributes.getString(R.styleable.DiscreteArcProgress_dapLabel))
        setIcon(obtainStyledAttributes.getResourceId(R.styleable.DiscreteArcProgress_dapIcon, 0))
        setProgress$default(this, obtainStyledAttributes.getInt(R.styleable.DiscreteArcProgress_dapValue, 0), null, 2, null)
        obtainStyledAttributes.recycle()
    }
    fun setLabel(text: String): Unit {
        val textView: TextView = binding.label
        if (text == null) {
        text = ""
        textView.setText(text)
    }
    fun setIcon(drawableResource: Int): Unit {
        binding.icon.setImageResource(drawableResource)
    }
    fun setProgress(value: Int, onAnimationComplete: Function0<Unit>): Unit {
        val i: Int = 0
        val listOf: List = listOf((Object[]) Integer[]{Integer.valueOf(R.drawable.discrete_progress_1), Integer.valueOf(R.drawable.discrete_progress_2), Integer.valueOf(R.drawable.discrete_progress_3), Integer.valueOf(R.drawable.discrete_progress_4)})
        binding.progressContainer.removeAllViews()
        while (i < value) {
        val imageView: ImageView = ImageView(getContext())
        imageView.setImageResource(((Number) listOf.get(i)).intValue())
        imageView.setAlpha(0.0f)
        binding.progressContainer.addView(imageView)
        i++
        imageView.animate().alpha(1.0f).setStartDelay(i * FADE_ANIMATION_DURATION).setDuration(FADE_ANIMATION_DURATION).withLayer().start()
        postDelayed(Runnable() {             override // java.lang.Runnable
        void run() {
        DiscreteArcProgress.setProgress$lambda$0(Function0.this)
        }, value * FADE_ANIMATION_DURATION)
    }
}
