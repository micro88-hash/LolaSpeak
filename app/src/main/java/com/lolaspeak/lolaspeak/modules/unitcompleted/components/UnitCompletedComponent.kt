package com.lolaspeak.lolaspeak.modules.unitcompleted.components

import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import androidx.constraintlayout.widget.ConstraintLayout
import com.lolaspeak.lolaspeak.databinding.UnitCompletedComponentBinding

class UnitCompletedComponent @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : ConstraintLayout(context, attrs, defStyleAttr) {

    private val binding: UnitCompletedComponentBinding =
        UnitCompletedComponentBinding.inflate(LayoutInflater.from(context), this)

    private var onShareClickListener: (() -> Unit)? = null

    init {
        binding.shareUnitCompletedButton.setOnClickListener {
            onShareClickListener?.invoke()
        }
    }

    fun setCountText(count: Int) {
        binding.unitCompletedCount.text = count.toString()
    }

    fun setOnShareClickListener(listener: () -> Unit) {
        onShareClickListener = listener
    }
}
