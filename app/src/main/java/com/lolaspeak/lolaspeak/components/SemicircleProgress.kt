package com.lolaspeak.lolaspeak.components

import android.content.Context
import android.content.res.TypedArray
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.LinearGradient
import android.graphics.Paint
import android.graphics.RectF
import android.graphics.Shader
import android.util.AttributeSet
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.FrameLayout
import android.widget.ImageView
import androidx.media3.exoplayer.upstream.CmcdData
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.SemicircleProgressBinding
import io.sentry.SentryLogEvent
import io.sentry.Session
import kotlin.math.MathKt
class SemicircleProgress : FrameLayout {
    private var k: ,
    private val DEFAULT_STROKE_WIDTH: Float
    private val binding: SemicircleProgressBinding
    private var gradient: LinearGradient
    private var max: Int
    private var paint: Paint
    private var progress: Float
    private var progressColor: Int
    private var progressGradientCenterColor: Int
    private var progressGradientEndColor: Int
    private var progressGradientStartColor: Int
    private val rectF: RectF
    private var strokeWidth: Float
    private var trackColor: Int
    private val DEFAULT_PROGRESS_COLOR: Int
    private val DEFAULT_TRACK_COLOR: Int
    fun SemicircleProgress(context: Context): public {
        this(context, null, 0, 6, null)
    }
    fun SemicircleProgress(context: Context, attributeSet: AttributeSet): public {
        this(context, attributeSet, 0, 4, null)
    }
    fun SemicircleProgress(context: Context, attributeSet: AttributeSet, i: Int): public {
        super(context, attributeSet, i)
        val inflate: SemicircleProgressBinding = SemicircleProgressBinding.inflate(LayoutInflater.from(context), this)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        rectF = RectF()
        max = 100
        setWillNotDraw(false)
        val obtainStyledAttributes: TypedArray = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.SemicircleProgress, i, 0)
        Intrinsics.checkNotNullExpressionValue(obtainStyledAttributes, "obtainStyledAttributes(...)")
        initByAttributes(obtainStyledAttributes)
        obtainStyledAttributes.recycle()
        initPainters()
    }
    fun getProgress(): Float {
        return progress
    }
    fun setProgress(f: Float): Unit {
        if (f >= 0.0f) {
        progress = f
        applyIndicatorRotation()
        invalidate()
    }
    fun getMax(): Int {
        return max
    }
    fun setMax(i: Int): Unit {
        if (i > 0) {
        max = i
        invalidate()
    }
    fun applyIndicatorRotation(): Unit {
        binding.indicatorImageView.setRotation((progress / max) * 180)
    }
    fun initByAttributes(attributes: TypedArray): Unit {
        progressColor = attributes.getColor(R.styleable.SemicircleProgress_spProgressColor, DEFAULT_PROGRESS_COLOR)
        trackColor = attributes.getColor(R.styleable.SemicircleProgress_spTrackColor, DEFAULT_TRACK_COLOR)
        progressGradientStartColor = attributes.getColor(R.styleable.SemicircleProgress_spProgressGradientStart, -1)
        progressGradientCenterColor = attributes.getColor(R.styleable.SemicircleProgress_spProgressGradientCenter, -1)
        progressGradientEndColor = attributes.getColor(R.styleable.SemicircleProgress_spProgressGradientEnd, -1)
        strokeWidth = attributes.getDimension(R.styleable.SemicircleProgress_spStrokeWidth, DEFAULT_STROKE_WIDTH)
        val indicatorImageView: ImageView = binding.indicatorImageView
        Intrinsics.checkNotNullExpressionValue(indicatorImageView, "indicatorImageView")
        val imageView: ImageView = indicatorImageView
        val layoutParams: LayoutParams = imageView.getLayoutParams()
        if (layoutParams != null) {
        val layoutParams2: LayoutParams = (FrameLayout.LayoutParams) layoutParams
        layoutParams2.height = MathKt.roundToInt(strokeWidth / 3.0f)
        imageView.setLayoutParams(layoutParams2)
        setMax(attributes.getInt(R.styleable.SemicircleProgress_spMax, 100))
        setProgress(attributes.getFloat(R.styleable.SemicircleProgress_spProgress, 0.0f))
        return
        throw NullPointerException("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams")
    }
    fun initPainters(): Unit {
        val paint: Paint = Paint()
        paint = paint
        Intrinsics.checkNotNull(paint)
        paint.setColor(trackColor)
        val paint2: Paint = paint
        Intrinsics.checkNotNull(paint2)
        paint2.setAntiAlias(true)
        val paint3: Paint = paint
        Intrinsics.checkNotNull(paint3)
        paint3.setStrokeWidth(strokeWidth)
        val paint4: Paint = paint
        Intrinsics.checkNotNull(paint4)
        paint4.setStyle(Paint.Style.STROKE)
    }
    fun invalidate(): Unit {
        initPainters()
        super.invalidate()
    }
    fun onSizeChanged(w: Int, h: Int, oldw: Int, oldh: Int): Unit {
        super.onSizeChanged(w, h, oldw, oldh)
        val rectF: RectF = rectF
        val f: Float = strokeWidth
        rectF.set(f / 2.0f, f / 2.0f, getWidth() - (strokeWidth / 2.0f), getHeight() - (strokeWidth / 2.0f))
        initGradientShader()
    }
    fun initGradientShader(): Unit {
        int i
        int i2
        float[] fArr
        int[] iArr
        if (getWidth() <= 0 || (i = progressGradientStartColor) == -1 || (i2 = progressGradientEndColor) == -1) {
        return
        val i3: Int = progressGradientCenterColor
        if (i3 != -1) {
        fArr = float[]{0.0f, 0.5f, 1.0f}
        iArr = int[]{i, i3, i2}
        } else {
        fArr = float[]{0.0f, 1.0f}
        iArr = int[]{i, i2}
        gradient = LinearGradient(0.0f, 0.0f, getWidth(), 0.0f, iArr, fArr, Shader.TileMode.CLAMP)
    }
    fun onDraw(canvas: Canvas): Unit {
        super.onDraw(canvas)
        val f: Float = (progress / max) * 180.0f
        val paint: Paint = paint
        Intrinsics.checkNotNull(paint)
        paint.setShader(null)
        val paint2: Paint = paint
        Intrinsics.checkNotNull(paint2)
        paint2.setColor(trackColor)
        val rectF: RectF = rectF
        val paint3: Paint = paint
        Intrinsics.checkNotNull(paint3)
        canvas.drawArc(rectF, 180.0f, 180.0f, false, paint3)
        val paint4: Paint = paint
        Intrinsics.checkNotNull(paint4)
        paint4.setShader(gradient)
        val paint5: Paint = paint
        Intrinsics.checkNotNull(paint5)
        paint5.setColor(progressColor)
        val rectF2: RectF = rectF
        val paint6: Paint = paint
        Intrinsics.checkNotNull(paint6)
        canvas.drawArc(rectF2, 180.0f, f, false, paint6)
    }
}
