package com.lolaspeak.lolaspeak.modules.grammar.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.databinding.GrammarLevelItemBinding
import com.lolaspeak.lolaspeak.modules.grammar.adapters.GrammarLevelItemAdapter
import com.lolaspeak.lolaspeak.modules.grammar.model.GrammarLevel
import kotlin.Unit
import kotlin.jvm.functions.Function1
import kotlin.math.MathKt
class GrammarLevelItemAdapter {
    private var k: ,
    fun GrammarLevelItemAdapter(onItemSelected: Function1<Integer, Unit>): public {
        super(ItemDiffCallBack())
        onItemSelected = onItemSelected
    }
    fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val inflate: GrammarLevelItemBinding = GrammarLevelItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        return GrammarLevelItemViewHolder(this, inflate)
    }
    fun onBindViewHolder(holder: ViewHolder, position: Int): Unit {
        val item: GrammarLevel = getItem(position)
        Intrinsics.checkNotNull(item)
        ((GrammarLevelItemViewHolder) holder).bind(item)
    }
    fun GrammarLevelItemViewHolder(grammarLevelItemAdapter: GrammarLevelItemAdapter, binding: GrammarLevelItemBinding): public {
        super(binding.getRoot())
        this$0 = grammarLevelItemAdapter
        binding = binding
    }
    fun bind(item: GrammarLevel): Unit {
        val view: View = itemView
        val grammarLevelItemAdapter: GrammarLevelItemAdapter = this$0
        view.setOnClickListener(View.OnClickListener() {                 override // android.view.View.OnClickListener
        void onClick(View view2) {
        GrammarLevelItemAdapter.GrammarLevelItemViewHolder.bind$lambda$0(GrammarLevelItemAdapter.this, this, view2)
        })
        val grammarLevelItemBinding: GrammarLevelItemBinding = binding
        grammarLevelItemBinding.grammarLevel.setText(item.getName())
        grammarLevelItemBinding.progressBar.setProgress(MathKt.roundToInt(item.getProgress() * 10000))
    }
    private var d2: ,
    private var k: ,
    fun areContentsTheSame(oldItem: GrammarLevel, newItem: GrammarLevel): Boolean {
        return Intrinsics.areEqual(oldItem, newItem)
    }
}
