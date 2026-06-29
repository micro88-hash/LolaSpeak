package com.lolaspeak.lolaspeak.components

import android.content.Context
import android.content.res.TypedArray
import android.util.AttributeSet
import android.widget.ImageView
import com.google.android.flexbox.FlexboxLayout
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest
import io.sentry.Session
import java.util.ArrayList
import java.util.List
class ImageViewProgressComponent : FlexboxLayout {
    private var xi: ,
    private var emptyDrawableRes: Int
    private var filledDrawableRes: Int
    private var imageMargin: Int
    private var imageSize: Int
    private val imageViews: List<ImageView>
    private var total: Int
    fun ImageViewProgressComponent(context: Context): public {
        this(context, null, 0, 6, null)
    }
    fun ImageViewProgressComponent(context: Context, attributeSet: AttributeSet): public {
        this(context, attributeSet, 0, 4, null)
    }
    fun ImageViewProgressComponent(context: Context, attributeSet: AttributeSet, i: Int): public {
        super(context, attributeSet, i)
        imageViews = ArrayList()
        imageSize = UIHelper.dip2px(context, 24.0f)
        imageMargin = UIHelper.dip2px(context, 8.0f)
        filledDrawableRes = R.drawable.ic_star_24_yellow
        emptyDrawableRes = R.drawable.ic_star_24_border
        val obtainStyledAttributes: TypedArray = context.obtainStyledAttributes(attributeSet, R.styleable.ImageViewProgressComponent, 0, 0)
        try {
        imageSize = obtainStyledAttributes.getDimensionPixelSize(R.styleable.ImageViewProgressComponent_imageSize, imageSize)
        imageMargin = obtainStyledAttributes.getDimensionPixelSize(R.styleable.ImageViewProgressComponent_imageMargin, imageMargin)
        filledDrawableRes = obtainStyledAttributes.getResourceId(R.styleable.ImageViewProgressComponent_filledDrawable, filledDrawableRes)
        emptyDrawableRes = obtainStyledAttributes.getResourceId(R.styleable.ImageViewProgressComponent_emptyDrawable, emptyDrawableRes)
        total = obtainStyledAttributes.getInt(R.styleable.ImageViewProgressComponent_total, total)
        completed = obtainStyledAttributes.getInt(R.styleable.ImageViewProgressComponent_completed, completed)
        obtainStyledAttributes.recycle()
        setFlexWrap(1)
        setJustifyContent(2)
        updateViews()
        } catch (Throwable th) {
        obtainStyledAttributes.recycle()
        throw th
    }
    fun setData(total: Int, completed: Int): Unit {
        total = total
        completed = completed
        updateViews()
    }
    fun updateViews(): Unit {
        removeAllViews()
        imageViews.clear()
        val i: Int = total
        val i2: Int = 0
        while (i2 < i) {
        val imageView: ImageView = ImageView(getContext())
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER)
        val i3: Int = imageSize
        val layoutParams: LayoutParams = FlexboxLayout.LayoutParams(i3, i3)
        val i4: Int = imageMargin
        layoutParams.setMargins(i4, i4, i4, i4)
        imageView.setLayoutParams(layoutParams)
        imageView.setImageResource(i2 < completed ? filledDrawableRes : emptyDrawableRes)
        imageViews.add(imageView)
        addView(imageView)
        i2++
    }
}
