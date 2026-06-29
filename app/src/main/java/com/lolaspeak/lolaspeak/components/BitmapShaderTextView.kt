package com.lolaspeak.lolaspeak.components

import android.content.Context
import android.content.res.TypedArray
import android.graphics.BitmapShader
import android.graphics.Shader
import android.graphics.drawable.Drawable
import android.util.AttributeSet
import androidx.appcompat.widget.AppCompatTextView
import androidx.core.graphics.drawable.DrawableKt
import com.lolaspeak.lolaspeak.R
import io.sentry.Session
class BitmapShaderTextView : AppCompatTextView {
    private var xi: ,
    fun BitmapShaderTextView(context: Context): public {
        this(context, null, 0, 6, null)
    }
    fun BitmapShaderTextView(context: Context, attributeSet: AttributeSet): public {
        this(context, attributeSet, 0, 4, null)
    }
    fun BitmapShaderTextView(context: Context, attributeSet: AttributeSet, i: Int): public {
        super(context, attributeSet, i)
        if (attributeSet != null) {
        val obtainStyledAttributes: TypedArray = context.obtainStyledAttributes(attributeSet, R.styleable.BitmapShaderTextView, i, 0)
        Intrinsics.checkNotNullExpressionValue(obtainStyledAttributes, "obtainStyledAttributes(...)")
        shaderDrawable = obtainStyledAttributes.getDrawable(R.styleable.BitmapShaderTextView_bitmapShaderDrawable)
        obtainStyledAttributes.recycle()
    }
    fun onLayout(changed: Boolean, left: Int, top: Int, right: Int, bottom: Int): Unit {
        super.onLayout(changed, left, top, right, bottom)
        if (!changed || shaderDrawable == null || getWidth() <= 0 || getHeight() <= 0) {
        return
        val drawable: Drawable = shaderDrawable
        Intrinsics.checkNotNull(drawable)
        getPaint().setShader(BitmapShader(DrawableKt.toBitmap$default(drawable, getWidth(), getHeight(), null, 4, null), Shader.TileMode.CLAMP, Shader.TileMode.CLAMP))
    }
}
