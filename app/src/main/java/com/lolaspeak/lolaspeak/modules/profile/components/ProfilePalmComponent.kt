package com.lolaspeak.lolaspeak.modules.profile.components

import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import android.widget.FrameLayout
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.ProfilePalmComponentBinding

class ProfilePalmComponent @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : FrameLayout(context, attrs, defStyleAttr) {

    private val binding: ProfilePalmComponentBinding =
        ProfilePalmComponentBinding.inflate(LayoutInflater.from(context), this, true)

    init {
        val typedArray = context.obtainStyledAttributes(
            attrs,
            R.styleable.ProfilePalmComponent,
            defStyleAttr,
            0
        )
        binding.description.text = typedArray.getString(R.styleable.ProfilePalmComponent_description)
        typedArray.recycle()
    }

    fun setData(value: String) {
        binding.label.text = value
    }
}
