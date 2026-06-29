package com.lolaspeak.lolaspeak.modules.grammar.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.RecyclerViewGridSpacingDecoration
import com.lolaspeak.lolaspeak.databinding.GrammarTopicItemBinding
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.grammar.adapters.GrammarTopicItemAdapter
import com.lolaspeak.lolaspeak.modules.grammar.model.GrammarTopic
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarExercise
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarExerciseState
import java.util.Iterator
import kotlin.Unit
import kotlin.collections.CollectionsKt
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
class GrammarTopicItemAdapter {
    private var k: ,
    private var onTopicSelected: Unit>
    fun GrammarTopicItemAdapter(onTopicSelected: Function1<Integer, Unit>, onExerciseSelected: Function2<GrammarTopic, GrammarExercise, Unit>): public {
        super(ItemDiffCallBack())
        onTopicSelected = onTopicSelected
        onExerciseSelected = onExerciseSelected
    }
    fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val inflate: GrammarTopicItemBinding = GrammarTopicItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        return GrammarTopicItemViewHolder(this, inflate)
    }
    fun onBindViewHolder(holder: ViewHolder, position: Int): Unit {
        val item: GrammarTopic = getItem(position)
        Intrinsics.checkNotNull(item)
        ((GrammarTopicItemViewHolder) holder).bind(item)
    }
    fun GrammarTopicItemViewHolder(grammarTopicItemAdapter: GrammarTopicItemAdapter, binding: GrammarTopicItemBinding): public {
        super(binding.getRoot())
        this$0 = grammarTopicItemAdapter
        binding = binding
        val context: Context = itemView.getContext()
        if (context != null) {
        val dip2px: Int = UIHelper.dip2px(context, 16.0f)
        binding.exercisesRecyclerView.setLayoutManager(GridLayoutManager(context, 2, 1, false))
        binding.exercisesRecyclerView.addItemDecoration(RecyclerViewGridSpacingDecoration(2, 0, dip2px))
        itemView.setBackground(BackgroundFactory.cardViewNormal$default(BackgroundFactory.INSTANCE, context, 0.0f, 0.0f, 6, null))
    }
    fun bind(item: GrammarTopic): Unit {
        val view: View = itemView
        val grammarTopicItemAdapter: GrammarTopicItemAdapter = this$0
        view.setOnClickListener(View.OnClickListener() {                 override // android.view.View.OnClickListener
        void onClick(View view2) {
        GrammarTopicItemAdapter.GrammarTopicItemViewHolder.bind$lambda$0(GrammarTopicItemAdapter.this, this, view2)
        })
        val it: Iterator<GrammarExercise> = item.getExercises().iterator()
        val i: Int = 0
        while (true) {
        if (!it.hasNext()) {
        i = -1
        break
        } else if (it.next().getState() == GrammarExerciseState.CURRENT) {
        break
        } else {
        i++
        val grammarTopicItemAdapter2: GrammarTopicItemAdapter = this$0
        val grammarExerciseItemAdapter: GrammarExerciseItemAdapter = GrammarExerciseItemAdapter(i, Function1() {                 override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit bind$lambda$2
        bind$lambda$2 = GrammarTopicItemAdapter.GrammarTopicItemViewHolder.bind$lambda$2(GrammarTopicItemAdapter.this, item, (GrammarExercise) obj)
        return bind$lambda$2
        })
        val grammarTopicItemBinding: GrammarTopicItemBinding = binding
        grammarTopicItemBinding.topicDescriptionCollapsed.setText(item.getName())
        grammarTopicItemBinding.topicDescriptionExpanded.setText(item.getName())
        if (item.getAvailable()) {
        grammarTopicItemBinding.lockIcon.setVisibility(8)
        grammarTopicItemBinding.topicDescriptionCollapsed.setAlpha(1.0f)
        grammarTopicItemBinding.topicProgress.setVisibility(0)
        grammarTopicItemBinding.topicTick.setVisibility(0)
        grammarTopicItemBinding.topicProgress.setDashCount(item.getTotal())
        grammarTopicItemBinding.topicProgress.setProgress(item.getCompleted())
        grammarTopicItemBinding.topicTick.setImageResource(item.getCompleted() >= item.getTotal() ? R.drawable.grammar_tick_yellow : R.drawable.grammar_tick_grey)
        } else {
        grammarTopicItemBinding.lockIcon.setVisibility(0)
        grammarTopicItemBinding.topicDescriptionCollapsed.setAlpha(0.3f)
        grammarTopicItemBinding.topicProgress.setVisibility(8)
        grammarTopicItemBinding.topicTick.setVisibility(8)
        grammarTopicItemBinding.exercisesRecyclerView.setAdapter(grammarExerciseItemAdapter)
        val exercisesRecyclerView: RecyclerView = grammarTopicItemBinding.exercisesRecyclerView
        Intrinsics.checkNotNullExpressionValue(exercisesRecyclerView, "exercisesRecyclerView")
        exercisesRecyclerView.setVisibility(item.isExpanded() ? 0 : 8)
        if (item.isExpanded()) {
        val topicDescriptionCollapsed: TextView = grammarTopicItemBinding.topicDescriptionCollapsed
        Intrinsics.checkNotNullExpressionValue(topicDescriptionCollapsed, "topicDescriptionCollapsed")
        topicDescriptionCollapsed.setVisibility(8)
        val topicDescriptionExpanded: TextView = grammarTopicItemBinding.topicDescriptionExpanded
        Intrinsics.checkNotNullExpressionValue(topicDescriptionExpanded, "topicDescriptionExpanded")
        topicDescriptionExpanded.setVisibility(0)
        grammarExerciseItemAdapter.submitList(item.getExercises())
        return
        val topicDescriptionCollapsed2: TextView = grammarTopicItemBinding.topicDescriptionCollapsed
        Intrinsics.checkNotNullExpressionValue(topicDescriptionCollapsed2, "topicDescriptionCollapsed")
        topicDescriptionCollapsed2.setVisibility(0)
        val topicDescriptionExpanded2: TextView = grammarTopicItemBinding.topicDescriptionExpanded
        Intrinsics.checkNotNullExpressionValue(topicDescriptionExpanded2, "topicDescriptionExpanded")
        topicDescriptionExpanded2.setVisibility(8)
        grammarExerciseItemAdapter.submitList(emptyList())
    }
    private var d2: ,
    private var k: ,
    fun areContentsTheSame(oldItem: GrammarTopic, newItem: GrammarTopic): Boolean {
        return Intrinsics.areEqual(oldItem, newItem)
    }
}
