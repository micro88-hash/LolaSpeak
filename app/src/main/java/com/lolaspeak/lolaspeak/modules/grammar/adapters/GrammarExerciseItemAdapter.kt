package com.lolaspeak.lolaspeak.modules.grammar.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.appcompat.content.res.AppCompatResources
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.GrammarExerciseItemBinding
import com.lolaspeak.lolaspeak.extensions.ContextExtKt
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.grammar.adapters.GrammarExerciseItemAdapter
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarExercise
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarExerciseState
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarExerciseType
import kotlin.NoWhenBranchMatchedException
import kotlin.Unit
import kotlin.jvm.functions.Function1
import kotlin.math.MathKt
class GrammarExerciseItemAdapter {
    private var k: ,
    private var onItemSelected: Unit>
    fun GrammarExerciseItemAdapter(i: Int, onItemSelected: Function1<GrammarExercise, Unit>): public {
        super(ItemDiffCallBack())
        currentItemIndex = i
        onItemSelected = onItemSelected
    }
    fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val inflate: GrammarExerciseItemBinding = GrammarExerciseItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        return GrammarExerciseItemViewHolder(this, inflate)
    }
    fun onBindViewHolder(holder: ViewHolder, position: Int): Unit {
        val item: GrammarExercise = getItem(position)
        Intrinsics.checkNotNull(item)
        ((GrammarExerciseItemViewHolder) holder).bind(item)
    }
    fun GrammarExerciseItemViewHolder(grammarExerciseItemAdapter: GrammarExerciseItemAdapter, binding: GrammarExerciseItemBinding): public {
        super(binding.getRoot())
        this$0 = grammarExerciseItemAdapter
        binding = binding
    }
    fun bind(item: GrammarExercise): Unit {
        val context: Context = itemView.getContext()
        if (context == null) {
        return
        val grammarExerciseItemBinding: GrammarExerciseItemBinding = binding
        val grammarExerciseItemAdapter: GrammarExerciseItemAdapter = this$0
        grammarExerciseItemBinding.contentContainer.setOnClickListener(View.OnClickListener() {                 override // android.view.View.OnClickListener
        void onClick(View view) {
        GrammarExerciseItemAdapter.GrammarExerciseItemViewHolder.bind$lambda$0$0(GrammarExerciseItemAdapter.this, item, view)
        })
        val f: Float = 0.0f
        if (getBindingAdapterPosition() % 2 == 0 && getBindingAdapterPosition() != grammarExerciseItemAdapter.getItemCount() - 1) {
        if (getBindingAdapterPosition() != 0) {
        if (getBindingAdapterPosition() + 1 == grammarExerciseItemAdapter.currentItemIndex) {
        f = 144.0f
        f = 96.0f
        } else {
        if (item.getState() == GrammarExerciseState.CURRENT) {
        f = 48.0f
        f = 96.0f
        val contentContainer: ConstraintLayout = grammarExerciseItemBinding.contentContainer
        Intrinsics.checkNotNullExpressionValue(contentContainer, "contentContainer")
        val constraintLayout: ConstraintLayout = contentContainer
        val layoutParams: LayoutParams = constraintLayout.getLayoutParams()
        if (layoutParams == null) {
        throw NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams")
        val marginLayoutParams: MarginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams
        marginLayoutParams.bottomMargin = UIHelper.dip2px(context, f)
        constraintLayout.setLayoutParams(marginLayoutParams)
        val firstCurrentLink: View = grammarExerciseItemBinding.firstCurrentLink
        Intrinsics.checkNotNullExpressionValue(firstCurrentLink, "firstCurrentLink")
        firstCurrentLink.setVisibility(8)
        val oddBottomLink: View = grammarExerciseItemBinding.oddBottomLink
        Intrinsics.checkNotNullExpressionValue(oddBottomLink, "oddBottomLink")
        oddBottomLink.setVisibility(8)
        val evenBottomLink: View = grammarExerciseItemBinding.evenBottomLink
        Intrinsics.checkNotNullExpressionValue(evenBottomLink, "evenBottomLink")
        evenBottomLink.setVisibility(8)
        if (grammarExerciseItemAdapter.getItemCount() > 1) {
        if (getBindingAdapterPosition() == 0 && item.getState() == GrammarExerciseState.CURRENT) {
        val width: Float = (ContextExtKt.getFullScreenSize(context).getWidth() - UIHelper.dip2px(context, 96.0f)) / 2.0f
        val firstCurrentLink2: View = grammarExerciseItemBinding.firstCurrentLink
        Intrinsics.checkNotNullExpressionValue(firstCurrentLink2, "firstCurrentLink")
        firstCurrentLink2.setVisibility(0)
        val firstCurrentLink3: View = grammarExerciseItemBinding.firstCurrentLink
        Intrinsics.checkNotNullExpressionValue(firstCurrentLink3, "firstCurrentLink")
        val layoutParams2: LayoutParams = firstCurrentLink3.getLayoutParams()
        if (layoutParams2 == null) {
        throw NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams")
        val marginLayoutParams2: MarginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2
        marginLayoutParams2.topMargin = -MathKt.roundToInt(width)
        firstCurrentLink3.setLayoutParams(marginLayoutParams2)
        } else if (getBindingAdapterPosition() % 2 == 0) {
        val evenBottomLink2: View = grammarExerciseItemBinding.evenBottomLink
        Intrinsics.checkNotNullExpressionValue(evenBottomLink2, "evenBottomLink")
        evenBottomLink2.setVisibility(0)
        } else {
        val oddBottomLink2: View = grammarExerciseItemBinding.oddBottomLink
        Intrinsics.checkNotNullExpressionValue(oddBottomLink2, "oddBottomLink")
        oddBottomLink2.setVisibility(0)
        val i: Int = WhenMappings.$EnumSwitchMapping$0[item.getType().ordinal()]
        if (i == 1) {
        grammarExerciseItemBinding.itemTitleText.setText(R.string.grammar_kind_theory)
        grammarExerciseItemBinding.imageCover.setImageResource(R.drawable.grammar_task_theory_cover)
        grammarExerciseItemBinding.itemGlowView.setImageResource(R.drawable.grammar_glow_theory)
        grammarExerciseItemBinding.borderView.setBorderDrawable(AppCompatResources.getDrawable(context, R.drawable.gradient_border_grammar_task_theory))
        } else if (i == 2) {
        grammarExerciseItemBinding.itemTitleText.setText(R.string.grammar_kind_exercises)
        grammarExerciseItemBinding.imageCover.setImageResource(R.drawable.grammar_task_exercises_cover)
        grammarExerciseItemBinding.itemGlowView.setImageResource(R.drawable.grammar_glow_exercises)
        grammarExerciseItemBinding.borderView.setBorderDrawable(AppCompatResources.getDrawable(context, R.drawable.gradient_border_grammar_task_exercises))
        } else {
        if (i != 3) {
        throw NoWhenBranchMatchedException()
        grammarExerciseItemBinding.itemTitleText.setText(R.string.grammar_kind_speaking)
        grammarExerciseItemBinding.imageCover.setImageResource(R.drawable.grammar_task_speaking_cover)
        grammarExerciseItemBinding.itemGlowView.setImageResource(R.drawable.grammar_glow_speaking)
        grammarExerciseItemBinding.borderView.setBorderDrawable(AppCompatResources.getDrawable(context, R.drawable.gradient_border_grammar_task_speaking))
        val completedIcon: View = grammarExerciseItemBinding.completedIcon
        Intrinsics.checkNotNullExpressionValue(completedIcon, "completedIcon")
        completedIcon.setVisibility(item.getState() == GrammarExerciseState.COMPLETED ? 0 : 8)
        if (item.getState() == GrammarExerciseState.CURRENT) {
        grammarExerciseItemBinding.startText.setBackground(BackgroundFactory.INSTANCE.primaryButton(context, 12.0f, 1.0f))
        val startText: TextView = grammarExerciseItemBinding.startText
        Intrinsics.checkNotNullExpressionValue(startText, "startText")
        startText.setVisibility(0)
        return
        val startText2: TextView = grammarExerciseItemBinding.startText
        Intrinsics.checkNotNullExpressionValue(startText2, "startText")
        startText2.setVisibility(8)
    }
    private var d2: ,
    private var k: ,
    fun areContentsTheSame(oldItem: GrammarExercise, newItem: GrammarExercise): Boolean {
        return Intrinsics.areEqual(oldItem, newItem)
    }
    private var iArr: Array<Int>
    private var iArr: Array<Int>
}
