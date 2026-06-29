package com.lolaspeak.lolaspeak.components

import android.content.Context
import android.content.res.TypedArray
import android.util.AttributeSet
import android.widget.TextView
import androidx.appcompat.widget.AppCompatTextView
import androidx.media3.exoplayer.upstream.CmcdData
import com.lolaspeak.lolaspeak.R
import io.sentry.Session
import java.util.Iterator
import kotlin.text.Regex
class AdaptiveTextView : AppCompatTextView {
    private var xi: ,
    private var minTextSize: Float
    fun AdaptiveTextView(context: Context): public {
        this(context, null, 0, 6, null)
    }
    fun AdaptiveTextView(context: Context, attributeSet: AttributeSet): public {
        this(context, attributeSet, 0, 4, null)
    }
    fun AdaptiveTextView(context: Context, attributeSet: AttributeSet, i: Int): public {
        super(context, attributeSet, i)
        minTextSize = 8.0f
        val AdaptiveTextView: Array<Int> = R.styleable.AdaptiveTextView
        Intrinsics.checkNotNullExpressionValue(AdaptiveTextView, "AdaptiveTextView")
        val obtainStyledAttributes: TypedArray = context.obtainStyledAttributes(attributeSet, AdaptiveTextView, i, 0)
        minTextSize = obtainStyledAttributes.getDimension(R.styleable.AdaptiveTextView_minTextSize, 8.0f)
        obtainStyledAttributes.recycle()
    }
    fun adjustTextSize(): Unit {
        if (isTextAdjusted) {
        return
        post(Runnable() {             override // java.lang.Runnable
        void run() {
        AdaptiveTextView.adjustTextSize$lambda$0(AdaptiveTextView.this)
        })
    }
    private var measuredWidth: Int
    private var findLongestWord: String
    private var f: Float
    private var textSize: Float
    private var f2: Float
    fun findLongestWord(): String {
        Object obj
        val it: Iterator<T> = Regex("\\s+").split(getText().toString(), 0).iterator()
        if (it.hasNext()) {
        val next: Any = it.next()
        if (it.hasNext()) {
        val length: Int = ((String) next).length()
        do {
        val next2: Any = it.next()
        val length2: Int = ((String) next2).length()
        if (length < length2) {
        next = next2
        length = length2
        } while (it.hasNext())
        obj = next
        } else {
        obj = null
        return (String) obj
    }
    fun onSizeChanged(w: Int, h: Int, oldw: Int, oldh: Int): Unit {
        super.onSizeChanged(w, h, oldw, oldh)
        adjustTextSize()
    }
    fun setText(text: CharSequence, type: BufferType): Unit {
        super.setText(text, type)
        isTextAdjusted = false
        adjustTextSize()
    }
}
