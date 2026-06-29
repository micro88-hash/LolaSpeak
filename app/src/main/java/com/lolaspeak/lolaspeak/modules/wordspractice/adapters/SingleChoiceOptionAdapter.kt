package com.lolaspeak.lolaspeak.modules.wordspractice.adapters

import android.content.Context
import android.graphics.drawable.Drawable
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.WordsPairsTextOptionBinding
import com.lolaspeak.lolaspeak.databinding.WordsSingleChoiceOptionBinding
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.wordspractice.adapters.SingleChoiceOptionAdapter
import com.lolaspeak.lolaspeak.modules.wordspractice.model.SingleChoiceOption
import kotlin.NoWhenBranchMatchedException
import kotlin.Unit
import kotlin.jvm.functions.Function1
class SingleChoiceOptionAdapter {
    private var xi: ,
    private val isPairs: Boolean
    private var onOptionSelected: Unit>
    fun SingleChoiceOptionAdapter(z: Boolean, z2: Boolean, onOptionSelected: Function1<Integer, Unit>): public {
        super(SingleChoiceOptionDiffCallBack())
        isPairs = z
        allowTwoLinesText = z2
        onOptionSelected = onOptionSelected
    }
    fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val from: LayoutInflater = LayoutInflater.from(parent.getContext())
        if (isPairs) {
        val inflate: WordsPairsTextOptionBinding = WordsPairsTextOptionBinding.inflate(from, parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        return SingleChoiceOptionViewHolder(this, inflate)
        val inflate2: WordsSingleChoiceOptionBinding = WordsSingleChoiceOptionBinding.inflate(from, parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate2, "inflate(...)")
        return SingleChoiceOptionViewHolder(this, inflate2)
    }
    fun onBindViewHolder(holder: ViewHolder, position: Int): Unit {
        val item: SingleChoiceOption = getItem(position)
        Intrinsics.checkNotNull(item)
        ((SingleChoiceOptionViewHolder) holder).bind(item)
    }
    fun SingleChoiceOptionViewHolder(r3: SingleChoiceOptionAdapter, r4: WordsSingleChoiceOptionBinding): public {
        /*
        r2 = this
        val r0: String = "binding"
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
        val r0: ConstraintLayout = r4.getRoot()
        val r1: String = "getRoot(...)"
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
        val r0: View = (android.view.View) r0
        r2.<init>(r0)
        val r3: TextView = r4.optionText
        val r0: String = "optionText"
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
        r2.optionText = r3
        val r3: View = r4.resultIcon
        val r4: String = "resultIcon"
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r4)
        r2.resultIcon = r3
        return
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.wordspractice.adapters.SingleChoiceOptionAdapter.SingleChoiceOptionViewHolder.<init>(com.lolaspeak.lolaspeak.modules.wordspractice.adapters.SingleChoiceOptionAdapter, com.lolaspeak.lolaspeak.databinding.WordsSingleChoiceOptionBinding):void")
    }
    fun SingleChoiceOptionViewHolder(r3: SingleChoiceOptionAdapter, r4: WordsPairsTextOptionBinding): public {
        /*
        r2 = this
        val r0: String = "binding"
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
        val r0: ConstraintLayout = r4.getRoot()
        val r1: String = "getRoot(...)"
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
        val r0: View = (android.view.View) r0
        r2.<init>(r0)
        val r3: TextView = r4.optionText
        val r0: String = "optionText"
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
        r2.optionText = r3
        val r3: View = r4.resultIcon
        val r4: String = "resultIcon"
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r4)
        r2.resultIcon = r3
        return
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.wordspractice.adapters.SingleChoiceOptionAdapter.SingleChoiceOptionViewHolder.<init>(com.lolaspeak.lolaspeak.modules.wordspractice.adapters.SingleChoiceOptionAdapter, com.lolaspeak.lolaspeak.databinding.WordsPairsTextOptionBinding):void")
    }
    fun bindOptionState(state: State): Unit {
        currentState = state
        val context: Context = itemView.getContext()
        if (context == null) {
        return
        val textView: TextView = optionText
        val textView2: TextView = null
        if (textView == null) {
        Intrinsics.throwUninitializedPropertyAccessException("optionText")
        textView = null
        textView.setTextColor(context.getColor(R.color.text_label01))
        val view: View = resultIcon
        if (view == null) {
        Intrinsics.throwUninitializedPropertyAccessException("resultIcon")
        view = null
        view.setAlpha(0.0f)
        switch (WhenMappings.$EnumSwitchMapping$0[state.ordinal()]) {
        case 1:
        itemView.setBackground(normalBackground)
        return
        case 2:
        case 3:
        itemView.setBackground(selectedBackground)
        return
        case 4:
        case 5:
        val textView3: TextView = optionText
        if (textView3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("optionText")
        } else {
        textView2 = textView3
        textView2.setTextColor(context.getColor(R.color.warnings_green))
        itemView.setBackground(correctBackground)
        return
        case 6:
        val textView4: TextView = optionText
        if (textView4 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("optionText")
        textView4 = null
        textView4.setTextColor(context.getColor(R.color.warnings_red))
        val view2: View = resultIcon
        if (view2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("resultIcon")
        view2 = null
        view2.setBackgroundResource(R.drawable.ic_cross_in_red_circle_20)
        val r7: View = resultIcon
        if (r7 == 0) {
        Intrinsics.throwUninitializedPropertyAccessException("resultIcon")
        } else {
        textView2 = r7
        textView2.setAlpha(1.0f)
        itemView.setBackground(incorrectBackground)
        return
        case 7:
        val textView5: TextView = optionText
        if (textView5 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("optionText")
        textView5 = null
        textView5.setTextColor(context.getColor(R.color.warnings_green))
        val view3: View = resultIcon
        if (view3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("resultIcon")
        view3 = null
        view3.setBackgroundResource(R.drawable.ic_tick_in_green_circle_20)
        val r72: View = resultIcon
        if (r72 == 0) {
        Intrinsics.throwUninitializedPropertyAccessException("resultIcon")
        } else {
        textView2 = r72
        textView2.setAlpha(1.0f)
        itemView.setBackground(correctBackground)
        return
        case 8:
        case 9:
        itemView.setBackground(normalBackground)
        return
        default:
        throw NoWhenBranchMatchedException()
    }
    private var d2: ,
    private var k: ,
    fun areContentsTheSame(oldItem: SingleChoiceOption, newItem: SingleChoiceOption): Boolean {
        return Intrinsics.areEqual(oldItem, newItem)
    }
    private var iArr: Array<Int>
    private var iArr: Array<Int>
    private var iArr: Array<Int>
    private var iArr: Array<Int>
}
