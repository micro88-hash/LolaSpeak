package com.lolaspeak.lolaspeak.components

import android.animation.ValueAnimator
import android.content.Context
import android.content.res.TypedArray
import android.graphics.BlendMode
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.LinearGradient
import android.graphics.Matrix
import android.graphics.Paint
import android.graphics.Path
import android.graphics.RectF
import android.graphics.Shader
import android.util.AttributeSet
import android.view.View
import android.view.ViewGroup
import androidx.constraintlayout.core.motion.utils.TypedValues
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.media3.exoplayer.upstream.CmcdData
import com.lolaspeak.lolaspeak.R
import io.sentry.Session
import kotlin.ranges.RangesKt
class ShimmerLayout : ConstraintLayout {
    private var k: ,
    private var autoStart: Boolean
    private var baseColor: Int
    private val basePaint: Paint
    private var gradient: LinearGradient
    private var gradientSpread: Float
    private var highlightAlpha: Float
    private val maskPath: Path
    private val maskShapePaint: Paint
    private val matrix: Matrix
    private var needsRebuild: Boolean
    private var offset: Float
    private val r: RectF
    private val shimmerPaint: Paint
    private var speed: Float
    private var tiltDeg: Float
    fun ShimmerLayout(context: Context): public {
        this(context, null, 2, 0 == true ? 1 : 0)
    }
    fun ShimmerLayout(context: Context, attributeSet: AttributeSet): public {
        super(context, attributeSet)
        baseColor = -1
        highlightAlpha = 0.6f
        speed = 1.0f
        tiltDeg = 12.0f
        val paint: Paint = Paint(1)
        paint.setColor(baseColor)
        basePaint = paint
        val paint2: Paint = Paint(1)
        paint2.setColor(-1)
        maskShapePaint = paint2
        shimmerPaint = Paint(1)
        matrix = Matrix()
        maskPath = Path()
        r = RectF()
        needsRebuild = true
        setWillNotDraw(false)
        val ShimmerLayout: Array<Int> = R.styleable.ShimmerLayout
        Intrinsics.checkNotNullExpressionValue(ShimmerLayout, "ShimmerLayout")
        val obtainStyledAttributes: TypedArray = context.obtainStyledAttributes(attributeSet, ShimmerLayout, 0, 0)
        baseColor = obtainStyledAttributes.getColor(R.styleable.ShimmerLayout_shimmer_baseColor, baseColor)
        highlightAlpha = obtainStyledAttributes.getFloat(R.styleable.ShimmerLayout_shimmer_highlightAlpha, highlightAlpha)
        speed = obtainStyledAttributes.getFloat(R.styleable.ShimmerLayout_shimmer_speed, speed)
        tiltDeg = obtainStyledAttributes.getFloat(R.styleable.ShimmerLayout_shimmer_tiltDegrees, tiltDeg)
        autoStart = obtainStyledAttributes.getBoolean(R.styleable.ShimmerLayout_shimmer_autoStart, autoStart)
        obtainStyledAttributes.recycle()
        paint.setColor(baseColor)
        if (autoStart) {
        post(Runnable() {                 override // java.lang.Runnable
        void run() {
        ShimmerLayout.startShimmer()
        })
    }
    fun getIsPlaceholder(): Boolean {
        return isPlaceholder
    }
    fun setPlaceholder(z: Boolean): Unit {
        isPlaceholder = z
    }
    fun getCornerRadiusPx(): Float {
        return cornerRadiusPx
    }
    fun setCornerRadiusPx(f: Float): Unit {
        cornerRadiusPx = f
    }
    fun LayoutParams(c: Context, attributeSet: AttributeSet): public {
        super(c, attributeSet)
        cornerRadiusPx = 16.0f
        val ShimmerLayout_Layout: Array<Int> = R.styleable.ShimmerLayout_Layout
        Intrinsics.checkNotNullExpressionValue(ShimmerLayout_Layout, "ShimmerLayout_Layout")
        val obtainStyledAttributes: TypedArray = c.obtainStyledAttributes(attributeSet, ShimmerLayout_Layout, 0, 0)
        isPlaceholder = obtainStyledAttributes.getBoolean(R.styleable.ShimmerLayout_Layout_shimmer_placeholder, false)
        cornerRadiusPx = obtainStyledAttributes.getDimension(R.styleable.ShimmerLayout_Layout_shimmer_cornerRadius, c.getResources().getDisplayMetrics().density * 16.0f)
        obtainStyledAttributes.recycle()
    }
    fun LayoutParams(i: Int, i2: Int): public {
        super(i, i2)
        cornerRadiusPx = 16.0f
    }
    fun LayoutParams(source: LayoutParams): public {
        super(source)
        cornerRadiusPx = 16.0f
    }
    fun startShimmer(): Unit {
        if (animator != null || getWidth() == 0) {
        return
        val width: Float = getWidth()
        val f: Float = gradientSpread
        val f2: Float = -f
        offset = f2
        val ofFloat: ValueAnimator = ValueAnimator.ofFloat(f2, width + f)
        ofFloat.setDuration((long) (1400.0f / RangesKt.coerceAtLeast(speed, 0.1f)))
        ofFloat.setRepeatCount(-1)
        ofFloat.addUpdateListener(ValueAnimator.AnimatorUpdateListener() {             override // android.animation.ValueAnimator.AnimatorUpdateListener
        void onAnimationUpdate(ValueAnimator valueAnimator) {
        ShimmerLayout.startShimmer$lambda$0$0(ShimmerLayout.this, valueAnimator)
        })
        ofFloat.start()
        animator = ofFloat
    }
    private var animatedValue: Any
    fun stopShimmer(): Unit {
        val valueAnimator: ValueAnimator = animator
        if (valueAnimator != null) {
        valueAnimator.cancel()
        animator = null
        invalidate()
    }
    fun onAttachedToWindow(): Unit {
        super.onAttachedToWindow()
        if (autoStart) {
        startShimmer()
    }
    fun onDetachedFromWindow(): Unit {
        super.onDetachedFromWindow()
        stopShimmer()
    }
    fun onViewAdded(child: View): Unit {
        super.onViewAdded(child)
        needsRebuild = true
    }
    fun onViewRemoved(child: View): Unit {
        super.onViewRemoved(child)
        needsRebuild = true
    }
    fun onLayout(changed: Boolean, l: Int, t: Int, r: Int, b: Int): Unit {
        super.onLayout(changed, l, t, r, b)
        if (changed) {
        needsRebuild = true
    }
    fun rebuildMaskPath(): Unit {
        maskPath.reset()
        maskPath.setFillType(Path.FillType.WINDING)
        val childCount: Int = getChildCount()
        for (int i = 0 i < childCount i++) {
        val childAt: View = getChildAt(i)
        val layoutParams: LayoutParams = childAt.getLayoutParams()
        val layoutParams2: LayoutParams = layoutParams instanceof LayoutParams ? (LayoutParams) layoutParams : null
        if (layoutParams2 != null && layoutParams2.getIsPlaceholder() && childAt.getVisibility() == 0) {
        r.set(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom())
        maskPath.addRoundRect(r, layoutParams2.getCornerRadiusPx(), layoutParams2.getCornerRadiusPx(), Path.Direction.CW)
        needsRebuild = false
    }
    fun onSizeChanged(w: Int, h: Int, oldw: Int, oldh: Int): Unit {
        gradientSpread = ((float) Math.hypot(w, h)) * 0.45f
        val argb: Int = Color.argb((int) (255 * highlightAlpha), 255, 255, 255)
        val f: Float = gradientSpread
        val linearGradient: LinearGradient = LinearGradient(-f, 0.0f, f, 0.0f, int[]{0, argb, 0}, float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP)
        gradient = linearGradient
        shimmerPaint.setShader(linearGradient)
        if (w > 0 && getVisibility() == 0 && animator == null) {
        startShimmer()
    }
    fun dispatchDraw(canvas: Canvas): Unit {
        if (needsRebuild) {
        rebuildMaskPath()
        super.dispatchDraw(canvas)
        if (maskPath.isEmpty()) {
        return
        val childCount: Int = getChildCount()
        val i: Int = 0
        while (true) {
        if (i >= childCount) {
        break
        val childAt: View = getChildAt(i)
        val layoutParams: LayoutParams = childAt.getLayoutParams()
        val layoutParams2: LayoutParams = layoutParams instanceof LayoutParams ? (LayoutParams) layoutParams : null
        if (layoutParams2 != null && layoutParams2.getIsPlaceholder() && childAt.getVisibility() == 0) {
        r.set(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom())
        canvas.drawRoundRect(r, layoutParams2.getCornerRadiusPx(), layoutParams2.getCornerRadiusPx(), basePaint)
        i++
        if (animator == null) {
        return
        val width: Float = getWidth()
        val height: Float = getHeight()
        val saveLayer: Int = canvas.saveLayer(0.0f, 0.0f, width, height, null)
        canvas.drawPath(maskPath, maskShapePaint)
        matrix.reset()
        matrix.setRotate(tiltDeg, width / 2.0f, height / 2.0f)
        matrix.postTranslate(offset, 0.0f)
        val linearGradient: LinearGradient = gradient
        if (linearGradient != null) {
        linearGradient.setLocalMatrix(matrix)
        shimmerPaint.setBlendMode(BlendMode.SRC_IN)
        canvas.drawRect(0.0f, 0.0f, width, height, shimmerPaint)
        shimmerPaint.setBlendMode(null)
        canvas.restoreToCount(saveLayer)
    }
    fun setPlaceholders(views: Array<View>, cornerDp: Float): Unit {
        val valueOf: Float = cornerDp != null ? Float.valueOf(cornerDp.floatValue() * getResources().getDisplayMetrics().density) : null
        for (View view : views) {
        val layoutParams: LayoutParams = view.getLayoutParams()
        if (layoutParams instanceof LayoutParams) {
        val layoutParams2: LayoutParams = (LayoutParams) layoutParams
        layoutParams2.setPlaceholder(true)
        if (valueOf != null) {
        layoutParams2.setCornerRadiusPx(valueOf.floatValue())
        needsRebuild = true
        invalidate()
    }
    fun clearPlaceholders(): Unit {
        val childCount: Int = getChildCount()
        for (int i = 0 i < childCount i++) {
        val layoutParams: LayoutParams = getChildAt(i).getLayoutParams()
        if (layoutParams instanceof LayoutParams) {
        ((LayoutParams) layoutParams).setPlaceholder(false)
        needsRebuild = true
        invalidate()
    }
}
