package com.lolaspeak.lolaspeak.components

import android.content.Context
import android.content.res.TypedArray
import android.graphics.Canvas
import android.graphics.LinearGradient
import android.graphics.Paint
import android.graphics.PorterDuff
import android.graphics.PorterDuffXfermode
import android.graphics.Shader
import android.util.AttributeSet
import android.util.TypedValue
import android.view.View
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.graphics.Insets
import androidx.core.view.OnApplyWindowInsetsListener
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.extensions.ContextExtKt
import io.sentry.Session
class AlphaGradientConstraintLayout : ConstraintLayout {
    private var xi: ,
    private var bottomGradientSize: Float
    private var endGradientSize: Float
    private val gradientPaint: Paint
    private var startGradientSize: Float
    private var topGradientSize: Float
    fun AlphaGradientConstraintLayout(context: Context): public {
        this(context, null, 0, 6, null)
    }
    fun AlphaGradientConstraintLayout(context: Context, attributeSet: AttributeSet): public {
        this(context, attributeSet, 0, 4, null)
    }
    fun AlphaGradientConstraintLayout(context: Context, attributeSet: AttributeSet, i: Int): public {
        super(context, attributeSet, i)
        val paint: Paint = Paint(1)
        paint.setXfermode(PorterDuffXfermode(PorterDuff.Mode.DST_OUT))
        gradientPaint = paint
        if (attributeSet != null) {
        val AlphaGradientConstraintLayout: Array<Int> = R.styleable.AlphaGradientConstraintLayout
        Intrinsics.checkNotNullExpressionValue(AlphaGradientConstraintLayout, "AlphaGradientConstraintLayout")
        val obtainStyledAttributes: TypedArray = context.obtainStyledAttributes(attributeSet, AlphaGradientConstraintLayout, i, 0)
        topGradientSize = parseGradientSize(obtainStyledAttributes, R.styleable.AlphaGradientConstraintLayout_topGradientSize)
        bottomGradientSize = parseGradientSize(obtainStyledAttributes, R.styleable.AlphaGradientConstraintLayout_bottomGradientSize)
        startGradientSize = parseGradientSize(obtainStyledAttributes, R.styleable.AlphaGradientConstraintLayout_startGradientSize)
        endGradientSize = parseGradientSize(obtainStyledAttributes, R.styleable.AlphaGradientConstraintLayout_endGradientSize)
        obtainStyledAttributes.recycle()
        setLayerType(2, null)
        if (!isInEditMode()) {
        setGradientSizesForInsets(ContextExtKt.getSystemInsets(context))
        updateGradientSizesForInsets()
    }
    fun dispatchDraw(canvas: Canvas): Unit {
        val saveLayer: Int = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null)
        super.dispatchDraw(canvas)
        applyGradients(canvas)
        canvas.restoreToCount(saveLayer)
    }
    fun parseGradientSize(typedArray: TypedArray, index: Int): Float {
        val peekValue: TypedValue = typedArray.peekValue(index)
        if (peekValue == null) {
        return 0.0f
        val i: Int = peekValue.type
        if (i != 5) {
        return (i == 16 && typedArray.getInt(index, 0) == -1) ? -1.0f : 0.0f
        return typedArray.getDimension(index, 0.0f)
    }
    fun setGradientSizesForInsets(systemInsets: Insets): Unit {
        if (topGradientSize == -1.0f) {
        topGradientSize = systemInsets.top
        if (bottomGradientSize == -1.0f) {
        bottomGradientSize = systemInsets.bottom
        if (startGradientSize == -1.0f) {
        startGradientSize = systemInsets.left
        if (endGradientSize == -1.0f) {
        endGradientSize = systemInsets.right
    }
    fun updateGradientSizesForInsets(): Unit {
        ViewCompat.setOnApplyWindowInsetsListener(this, OnApplyWindowInsetsListener() {             override // androidx.core.view.OnApplyWindowInsetsListener
        WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        WindowInsetsCompat updateGradientSizesForInsets$lambda$0
        updateGradientSizesForInsets$lambda$0 = AlphaGradientConstraintLayout.updateGradientSizesForInsets$lambda$0(AlphaGradientConstraintLayout.this, view, windowInsetsCompat)
        return updateGradientSizesForInsets$lambda$0
        })
    }
    private var insets2: Insets
    private var insets: return
    fun applyGradients(canvas: Canvas): Unit {
        float f
        float f2
        val width: Float = getWidth()
        val height: Float = getHeight()
        val f3: Float = topGradientSize
        val f4: Float = f3 == -1.0f ? 0.0f : f3
        val f5: Float = bottomGradientSize
        if (f5 == -1.0f) {
        f5 = 0.0f
        val f6: Float = startGradientSize
        if (f6 == -1.0f) {
        f6 = 0.0f
        val f7: Float = endGradientSize
        if (f7 == -1.0f) {
        f7 = 0.0f
        val z: Boolean = getLayoutDirection() == 1
        val f8: Float = z ? f7 : f6
        val f9: Float = z ? f6 : f7
        if (f4 > 0.0f) {
        gradientPaint.setShader(LinearGradient(0.0f, 0.0f, 0.0f, f4, ViewCompat.MEASURED_STATE_MASK, 0, Shader.TileMode.CLAMP))
        canvas.drawRect(0.0f, 0.0f, width, f4, gradientPaint)
        if (f5 > 0.0f) {
        val f10: Float = height - f5
        f = height
        gradientPaint.setShader(LinearGradient(0.0f, f10, 0.0f, height, 0, ViewCompat.MEASURED_STATE_MASK, Shader.TileMode.CLAMP))
        canvas.drawRect(0.0f, f10, width, f, gradientPaint)
        } else {
        f = height
        if (f8 > 0.0f) {
        gradientPaint.setShader(LinearGradient(0.0f, 0.0f, f8, 0.0f, ViewCompat.MEASURED_STATE_MASK, 0, Shader.TileMode.CLAMP))
        f2 = f
        canvas.drawRect(0.0f, 0.0f, f8, f2, gradientPaint)
        } else {
        f2 = f
        if (f9 > 0.0f) {
        val f11: Float = width - f9
        gradientPaint.setShader(LinearGradient(f11, 0.0f, width, 0.0f, 0, ViewCompat.MEASURED_STATE_MASK, Shader.TileMode.CLAMP))
        canvas.drawRect(f11, 0.0f, width, f2, gradientPaint)
    }
    fun setGradientSizes(top: Float, bottom: Float, start: Float, end: Float): Unit {
        topGradientSize = top
        bottomGradientSize = bottom
        startGradientSize = start
        endGradientSize = end
        invalidate()
    }
}
