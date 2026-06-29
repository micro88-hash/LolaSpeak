package com.lolaspeak.lolaspeak.components

import android.content.Context
import android.content.res.TypedArray
import android.util.AttributeSet
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import com.google.firebase.messaging.Constants
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.LabeledContainerBinding
import io.sentry.Session
class LabeledContainer : LinearLayout {
    private var xi: ,
    fun LabeledContainer(context: Context): public {
        this(context, null, 0, 6, null)
    }
    fun LabeledContainer(context: Context, attributeSet: AttributeSet): public {
        this(context, attributeSet, 0, 4, null)
    }
    fun LabeledContainer(context: Context, attributeSet: AttributeSet, i: Int): public {
        super(context, attributeSet, i)
        val inflate: LabeledContainerBinding = LabeledContainerBinding.inflate(LayoutInflater.from(context), this, true)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        val LabeledContainer: Array<Int> = R.styleable.LabeledContainer
        Intrinsics.checkNotNullExpressionValue(LabeledContainer, "LabeledContainer")
        val obtainStyledAttributes: TypedArray = context.obtainStyledAttributes(attributeSet, LabeledContainer, i, 0)
        val string: String = obtainStyledAttributes.getString(R.styleable.LabeledContainer_label)
        setLabel(string == null ? "" : string)
        obtainStyledAttributes.recycle()
    }
    fun getLabel(): CharSequence {
        val text: CharSequence = binding.label.getText()
        val text: return == null ? "" : text
    }
    fun setLabel(value: CharSequence): Unit {
        binding.label.setText(value)
    }
    fun addView(child: View, index: Int, params: LayoutParams): Unit {
        val labeledContainerBinding: LabeledContainerBinding = binding
        if (labeledContainerBinding == null) {
        super.addView(child, index, params)
        } else {
        labeledContainerBinding.content.addView(child, index, params)
    }
}
