package com.lolaspeak.lolaspeak.components

import android.animation.ValueAnimator
import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.LinearGradient
import android.graphics.Matrix
import android.graphics.Paint
import android.graphics.Path
import android.graphics.PorterDuff
import android.graphics.PorterDuffXfermode
import android.graphics.RectF
import android.graphics.Shader
import android.os.Build
import android.util.AttributeSet
import android.view.View
import android.view.ViewGroup
import androidx.constraintlayout.widget.ConstraintLayout
import com.lolaspeak.lolaspeak.R
import kotlin.math.hypot

class ShimmerLayout @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
) : ConstraintLayout(context, attrs) {

    private var baseColor = Color.WHITE
    private var highlightAlpha = 0.6f
    private var speed = 1f
    private var tiltDeg = 12f
    private var autoStart = false
    private val basePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = baseColor }
    private val maskShapePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = Color.WHITE }
    private val shimmerPaint = Paint(Paint.ANTI_ALIAS_FLAG)
    private var gradient: LinearGradient? = null
    private val matrix = Matrix()
    private var animator: ValueAnimator? = null
    private var offset = 0f
    private var gradientSpread = 0f
    private val maskPath = Path()
    private val rect = RectF()
    private var needsRebuild = true

    init {
        setWillNotDraw(false)
        val typedArray = context.obtainStyledAttributes(attrs, R.styleable.ShimmerLayout)
        try {
            baseColor = typedArray.getColor(R.styleable.ShimmerLayout_shimmer_baseColor, baseColor)
            highlightAlpha = typedArray.getFloat(R.styleable.ShimmerLayout_shimmer_highlightAlpha, highlightAlpha)
            speed = typedArray.getFloat(R.styleable.ShimmerLayout_shimmer_speed, speed)
            tiltDeg = typedArray.getFloat(R.styleable.ShimmerLayout_shimmer_tiltDegrees, tiltDeg)
            autoStart = typedArray.getBoolean(R.styleable.ShimmerLayout_shimmer_autoStart, autoStart)
        } finally {
            typedArray.recycle()
        }
        basePaint.color = baseColor
        if (autoStart) {
            post { startShimmer() }
        }
    }

    override fun setVisibility(visibility: Int) {
        val previousVisibility = getVisibility()
        super.setVisibility(visibility)
        if (previousVisibility != visibility) {
            if (visibility == VISIBLE) {
                startShimmer()
            } else {
                stopShimmer()
            }
        }
    }

    override fun onVisibilityAggregated(isVisible: Boolean) {
        super.onVisibilityAggregated(isVisible)
        if (isVisible) {
            startShimmer()
        } else {
            stopShimmer()
        }
    }

    override fun onWindowVisibilityChanged(visibility: Int) {
        super.onWindowVisibilityChanged(visibility)
        if (visibility == VISIBLE) {
            startShimmer()
        } else {
            stopShimmer()
        }
    }

    override fun generateLayoutParams(attrs: AttributeSet?): LayoutParams {
        return LayoutParams(context, attrs)
    }

    override fun checkLayoutParams(p: ViewGroup.LayoutParams?): Boolean {
        return p is LayoutParams
    }

    override fun generateDefaultLayoutParams(): LayoutParams {
        return LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT)
    }

    class LayoutParams : ConstraintLayout.LayoutParams {
        var isPlaceholder: Boolean = false
        var cornerRadiusPx: Float = 16f

        constructor(c: Context, attrs: AttributeSet?) : super(c, attrs) {
            val typedArray = c.obtainStyledAttributes(attrs, R.styleable.ShimmerLayout_Layout)
            try {
                isPlaceholder = typedArray.getBoolean(R.styleable.ShimmerLayout_Layout_shimmer_placeholder, false)
                cornerRadiusPx = typedArray.getDimension(
                    R.styleable.ShimmerLayout_Layout_shimmer_cornerRadius,
                    c.resources.displayMetrics.density * 16f,
                )
            } finally {
                typedArray.recycle()
            }
        }

        constructor(w: Int, h: Int) : super(w, h)

        constructor(source: ViewGroup.LayoutParams) : super(source)
    }

    fun startShimmer() {
        if (animator != null || width == 0) {
            return
        }
        val widthF = width.toFloat()
        val spread = gradientSpread
        offset = -spread
        animator = ValueAnimator.ofFloat(-spread, widthF + spread).apply {
            duration = (1400f / speed.coerceAtLeast(0.1f)).toLong()
            repeatCount = ValueAnimator.INFINITE
            addUpdateListener { valueAnimator ->
                offset = valueAnimator.animatedValue as Float
                invalidate()
            }
            start()
        }
    }

    fun stopShimmer() {
        animator?.cancel()
        animator = null
        invalidate()
    }

    override fun onAttachedToWindow() {
        super.onAttachedToWindow()
        if (autoStart) {
            startShimmer()
        }
    }

    override fun onDetachedFromWindow() {
        super.onDetachedFromWindow()
        stopShimmer()
    }

    override fun onViewAdded(child: View) {
        super.onViewAdded(child)
        needsRebuild = true
    }

    override fun onViewRemoved(child: View) {
        super.onViewRemoved(child)
        needsRebuild = true
    }

    override fun onLayout(changed: Boolean, l: Int, t: Int, r: Int, b: Int) {
        super.onLayout(changed, l, t, r, b)
        if (changed) {
            needsRebuild = true
        }
    }

    private fun rebuildMaskPath() {
        maskPath.reset()
        maskPath.fillType = Path.FillType.WINDING
        for (i in 0 until childCount) {
            val child = getChildAt(i)
            val layoutParams = child.layoutParams as? LayoutParams ?: continue
            if (layoutParams.isPlaceholder && child.visibility == VISIBLE) {
                rect.set(child.left.toFloat(), child.top.toFloat(), child.right.toFloat(), child.bottom.toFloat())
                maskPath.addRoundRect(
                    rect,
                    layoutParams.cornerRadiusPx,
                    layoutParams.cornerRadiusPx,
                    Path.Direction.CW,
                )
            }
        }
        needsRebuild = false
    }

    override fun onSizeChanged(w: Int, h: Int, oldw: Int, oldh: Int) {
        gradientSpread = hypot(w.toDouble(), h.toDouble()).toFloat() * 0.45f
        val highlightColor = Color.argb((255 * highlightAlpha).toInt(), 255, 255, 255)
        val spread = gradientSpread
        gradient = LinearGradient(
            -spread,
            0f,
            spread,
            0f,
            intArrayOf(0, highlightColor, 0),
            floatArrayOf(0f, 0.5f, 1f),
            Shader.TileMode.CLAMP,
        )
        shimmerPaint.shader = gradient
        if (w > 0 && visibility == VISIBLE && animator == null) {
            startShimmer()
        }
    }

    override fun dispatchDraw(canvas: Canvas) {
        if (needsRebuild) {
            rebuildMaskPath()
        }
        super.dispatchDraw(canvas)
        if (maskPath.isEmpty) {
            return
        }
        for (i in 0 until childCount) {
            val child = getChildAt(i)
            val layoutParams = child.layoutParams as? LayoutParams ?: continue
            if (layoutParams.isPlaceholder && child.visibility == VISIBLE) {
                rect.set(child.left.toFloat(), child.top.toFloat(), child.right.toFloat(), child.bottom.toFloat())
                canvas.drawRoundRect(rect, layoutParams.cornerRadiusPx, layoutParams.cornerRadiusPx, basePaint)
            }
        }
        val activeAnimator = animator ?: return
        val widthF = width.toFloat()
        val heightF = height.toFloat()
        val saveLayer = canvas.saveLayer(0f, 0f, widthF, heightF, null)
        canvas.drawPath(maskPath, maskShapePaint)
        matrix.reset()
        matrix.setRotate(tiltDeg, widthF / 2f, heightF / 2f)
        matrix.postTranslate(offset, 0f)
        gradient?.setLocalMatrix(matrix)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            shimmerPaint.blendMode = android.graphics.BlendMode.SRC_IN
        } else {
            shimmerPaint.xfermode = PorterDuffXfermode(PorterDuff.Mode.SRC_IN)
        }
        canvas.drawRect(0f, 0f, widthF, heightF, shimmerPaint)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            shimmerPaint.blendMode = null
        } else {
            shimmerPaint.xfermode = null
        }
        canvas.restoreToCount(saveLayer)
    }

    @JvmOverloads
    fun setPlaceholders(views: Array<out View>, cornerDp: Float? = null) {
        val cornerRadiusPx = cornerDp?.let { it * resources.displayMetrics.density }
        for (view in views) {
            val layoutParams = view.layoutParams as? LayoutParams ?: continue
            layoutParams.isPlaceholder = true
            if (cornerRadiusPx != null) {
                layoutParams.cornerRadiusPx = cornerRadiusPx
            }
        }
        needsRebuild = true
        invalidate()
    }

    fun clearPlaceholders() {
        for (i in 0 until childCount) {
            val layoutParams = getChildAt(i).layoutParams as? LayoutParams ?: continue
            layoutParams.isPlaceholder = false
        }
        needsRebuild = true
        invalidate()
    }
}
