package com.lolaspeak.lolaspeak.modules.languagetest.views

import android.content.Context
import android.graphics.Canvas
import android.graphics.ColorFilter
import android.graphics.LinearGradient
import android.graphics.Matrix
import android.graphics.Paint
import android.graphics.PixelFormat
import android.graphics.RadialGradient
import android.graphics.Rect
import android.graphics.RectF
import android.graphics.Shader
import android.graphics.drawable.Drawable
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.sin

/**
 * The answer "checkbox" of the English test on ai.lolaspeak.com (word chips, grammar and lexical options),
 * drawn from the website CSS (.checkbox-border / .checkbox-box / .checkbox):
 *
 *  - border, 1 px: linear-gradient(135deg, #6e7982, #2d3f4c 25%, #2d3f4c 75%, #6e7982)
 *  - fill: #000 under linear-gradient(180deg, #293f50 -7.14%, transparent 38.14%, transparent 82.83%, #293f50 112.05%)
 *  - selected (.active) border: linear-gradient(135deg, #6a9f91, #37484d 50%, #99ffb6)
 *  - selected fill: radial-gradient(128.42% 128.42% at 5.08% 7.41%, #6dad8c 0, #507a6c 23.41%, #334a4a 45.79%,
 *    #2c3e41 54.23%, #29393e 62.3%, #344a4f 100%)
 *
 * Corners: [cornerRadiusDp] (the website uses 24 px), or fully rounded when null.
 */
class TestPillDrawable(
    context: Context,
    private val selected: Boolean,
    private val cornerRadiusDp: Float? = null,
) : Drawable() {

    private val density = context.resources.displayMetrics.density
    private val borderWidth = 1f * density
    private val borderPaint = Paint(Paint.ANTI_ALIAS_FLAG)
    private val basePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = 0xFF000000.toInt() }
    private val fillPaint = Paint(Paint.ANTI_ALIAS_FLAG)
    private val outer = RectF()
    private val inner = RectF()

    override fun onBoundsChange(bounds: Rect) {
        super.onBoundsChange(bounds)
        outer.set(bounds)
        inner.set(outer.left + borderWidth, outer.top + borderWidth, outer.right - borderWidth, outer.bottom - borderWidth)
        borderPaint.shader = if (selected) {
            cssLinear(outer, 135f, intArrayOf(0xFF6A9F91.toInt(), 0xFF37484D.toInt(), 0xFF99FFB6.toInt()), floatArrayOf(0f, 0.5f, 1f))
        } else {
            cssLinear(
                outer, 135f,
                intArrayOf(0xFF6E7982.toInt(), 0xFF2D3F4C.toInt(), 0xFF2D3F4C.toInt(), 0xFF6E7982.toInt()),
                floatArrayOf(0f, 0.25f, 0.75f, 1f),
            )
        }
        fillPaint.shader = if (selected) selectedFill(inner) else normalFill(inner)
    }

    /** linear-gradient(180deg, #293f50 -7.14%, #101d2800 38.14%, #101d2800 82.83%, #293f50 112.05%) */
    private fun normalFill(r: RectF): Shader {
        val h = r.height()
        val y0 = r.top - 0.0714f * h
        val y1 = r.top + 1.1205f * h
        val span = 1.1919f
        return LinearGradient(
            0f, y0, 0f, y1,
            intArrayOf(0xFF293F50.toInt(), 0x00101D28, 0x00101D28, 0xFF293F50.toInt()),
            floatArrayOf(0f, (0.3814f + 0.0714f) / span, (0.8283f + 0.0714f) / span, 1f),
            Shader.TileMode.CLAMP,
        )
    }

    /** radial-gradient(128.42% 128.42% at 5.08% 7.41%, ...): an ellipse scaled to the box. */
    private fun selectedFill(r: RectF): Shader {
        val shader = RadialGradient(
            0f, 0f, 1f,
            intArrayOf(
                0xFF6DAD8C.toInt(), 0xFF507A6C.toInt(), 0xFF334A4A.toInt(),
                0xFF2C3E41.toInt(), 0xFF29393E.toInt(), 0xFF344A4F.toInt(),
            ),
            floatArrayOf(0f, 0.2341f, 0.4579f, 0.5423f, 0.623f, 1f),
            Shader.TileMode.CLAMP,
        )
        val matrix = Matrix()
        matrix.setScale(maxOf(1.2842f * r.width(), 1f), maxOf(1.2842f * r.height(), 1f))
        matrix.postTranslate(r.left + 0.0508f * r.width(), r.top + 0.0741f * r.height())
        shader.setLocalMatrix(matrix)
        return shader
    }

    /** CSS linear-gradient with an angle (0deg = to top, 90deg = to right) over box [r]. */
    private fun cssLinear(r: RectF, angleDeg: Float, colors: IntArray, positions: FloatArray): Shader {
        val a = Math.toRadians(angleDeg.toDouble())
        val dx = sin(a).toFloat()
        val dy = -cos(a).toFloat()
        val half = (abs(r.width() * dx) + abs(r.height() * dy)) / 2f
        val cx = r.centerX()
        val cy = r.centerY()
        return LinearGradient(cx - dx * half, cy - dy * half, cx + dx * half, cy + dy * half, colors, positions, Shader.TileMode.CLAMP)
    }

    override fun draw(canvas: Canvas) {
        val outerRadius = cornerRadiusDp?.let { minOf(it * density, outer.height() / 2f) } ?: (outer.height() / 2f)
        val innerRadius = maxOf(outerRadius - borderWidth, 0f)
        canvas.drawRoundRect(outer, outerRadius, outerRadius, borderPaint)
        canvas.drawRoundRect(inner, innerRadius, innerRadius, basePaint)
        canvas.drawRoundRect(inner, innerRadius, innerRadius, fillPaint)
    }

    override fun setAlpha(alpha: Int) {
        borderPaint.alpha = alpha
        basePaint.alpha = alpha
        fillPaint.alpha = alpha
    }

    override fun setColorFilter(colorFilter: ColorFilter?) {
        borderPaint.colorFilter = colorFilter
        basePaint.colorFilter = colorFilter
        fillPaint.colorFilter = colorFilter
    }

    @Deprecated("Deprecated in Java")
    override fun getOpacity(): Int = PixelFormat.TRANSLUCENT
}
