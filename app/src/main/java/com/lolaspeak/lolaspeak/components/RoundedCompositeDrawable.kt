package com.lolaspeak.lolaspeak.components

import android.content.Context
import android.content.res.Resources
import android.graphics.Bitmap
import android.graphics.BitmapShader
import android.graphics.Canvas
import android.graphics.ColorFilter
import android.graphics.Matrix
import android.graphics.Paint
import android.graphics.Path
import android.graphics.Rect
import android.graphics.RectF
import android.graphics.Shader
import android.graphics.drawable.Drawable
import androidx.core.graphics.drawable.DrawableKt
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt
import kotlin.ranges.RangesKt
class RoundedCompositeDrawable : Drawable {
    private var k: ,
    private val borderPaint: Paint
    private val borderPath: Path
    private var borderShaderCache: BitmapShader
    private val cornerRadiiPx: Array<Float>
    private val density: Float
    private val fillDrawable: Drawable
    private val fillPaint: Paint
    private val fillPath: Path
    private var fillShaderCache: BitmapShader
    private val innerRect: RectF
    private var lastHeight: Int
    private var lastWidth: Int
    private val outerRect: RectF
    private val strokeWidthDp: Float
    private val strokeWidthPx: Float
    private val uniformRadius: Boolean
    fun getOpacity(): Int {
        return -3
    }
    fun RoundedCompositeDrawable(context: Context, f: Float, f2: Float, f3: Float, f4: Float, f5: Float, drawable: Drawable, drawable2: Drawable): public {
        strokeWidthDp = f5
        borderDrawable = drawable
        fillDrawable = drawable2
        val f6: Float = context.getResources().getDisplayMetrics().density
        density = f6
        strokeWidthPx = f5 * f6
        val fArr: Array<Float> = float[8]
        cornerRadiiPx = fArr
        val resources: Resources = context.getResources()
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)")
        val z: Boolean = false
        if (ResourcesExtKt.isRtl(resources)) {
        fArr[0] = f2 * f6
        fArr[1] = f2 * f6
        fArr[2] = f * f6
        fArr[3] = f * f6
        fArr[4] = f4 * f6
        fArr[5] = f4 * f6
        fArr[6] = f3 * f6
        fArr[7] = f3 * f6
        } else {
        fArr[0] = f * f6
        fArr[1] = f * f6
        fArr[2] = f2 * f6
        fArr[3] = f2 * f6
        fArr[4] = f3 * f6
        fArr[5] = f3 * f6
        fArr[6] = f4 * f6
        fArr[7] = f4 * f6
        val f7: Float = fArr[0]
        val length: Int = fArr.length
        val i: Int = 0
        while (true) {
        if (i >= length) {
        z = true
        break
        } else if (fArr[i] != f7) {
        break
        } else {
        i++
        uniformRadius = z
        outerRect = RectF()
        innerRect = RectF()
        val paint: Paint = Paint(1)
        paint.setStyle(Paint.Style.FILL)
        borderPaint = paint
        val paint2: Paint = Paint(1)
        paint2.setStyle(Paint.Style.FILL)
        fillPaint = paint2
        borderPath = Path()
        fillPath = Path()
        lastWidth = -1
        lastHeight = -1
    }
    fun RoundedCompositeDrawable(context: Context, f: Float, f2: Float, drawable: Drawable, drawable2: Drawable): public {
        this(context, f, f, f, f, f2, drawable, drawable2)
    }
    fun onBoundsChange(bounds: Rect): Unit {
        super.onBoundsChange(bounds)
        val width: Int = bounds.width()
        val height: Int = bounds.height()
        if (width <= 0 || height <= 0) {
        return
        val z: Boolean = (width == lastWidth && height == lastHeight) ? false : true
        outerRect.set(bounds.left, bounds.top, bounds.right, bounds.bottom)
        innerRect.set(bounds.left + strokeWidthPx, bounds.top + strokeWidthPx, bounds.right - strokeWidthPx, bounds.bottom - strokeWidthPx)
        if (z) {
        borderPath.reset()
        borderPath.setFillType(Path.FillType.EVEN_ODD)
        fillPath.reset()
        if (uniformRadius) {
        val f: Float = cornerRadiiPx[0]
        val coerceAtLeast: Float = RangesKt.coerceAtLeast(f - strokeWidthPx, 0.0f)
        borderPath.addRoundRect(outerRect, f, f, Path.Direction.CW)
        borderPath.addRoundRect(innerRect, coerceAtLeast, coerceAtLeast, Path.Direction.CW)
        fillPath.addRoundRect(outerRect, f, f, Path.Direction.CW)
        } else {
        val fArr: Array<Float> = float[8]
        for (int i = 0 i < 8 i++) {
        fArr[i] = RangesKt.coerceAtLeast(cornerRadiiPx[i] - strokeWidthPx, 0.0f)
        borderPath.addRoundRect(outerRect, cornerRadiiPx, Path.Direction.CW)
        borderPath.addRoundRect(innerRect, fArr, Path.Direction.CW)
        fillPath.addRoundRect(outerRect, cornerRadiiPx, Path.Direction.CW)
        updateShaders(width, height)
        lastWidth = width
        lastHeight = height
    }
    fun updateShaders(width: Int, height: Int): Unit {
        val drawable: Drawable = borderDrawable
        if (drawable != null) {
        borderShaderCache = BitmapShader(createOptimizedBitmap(drawable, width, height), Shader.TileMode.CLAMP, Shader.TileMode.CLAMP)
        val width2: Float = width / r0.getWidth()
        val height2: Float = height / r0.getHeight()
        if (width2 != 1.0f || height2 != 1.0f) {
        val matrix: Matrix = Matrix()
        matrix.setScale(width2, height2)
        val bitmapShader: BitmapShader = borderShaderCache
        if (bitmapShader != null) {
        bitmapShader.setLocalMatrix(matrix)
        borderPaint.setShader(borderShaderCache)
        } else {
        borderPaint.setShader(null)
        borderShaderCache = null
        val drawable2: Drawable = fillDrawable
        if (drawable2 != null) {
        fillShaderCache = BitmapShader(createOptimizedBitmap(drawable2, width, height), Shader.TileMode.CLAMP, Shader.TileMode.CLAMP)
        val width3: Float = width / r0.getWidth()
        val height3: Float = height / r0.getHeight()
        if (width3 != 1.0f || height3 != 1.0f) {
        val matrix2: Matrix = Matrix()
        matrix2.setScale(width3, height3)
        val bitmapShader2: BitmapShader = fillShaderCache
        if (bitmapShader2 != null) {
        bitmapShader2.setLocalMatrix(matrix2)
        fillPaint.setShader(fillShaderCache)
        return
        fillPaint.setShader(null)
        fillShaderCache = null
    }
    fun createOptimizedBitmap(drawable: Drawable, width: Int, height: Int): Bitmap {
        int i
        val i2: Int = 256
        if (width <= 256 && height <= 256) {
        return DrawableKt.toBitmap(drawable, width, height, Bitmap.Config.ARGB_8888)
        val f: Float = width / height
        if (f > 1.0f) {
        i = (int) (256 / f)
        } else {
        val i3: Int = (int) (256 * f)
        i = 256
        i2 = i3
        return DrawableKt.toBitmap(drawable, i2, i, Bitmap.Config.ARGB_8888)
    }
    fun draw(canvas: Canvas): Unit {
        if (!innerRect.isEmpty() && fillDrawable != null) {
        canvas.drawPath(fillPath, fillPaint)
        if (outerRect.isEmpty() || borderDrawable == null) {
        return
        canvas.drawPath(borderPath, borderPaint)
    }
    fun setAlpha(alpha: Int): Unit {
        borderPaint.setAlpha(alpha)
        fillPaint.setAlpha(alpha)
    }
    fun setColorFilter(colorFilter: ColorFilter): Unit {
        borderPaint.setColorFilter(colorFilter)
        fillPaint.setColorFilter(colorFilter)
    }
}
