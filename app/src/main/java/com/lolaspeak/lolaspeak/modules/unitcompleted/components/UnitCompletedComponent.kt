package com.lolaspeak.lolaspeak.modules.unitcompleted.components

import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import android.view.View
import androidx.constraintlayout.widget.ConstraintLayout
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs
import com.lolaspeak.lolaspeak.databinding.UnitCompletedComponentBinding
import io.sentry.Session
import kotlin.Unit
import kotlin.jvm.functions.Function0
class UnitCompletedComponent : ConstraintLayout {
    private var xi: ,
    private var onShareClickListener: Function0<Unit>
    fun UnitCompletedComponent(context: Context): public {
        this(context, null, 0, 6, null)
    }
    fun UnitCompletedComponent(context: Context, attributeSet: AttributeSet): public {
        this(context, attributeSet, 0, 4, null)
    }
    fun UnitCompletedComponent(context: Context, attributeSet: AttributeSet, i: Int): public {
        super(context, attributeSet, i)
        val inflate: UnitCompletedComponentBinding = UnitCompletedComponentBinding.inflate(LayoutInflater.from(context), this)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        inflate.shareUnitCompletedButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        UnitCompletedComponent._init_$lambda$0(UnitCompletedComponent.this, view)
        })
    }
    private var function0: Function0<Unit>
    fun setCountText(count: Int): Unit {
        binding.unitCompletedCount.setText(String.valueOf(count))
    }
    fun setOnShareClickListener(listener: Function0<Unit>): Unit {
        onShareClickListener = listener
    }
}
