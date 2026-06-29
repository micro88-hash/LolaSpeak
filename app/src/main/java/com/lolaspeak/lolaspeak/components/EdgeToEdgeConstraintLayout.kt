package com.lolaspeak.lolaspeak.components

import android.content.Context
import android.content.res.TypedArray
import android.util.AttributeSet
import android.view.View
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.graphics.Insets
import androidx.core.view.OnApplyWindowInsetsListener
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.lolaspeak.lolaspeak.R
import io.sentry.Session
class EdgeToEdgeConstraintLayout : ConstraintLayout {
    private var xi: ,
    private val INSETS_FLAG_BOTTOM: Int
    private val INSETS_FLAG_LEFT: Int
    private val INSETS_FLAG_RIGHT: Int
    private val INSETS_FLAG_TOP: Int
    private var insetsMode: Int
    fun EdgeToEdgeConstraintLayout(context: Context): public {
        this(context, null, 0, 6, null)
    }
    fun EdgeToEdgeConstraintLayout(context: Context, attributeSet: AttributeSet): public {
        this(context, attributeSet, 0, 4, null)
    }
    fun EdgeToEdgeConstraintLayout(context: Context, attributeSet: AttributeSet, i: Int): public {
        super(context, attributeSet, i)
        insetsMode = 15
        if (attributeSet != null) {
        val EdgeToEdgeConstraintLayout: Array<Int> = R.styleable.EdgeToEdgeConstraintLayout
        Intrinsics.checkNotNullExpressionValue(EdgeToEdgeConstraintLayout, "EdgeToEdgeConstraintLayout")
        val obtainStyledAttributes: TypedArray = context.obtainStyledAttributes(attributeSet, EdgeToEdgeConstraintLayout, i, 0)
        insetsMode = obtainStyledAttributes.getInt(R.styleable.EdgeToEdgeConstraintLayout_insetsMode, 15)
        obtainStyledAttributes.recycle()
        setupInsets()
    }
    fun setupInsets(): Unit {
        ViewCompat.setOnApplyWindowInsetsListener(this, OnApplyWindowInsetsListener() {             override // androidx.core.view.OnApplyWindowInsetsListener
        WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        WindowInsetsCompat windowInsetsCompat2
        windowInsetsCompat2 = EdgeToEdgeConstraintLayout.setupInsets$lambda$0(EdgeToEdgeConstraintLayout.this, view, windowInsetsCompat)
        return windowInsetsCompat2
        })
    }
    private var paddingLeft: Int
    private var paddingTop: Int
    private var paddingRight: Int
    private var paddingBottom: Int
    private var insets2: Insets
    private var insets: return
    fun setInsetsMode(mode: Int): Unit {
        insetsMode = mode
        setupInsets()
    }
}
