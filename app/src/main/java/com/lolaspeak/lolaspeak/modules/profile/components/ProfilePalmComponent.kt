package com.lolaspeak.lolaspeak.modules.profile.components

import android.content.Context
import android.content.res.TypedArray
import android.util.AttributeSet
import android.view.LayoutInflater
import android.widget.FrameLayout
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.ProfilePalmComponentBinding
import io.sentry.Session
class ProfilePalmComponent : FrameLayout {
    private var xi: ,
    fun ProfilePalmComponent(context: Context): public {
        this(context, null, 0, 6, null)
    }
    fun ProfilePalmComponent(context: Context, attributeSet: AttributeSet): public {
        this(context, attributeSet, 0, 4, null)
    }
    fun ProfilePalmComponent(context: Context, attributeSet: AttributeSet, i: Int): public {
        super(context, attributeSet, i)
        val inflate: ProfilePalmComponentBinding = ProfilePalmComponentBinding.inflate(LayoutInflater.from(context), this, true)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        val ProfilePalmComponent: Array<Int> = R.styleable.ProfilePalmComponent
        Intrinsics.checkNotNullExpressionValue(ProfilePalmComponent, "ProfilePalmComponent")
        val obtainStyledAttributes: TypedArray = context.obtainStyledAttributes(attributeSet, ProfilePalmComponent, i, 0)
        inflate.description.setText(obtainStyledAttributes.getString(R.styleable.ProfilePalmComponent_description))
        obtainStyledAttributes.recycle()
    }
    fun setData(value: String): Unit {
        binding.label.setText(value)
    }
}
