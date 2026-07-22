package com.lolaspeak.lolaspeak.modules.grammar.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.databinding.GrammarLevelItemBinding
import com.lolaspeak.lolaspeak.modules.grammar.model.GrammarLevel
import kotlin.math.roundToInt

class GrammarLevelItemAdapter(
    private val onItemSelected: (position: Int) -> Unit
) : ListAdapter<GrammarLevel, RecyclerView.ViewHolder>(ItemDiffCallBack()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val binding = GrammarLevelItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return GrammarLevelItemViewHolder(binding)
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val item = getItem(position)
        (holder as GrammarLevelItemViewHolder).bind(item)
    }

    private inner class GrammarLevelItemViewHolder(
        private val binding: GrammarLevelItemBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: GrammarLevel) {
            itemView.setOnClickListener {
                onItemSelected(bindingAdapterPosition)
            }
            binding.grammarLevel.text = item.name
            binding.progressBar.progress = (item.progress * 10000).roundToInt()
        }
    }

    private class ItemDiffCallBack : DiffUtil.ItemCallback<GrammarLevel>() {
        override fun areItemsTheSame(oldItem: GrammarLevel, newItem: GrammarLevel): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: GrammarLevel, newItem: GrammarLevel): Boolean {
            return oldItem == newItem
        }
    }
}
