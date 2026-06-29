package com.lolaspeak.lolaspeak.modules.profile.components

import android.content.Context
import android.content.res.TypedArray
import android.util.AttributeSet
import android.view.LayoutInflater
import android.widget.FrameLayout
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.GradientProgress
import com.lolaspeak.lolaspeak.databinding.UniqueWordsSpokenItemBinding
import io.sentry.Session
class UniqueWordsSpokenItem : FrameLayout {
    private var xi: ,
    fun UniqueWordsSpokenItem(context: Context): public {
        this(context, null, 0, 6, null)
    }
    fun UniqueWordsSpokenItem(context: Context, attributeSet: AttributeSet): public {
        this(context, attributeSet, 0, 4, null)
    }
    fun UniqueWordsSpokenItem(context: Context, attributeSet: AttributeSet, i: Int): public {
        super(context, attributeSet, i)
        val inflate: UniqueWordsSpokenItemBinding = UniqueWordsSpokenItemBinding.inflate(LayoutInflater.from(context), this, true)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        val UniqueWordsSpokenItem: Array<Int> = R.styleable.UniqueWordsSpokenItem
        Intrinsics.checkNotNullExpressionValue(UniqueWordsSpokenItem, "UniqueWordsSpokenItem")
        val obtainStyledAttributes: TypedArray = context.obtainStyledAttributes(attributeSet, UniqueWordsSpokenItem, i, 0)
        inflate.itemLabel.setText(obtainStyledAttributes.getString(R.styleable.UniqueWordsSpokenItem_itemLabel))
        inflate.itemProgress.setGradientDrawable(obtainStyledAttributes.getResourceId(R.styleable.UniqueWordsSpokenItem_itemProgressDrawable, 0))
        obtainStyledAttributes.recycle()
    }
    fun setData(value: Int, total: Int): Unit {
        binding.itemValue.setText(String.valueOf(value))
        binding.itemTotal.setText(String.valueOf(total))
        val itemProgress: GradientProgress = binding.itemProgress
        Intrinsics.checkNotNullExpressionValue(itemProgress, "itemProgress")
        GradientProgress.setProgress$default(itemProgress, (value / total) * 100, 1000L, null, 4, null)
    }
}
