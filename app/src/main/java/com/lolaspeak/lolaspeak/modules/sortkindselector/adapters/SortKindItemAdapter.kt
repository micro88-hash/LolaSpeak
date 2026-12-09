package com.lolaspeak.lolaspeak.modules.sortkindselector.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.databinding.SortKindItemBinding
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKind
import com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKindItem

class SortKindItemAdapter(
    private val onSortKindSelected: (sortKind: SortKind) -> Unit
) : ListAdapter<SortKindItem, RecyclerView.ViewHolder>(SortKindItemDiffCallBack()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val binding = SortKindItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return SortKindItemViewHolder(binding)
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val item = getItem(position)
        (holder as SortKindItemViewHolder).bind(item)
    }

    private inner class SortKindItemViewHolder(
        private val binding: SortKindItemBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: SortKindItem) {
            itemView.setOnClickListener {
                itemView.performHapticFeedback()
                onSortKindSelected(item.kind)
            }
            binding.bottomLineView.visibility =
                if (bindingAdapterPosition == itemCount - 1) View.GONE else View.VISIBLE
            binding.sortIcon.setImageResource(item.kind.iconRes)
            binding.sortTitle.setText(item.kind.titleRes)
            binding.isSelectedTick.visibility =
                if (item.isSelected) View.VISIBLE else View.INVISIBLE
        }
    }

    private class SortKindItemDiffCallBack : DiffUtil.ItemCallback<SortKindItem>() {
        override fun areItemsTheSame(oldItem: SortKindItem, newItem: SortKindItem): Boolean {
            return oldItem.kind.value == newItem.kind.value
        }

        override fun areContentsTheSame(oldItem: SortKindItem, newItem: SortKindItem): Boolean {
            return oldItem == newItem
        }
    }
}
