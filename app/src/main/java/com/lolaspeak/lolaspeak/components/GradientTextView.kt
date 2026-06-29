package com.lolaspeak.lolaspeak.components

import android.content.Context
import android.content.res.TypedArray
import android.graphics.Canvas
import android.graphics.LinearGradient
import android.graphics.Shader
import android.util.AttributeSet
import androidx.appcompat.widget.AppCompatTextView
import androidx.core.view.ViewCompat
import androidx.media3.exoplayer.upstream.CmcdData
import com.lolaspeak.lolaspeak.R
import io.sentry.Session
class GradientTextView : AppCompatTextView {
    private var xi: ,
    private var gradientShader: LinearGradient
    private var startColor: Int
    fun GradientTextView(context: Context): public {
        this(context, null, 0, 6, null)
    }
    fun GradientTextView(context: Context, attributeSet: AttributeSet): public {
        this(context, attributeSet, 0, 4, null)
    }
    fun GradientTextView(context: Context, attributeSet: AttributeSet, i: Int): public {
        super(context, attributeSet, i)
        startColor = ViewCompat.MEASURED_STATE_MASK
        endColor = Integer.MIN_VALUE
        val obtainStyledAttributes: TypedArray = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.GradientTextView, i, 0)
        Intrinsics.checkNotNullExpressionValue(obtainStyledAttributes, "obtainStyledAttributes(...)")
        try {
        startColor = obtainStyledAttributes.getColor(R.styleable.GradientTextView_gtvStartColor, startColor)
        endColor = obtainStyledAttributes.getColor(R.styleable.GradientTextView_gtvEndColor, endColor)
        } finally {
        obtainStyledAttributes.recycle()
    }
    fun onSizeChanged(w: Int, h: Int, oldw: Int, oldh: Int): Unit {
        super.onSizeChanged(w, h, oldw, oldh)
        if (w <= 0 || h <= 0) {
        return
        gradientShader = LinearGradient(0.0f, 0.0f, 0.0f, h, startColor, endColor, Shader.TileMode.CLAMP)
        getPaint().setShader(gradientShader)
    }
    fun onDraw(canvas: Canvas): Unit {
        getPaint().setShader(gradientShader)
        super.onDraw(canvas)
    }
}
