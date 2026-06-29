package com.lolaspeak.lolaspeak.modules.grammar.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.GrammarSearchLevelItemBinding
import com.lolaspeak.lolaspeak.databinding.GrammarSearchTopicItemBinding
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.grammar.adapters.GrammarSearchItemAdapter
import com.lolaspeak.lolaspeak.modules.grammar.model.GrammarSearchItem
import com.lolaspeak.lolaspeak.modules.grammar.model.GrammarTopic
import kotlin.Unit
import kotlin.jvm.functions.Function1
class GrammarSearchItemAdapter {
    private var k: ,
    private val TYPE_LEVEL: Int
    private var onItemSelected: Unit>
    fun GrammarSearchItemAdapter(onItemSelected: Function1<GrammarSearchItem, Unit>): public {
        super(ItemDiffCallBack())
        onItemSelected = onItemSelected
    }
    fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val from: LayoutInflater = LayoutInflater.from(parent.getContext())
        if (viewType == 0) {
        val inflate: GrammarSearchLevelItemBinding = GrammarSearchLevelItemBinding.inflate(from, parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        return GrammarSearchLevelItemViewHolder(this, inflate)
        val inflate2: GrammarSearchTopicItemBinding = GrammarSearchTopicItemBinding.inflate(from, parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate2, "inflate(...)")
        return GrammarSearchTopicItemViewHolder(this, inflate2)
    }
    fun onBindViewHolder(holder: ViewHolder, position: Int): Unit {
        val item: GrammarSearchItem = getItem(position)
        if (holder instanceof GrammarSearchLevelItemViewHolder) {
        Intrinsics.checkNotNull(item)
        ((GrammarSearchLevelItemViewHolder) holder).bind(item)
        } else if (holder instanceof GrammarSearchTopicItemViewHolder) {
        Intrinsics.checkNotNull(item)
        ((GrammarSearchTopicItemViewHolder) holder).bind(item)
    }
    fun getItemViewType(position: Int): Int {
        return getCurrentList().get(position).getTopic() == null ? 0 : 1
    }
    fun GrammarSearchLevelItemViewHolder(grammarSearchItemAdapter: GrammarSearchItemAdapter, binding: GrammarSearchLevelItemBinding): public {
        super(binding.getRoot())
        this$0 = grammarSearchItemAdapter
        binding = binding
    }
    fun bind(item: GrammarSearchItem): Unit {
        binding.levelTitle.setText(item.getLevelName())
    }
    fun GrammarSearchTopicItemViewHolder(grammarSearchItemAdapter: GrammarSearchItemAdapter, binding: GrammarSearchTopicItemBinding): public {
        super(binding.getRoot())
        this$0 = grammarSearchItemAdapter
        binding = binding
        val context: Context = itemView.getContext()
        if (context != null) {
        itemView.setBackground(BackgroundFactory.cardViewNormal$default(BackgroundFactory.INSTANCE, context, 0.0f, 0.0f, 6, null))
    }
    fun bind(item: GrammarSearchItem): Unit {
        val view: View = itemView
        val grammarSearchItemAdapter: GrammarSearchItemAdapter = this$0
        view.setOnClickListener(View.OnClickListener() {                 override // android.view.View.OnClickListener
        void onClick(View view2) {
        GrammarSearchItemAdapter.GrammarSearchTopicItemViewHolder.bind$lambda$0(GrammarSearchItemAdapter.this, item, view2)
        })
        val grammarSearchTopicItemBinding: GrammarSearchTopicItemBinding = binding
        val topic: GrammarTopic = item.getTopic()
        if (topic == null) {
        return
        grammarSearchTopicItemBinding.topicDescriptionCollapsed.setText(topic.getName())
        grammarSearchTopicItemBinding.topicDescriptionExpanded.setText(topic.getName())
        if (topic.getAvailable()) {
        grammarSearchTopicItemBinding.lockIcon.setVisibility(8)
        grammarSearchTopicItemBinding.topicDescriptionCollapsed.setAlpha(1.0f)
        grammarSearchTopicItemBinding.topicProgress.setVisibility(0)
        grammarSearchTopicItemBinding.topicTick.setVisibility(0)
        grammarSearchTopicItemBinding.topicProgress.setDashCount(topic.getTotal())
        grammarSearchTopicItemBinding.topicProgress.setProgress(topic.getCompleted())
        grammarSearchTopicItemBinding.topicTick.setImageResource(topic.getCompleted() >= topic.getTotal() ? R.drawable.grammar_tick_yellow : R.drawable.grammar_tick_grey)
        return
        grammarSearchTopicItemBinding.lockIcon.setVisibility(0)
        grammarSearchTopicItemBinding.topicDescriptionCollapsed.setAlpha(0.3f)
        grammarSearchTopicItemBinding.topicProgress.setVisibility(8)
        grammarSearchTopicItemBinding.topicTick.setVisibility(8)
    }
    private var d2: ,
    private var k: ,
    private var false: return
    private var topic: GrammarTopic
    private var valueOf: Integer
    private var topic2: GrammarTopic
    fun areContentsTheSame(oldItem: GrammarSearchItem, newItem: GrammarSearchItem): Boolean {
        return Intrinsics.areEqual(oldItem, newItem)
    }
}
