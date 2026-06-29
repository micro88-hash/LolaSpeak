package com.lolaspeak.lolaspeak.components

import android.content.Context
import android.content.res.TypedArray
import android.graphics.BitmapShader
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.RectF
import android.graphics.Shader
import android.graphics.drawable.Drawable
import android.util.AttributeSet
import android.view.View
import androidx.core.graphics.drawable.DrawableKt
import androidx.media3.exoplayer.upstream.CmcdData
import com.lolaspeak.lolaspeak.R
import io.sentry.Session
class GradientBorderView : View {
    private var xi: ,
    private var cornerRadius: Float
    private val rect: RectF
    private var shaderDrawable: Drawable
    fun GradientBorderView(context: Context): public {
        this(context, null, 0, 6, null)
    }
    fun GradientBorderView(context: Context, attributeSet: AttributeSet): public {
        this(context, attributeSet, 0, 4, null)
    }
    fun GradientBorderView(context: Context, attributeSet: AttributeSet, i: Int): public {
        super(context, attributeSet, i)
        val paint: Paint = Paint()
        borderPaint = paint
        rect = RectF()
        paint.setStyle(Paint.Style.STROKE)
        paint.setAntiAlias(true)
        if (attributeSet != null) {
        val GradientBorderView: Array<Int> = R.styleable.GradientBorderView
        Intrinsics.checkNotNullExpressionValue(GradientBorderView, "GradientBorderView")
        val obtainStyledAttributes: TypedArray = context.obtainStyledAttributes(attributeSet, GradientBorderView, i, 0)
        shaderDrawable = obtainStyledAttributes.getDrawable(R.styleable.GradientBorderView_gradientBitmap)
        val dimensionPixelSize: Float = obtainStyledAttributes.getDimensionPixelSize(R.styleable.GradientBorderView_strokeWidth, 4)
        cornerRadius = obtainStyledAttributes.getDimension(R.styleable.GradientBorderView_cornerRadius, 16.0f)
        paint.setStrokeWidth(dimensionPixelSize)
        obtainStyledAttributes.recycle()
    }
    fun setBorderDrawable(drawable: Drawable): Unit {
        shaderDrawable = drawable
        updateBorderPaint(getWidth(), getHeight())
        invalidate()
    }
    fun onSizeChanged(w: Int, h: Int, oldw: Int, oldh: Int): Unit {
        super.onSizeChanged(w, h, oldw, oldh)
        updateBorderPaint(w, h)
    }
    fun updateBorderPaint(w: Int, h: Int): Unit {
        if (shaderDrawable == null || w <= 0 || h <= 0) {
        return
        rect.set(borderPaint.getStrokeWidth() / 2.0f, borderPaint.getStrokeWidth() / 2.0f, w - (borderPaint.getStrokeWidth() / 2.0f), h - (borderPaint.getStrokeWidth() / 2.0f))
        val drawable: Drawable = shaderDrawable
        Intrinsics.checkNotNull(drawable)
        borderPaint.setShader(BitmapShader(DrawableKt.toBitmap$default(drawable, w, h, null, 4, null), Shader.TileMode.CLAMP, Shader.TileMode.CLAMP))
    }
    fun onDraw(canvas: Canvas): Unit {
        super.onDraw(canvas)
        canvas.drawRoundRect(rect, cornerRadius - (borderPaint.getStrokeWidth() / 2.0f), cornerRadius - (borderPaint.getStrokeWidth() / 2.0f), borderPaint)
    }
}
