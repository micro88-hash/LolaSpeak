package com.lolaspeak.lolaspeak.modules.levelcheck

import android.animation.ValueAnimator
import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.DashPathEffect
import android.graphics.LinearGradient
import android.graphics.Paint
import android.graphics.Path
import android.graphics.PathMeasure
import android.graphics.Shader
import android.util.AttributeSet
import android.util.TypedValue
import android.view.View
import android.view.animation.DecelerateInterpolator

/**
 * The growth curve of "Your level is set" (level check result): a lime line that rises from "Today" to a check
 * marker, with a soft fill under its last part. [animateIn] draws the line from left to right.
 */
class LevelGrowthView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
) : View(context, attrs) {

    var todayLabel: String = "Today"
        set(value) { field = value; invalidate() }

    private var progress = 1f
    private val path = Path()
    private val partial = Path()
    private val measure = PathMeasure()

    private val lime = Color.parseColor("#D7FF19")
    private val linePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeWidth = dp(3f)
        strokeCap = Paint.Cap.ROUND
    }
    private val fillPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.FILL }
    private val dashPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeWidth = dp(1f)
        color = Color.argb(110, 215, 255, 25)
        pathEffect = DashPathEffect(floatArrayOf(dp(3f), dp(3f)), 0f)
    }
    private val dotPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = lime }
    private val markerPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = lime }
    private val checkPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeWidth = dp(2.5f)
        strokeCap = Paint.Cap.ROUND
        strokeJoin = Paint.Join.ROUND
        color = Color.parseColor("#1B2A12")
    }
    private val labelPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.argb(170, 255, 255, 255)
        textSize = TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_SP, 11f, resources.displayMetrics)
        textAlign = Paint.Align.CENTER
    }

    private fun dp(value: Float) = value * resources.displayMetrics.density

    /** Point of the curve at x fraction [t] (0..1): flat at the start, then rising faster. */
    private fun curveY(t: Float, h: Float): Float {
        val top = h * 0.12f
        val bottom = h * 0.62f
        val rise = t * t * t * 0.85f + t * 0.15f
        return bottom - (bottom - top) * rise
    }

    private val todayT = 0.2f
    private val markerT = 0.78f

    override fun onSizeChanged(w: Int, h: Int, oldw: Int, oldh: Int) {
        super.onSizeChanged(w, h, oldw, oldh)
        path.reset()
        val steps = 60
        for (i in 0..steps) {
            val t = i / steps.toFloat()
            val x = t * w
            val y = curveY(t, h.toFloat())
            if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
        }
        linePaint.shader = LinearGradient(
            0f, 0f, w.toFloat(), 0f,
            intArrayOf(Color.parseColor("#B8E01A"), lime), null, Shader.TileMode.CLAMP,
        )
        fillPaint.shader = LinearGradient(
            0f, h * 0.1f, 0f, h.toFloat(),
            intArrayOf(Color.argb(90, 140, 190, 30), Color.argb(0, 140, 190, 30)), null, Shader.TileMode.CLAMP,
        )
        measure.setPath(path, false)
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        val w = width.toFloat()
        val h = height.toFloat()
        if (w == 0f) return

        // soft area under the curve after the marker
        val visibleT = progress
        if (visibleT > markerT) {
            val fill = Path()
            val start = markerT
            fill.moveTo(start * w, h)
            var t = start
            while (t <= visibleT) {
                fill.lineTo(t * w, curveY(t, h))
                t += 0.01f
            }
            fill.lineTo(visibleT * w, curveY(visibleT, h))
            fill.lineTo(visibleT * w, h)
            fill.close()
            canvas.drawPath(fill, fillPaint)
        }

        partial.reset()
        measure.getSegment(0f, measure.length * progress, partial, true)
        canvas.drawPath(partial, linePaint)

        // "Today"
        val todayX = todayT * w
        val todayY = curveY(todayT, h)
        canvas.drawCircle(todayX, todayY, dp(4f), dotPaint)
        canvas.drawText(todayLabel, todayX, todayY + dp(24f), labelPaint)

        // the goal: dashed line down and a check marker
        if (progress >= markerT) {
            val mx = markerT * w
            val my = curveY(markerT, h)
            canvas.drawLine(mx, my, mx, h * 0.8f, dashPaint)
            val r = dp(12f)
            canvas.drawCircle(mx, my, r, markerPaint)
            val check = Path().apply {
                moveTo(mx - r * 0.42f, my + r * 0.02f)
                lineTo(mx - r * 0.1f, my + r * 0.34f)
                lineTo(mx + r * 0.45f, my - r * 0.3f)
            }
            canvas.drawPath(check, checkPaint)
        }
    }

    fun animateIn(durationMs: Long = 1200L) {
        ValueAnimator.ofFloat(0f, 1f).apply {
            duration = durationMs
            interpolator = DecelerateInterpolator()
            addUpdateListener {
                progress = it.animatedValue as Float
                invalidate()
            }
            start()
        }
    }
}
