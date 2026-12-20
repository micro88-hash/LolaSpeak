package com.lolaspeak.lolaspeak.modules.languagetest.views

import android.content.Context
import android.graphics.Canvas
import android.graphics.ColorFilter
import android.graphics.LinearGradient
import android.graphics.Paint
import android.graphics.PixelFormat
import android.graphics.RadialGradient
import android.graphics.Rect
import android.graphics.RectF
import android.graphics.Shader
import android.graphics.drawable.Drawable

/**
 * The glass "pill" of the English test answers on ai.lolaspeak.com (word chips, grammar and lexical options):
 *  - normal: black glass, lighter at the top and bottom edges, thin grey border
 *  - selected: green glass (light green top-left fading to dark teal), light-green border
 * The ends are fully rounded (radius = half the height) unless [cornerRadiusDp] is given (picture tiles).
 */
class TestPillDrawable(
    context: Context,
    private val selected: Boolean,
    private val cornerRadiusDp: Float? = null,
) : Drawable() {

    private val density = context.resources.displayMetrics.density
    private val fill = Paint(Paint.ANTI_ALIAS_FLAG)
    private val highlight = Paint(Paint.ANTI_ALIAS_FLAG)
    private val border = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeWidth = (if (selected) 1.5f else 1.2f) * density
    }
    private val rect = RectF()

    override fun onBoundsChange(bounds: Rect) {
        super.onBoundsChange(bounds)
        val w = bounds.width().toFloat()
        val h = bounds.height().toFloat()
        val l = bounds.left.toFloat()
        val t = bounds.top.toFloat()
        if (selected) {
            fill.shader = LinearGradient(
                l, t, l + w, t + h,
                intArrayOf(0xFF4F7D69.toInt(), 0xFF35504B.toInt(), 0xFF2C3E40.toInt(), 0xFF344A4A.toInt()),
                floatArrayOf(0f, 0.35f, 0.7f, 1f), Shader.TileMode.CLAMP,
            )
            // soft light spot in the top-left corner
            highlight.shader = RadialGradient(
                l + h * 0.6f, t, maxOf(h * 1.6f, 1f),
                intArrayOf(0x996FB08E.toInt(), 0x00000000), null, Shader.TileMode.CLAMP,
            )
            border.shader = LinearGradient(
                l, t, l + w, t + h,
                intArrayOf(0xFF5E8F7A.toInt(), 0xFF6FA88E.toInt(), 0xFF9BEBB3.toInt()),
                floatArrayOf(0f, 0.5f, 1f), Shader.TileMode.CLAMP,
            )
        } else {
            fill.shader = LinearGradient(
                l, t, l, t + h,
                intArrayOf(0xFF26313D.toInt(), 0xFF000000.toInt(), 0xFF000000.toInt(), 0xFF1A2430.toInt()),
                floatArrayOf(0f, 0.32f, 0.72f, 1f), Shader.TileMode.CLAMP,
            )
            highlight.shader = null
            border.shader = LinearGradient(
                l, t, l, t + h,
                intArrayOf(0xFF4A5663.toInt(), 0xFF333D48.toInt(), 0xFF4A5663.toInt()),
                null, Shader.TileMode.CLAMP,
            )
        }
    }

    override fun draw(canvas: Canvas) {
        val b = bounds
        val inset = border.strokeWidth / 2f
        rect.set(b.left + inset, b.top + inset, b.right - inset, b.bottom - inset)
        val radius = cornerRadiusDp?.let { it * density } ?: (rect.height() / 2f)
        canvas.drawRoundRect(rect, radius, radius, fill)
        if (highlight.shader != null) canvas.drawRoundRect(rect, radius, radius, highlight)
        canvas.drawRoundRect(rect, radius, radius, border)
    }

    override fun setAlpha(alpha: Int) {
        fill.alpha = alpha
        highlight.alpha = alpha
        border.alpha = alpha
    }

    override fun setColorFilter(colorFilter: ColorFilter?) {
        fill.colorFilter = colorFilter
        border.colorFilter = colorFilter
    }

    @Deprecated("Deprecated in Java")
    override fun getOpacity(): Int = PixelFormat.TRANSLUCENT
}
