package com.lolaspeak.lolaspeak.components

import android.animation.ValueAnimator
import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.RectF
import android.util.AttributeSet
import android.view.View
import android.view.animation.DecelerateInterpolator
import kotlin.math.min

/**
 * Concentric progress rings (Speaking / Words / Grammar), as on the lolaspeak.com landing page:
 * each ring has a dark track and a coloured arc with round caps, starting at 12 o'clock, clockwise.
 */
class SkillRingsView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
) : View(context, attrs) {

    class Ring(val color: Int, val progress: Float)

    var rings: List<Ring> = listOf(
        Ring(Color.parseColor("#D7FF00"), 0.86f), // Speaking
        Ring(Color.parseColor("#5FD4D8"), 0.80f), // Words
        Ring(Color.parseColor("#F21DE5"), 0.68f), // Grammar
    )
        set(value) {
            field = value
            invalidate()
        }

    private val density = resources.displayMetrics.density
    private val strokeWidth = 30f * density
    private val gap = 4f * density
    private val trackPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        color = Color.parseColor("#1D2833")
        strokeWidth = this@SkillRingsView.strokeWidth + gap
    }
    private val arcPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeCap = Paint.Cap.ROUND
        strokeWidth = this@SkillRingsView.strokeWidth
    }
    private val rect = RectF()
    private var growth = 0f

    /** Grows the arcs from zero to their progress. */
    fun animateIn(durationMs: Long = 1400L) {
        ValueAnimator.ofFloat(0f, 1f).apply {
            duration = durationMs
            interpolator = DecelerateInterpolator()
            addUpdateListener {
                growth = it.animatedValue as Float
                invalidate()
            }
        }.start()
    }

    override fun onMeasure(widthMeasureSpec: Int, heightMeasureSpec: Int) {
        val w = MeasureSpec.getSize(widthMeasureSpec)
        setMeasuredDimension(w, w) // square
    }

    override fun onDraw(canvas: Canvas) {
        val size = min(width, height).toFloat()
        val cx = width / 2f
        val cy = height / 2f
        var radius = size / 2f - strokeWidth / 2f - gap
        for (ring in rings) {
            rect.set(cx - radius, cy - radius, cx + radius, cy + radius)
            canvas.drawArc(rect, 0f, 360f, false, trackPaint)
            arcPaint.color = ring.color
            val sweep = 360f * ring.progress.coerceIn(0f, 1f) * growth
            if (sweep > 0.5f) canvas.drawArc(rect, -90f, sweep, false, arcPaint)
            radius -= strokeWidth + gap
        }
    }
}
