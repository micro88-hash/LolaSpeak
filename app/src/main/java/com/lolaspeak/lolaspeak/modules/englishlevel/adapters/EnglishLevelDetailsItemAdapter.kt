package com.lolaspeak.lolaspeak.modules.englishlevel.adapters

import com.lolaspeak.lolaspeak.services.jsonassets.setDbAnimation
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.databinding.EnglishLevelDetailsItemBinding
import com.lolaspeak.lolaspeak.modules.englishlevel.model.EnglishLevelDetailsItem

class EnglishLevelDetailsItemAdapter :
    ListAdapter<EnglishLevelDetailsItem, EnglishLevelDetailsItemAdapter.ViewHolder>(ItemDiffCallBack()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = EnglishLevelDetailsItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class ViewHolder(
        private val binding: EnglishLevelDetailsItemBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: EnglishLevelDetailsItem) {
            binding.itemTextView.setText(item.textResId)
            binding.itemAnimation.setDbAnimation(item.animation.source)
            val delay = (bindingAdapterPosition * 1500L) + 200L
            binding.root.postDelayed({
                binding.root.animate().alpha(1f).setDuration(500).withLayer().start()
                binding.itemAnimation.postDelayed({
                    binding.itemAnimation.playAnimation()
                }, 300L)
            }, delay)
        }
    }

    private class ItemDiffCallBack : DiffUtil.ItemCallback<EnglishLevelDetailsItem>() {
        override fun areItemsTheSame(
            oldItem: EnglishLevelDetailsItem,
            newItem: EnglishLevelDetailsItem
        ): Boolean {
            return oldItem.textResId == newItem.textResId
        }

        override fun areContentsTheSame(
            oldItem: EnglishLevelDetailsItem,
            newItem: EnglishLevelDetailsItem
        ): Boolean {
            return oldItem == newItem
        }
    }
}
