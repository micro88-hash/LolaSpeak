package com.lolaspeak.lolaspeak.components

import android.R
import android.content.Context
import android.content.res.TypedArray
import android.graphics.Bitmap
import android.graphics.drawable.Drawable
import android.util.AttributeSet
import android.view.ViewPropertyAnimator
import android.view.animation.LinearInterpolator
import android.widget.FrameLayout
import android.widget.ImageView
import androidx.core.graphics.drawable.DrawableKt
import io.sentry.Session
class AutoScrollingImageView : FrameLayout {
    private var xi: ,
    private var bitmap: Bitmap
    private var bitmapWidth: Float
    private var duration: Long
    private var firstImage: ImageView
    private var layoutHeight: Int
    private var secondImage: ImageView
    private var spacing: Int
    fun AutoScrollingImageView(context: Context): public {
        this(context, null, 0, 6, null)
    }
    fun AutoScrollingImageView(context: Context, attributeSet: AttributeSet): public {
        this(context, attributeSet, 0, 4, null)
    }
    fun AutoScrollingImageView(context: Context, attributeSet: AttributeSet, i: Int): public {
        super(context, attributeSet, i)
        autoPlay = true
        val obtainStyledAttributes: TypedArray = context.obtainStyledAttributes(attributeSet, int[]{R.attr.layout_height})
        Intrinsics.checkNotNullExpressionValue(obtainStyledAttributes, "obtainStyledAttributes(...)")
        layoutHeight = obtainStyledAttributes.getDimensionPixelSize(0, 0)
        obtainStyledAttributes.recycle()
        if (attributeSet != null) {
        val obtainStyledAttributes2: TypedArray = context.obtainStyledAttributes(attributeSet, com.lolaspeak.lolaspeak.R.styleable.AutoScrollingImageView, i, 0)
        Intrinsics.checkNotNullExpressionValue(obtainStyledAttributes2, "obtainStyledAttributes(...)")
        duration = obtainStyledAttributes2.getInt(com.lolaspeak.lolaspeak.R.styleable.AutoScrollingImageView_duration, 0)
        autoPlay = obtainStyledAttributes2.getBoolean(com.lolaspeak.lolaspeak.R.styleable.AutoScrollingImageView_autoPlay, true)
        spacing = obtainStyledAttributes2.getDimensionPixelSize(com.lolaspeak.lolaspeak.R.styleable.AutoScrollingImageView_spacing, 0)
        val drawable: Drawable = obtainStyledAttributes2.getDrawable(com.lolaspeak.lolaspeak.R.styleable.AutoScrollingImageView_autoScrollingDrawable)
        if (drawable != null) {
        setDrawable(drawable)
        obtainStyledAttributes2.recycle()
    }
    fun loopScrolling(image: ImageView): Unit {
        if (image != null) {
        image.setTranslationX(bitmapWidth + (spacing * 2))
        if (image != null) {
        image.animate().translationXBy(((-2) * bitmapWidth) - (spacing * 2)).setDuration(2 * duration).setInterpolator(LinearInterpolator()).withLayer().withEndAction(Runnable() {                 override // java.lang.Runnable
        void run() {
        AutoScrollingImageView.loopScrolling(image)
        })
    }
    fun onDetachedFromWindow(): Unit {
        super.onDetachedFromWindow()
        stop()
        val imageView: ImageView = firstImage
        if (imageView != null) {
        imageView.setImageBitmap(null)
        val imageView2: ImageView = secondImage
        if (imageView2 != null) {
        imageView2.setImageBitmap(null)
        val bitmap: Bitmap = bitmap
        if (bitmap != null) {
        bitmap.recycle()
        bitmap = null
    }
}
