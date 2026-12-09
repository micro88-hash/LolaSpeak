package com.lolaspeak.lolaspeak.modules.studybuddyreward.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.databinding.StudyBuddyResultItemBinding
import com.lolaspeak.lolaspeak.modules.studybuddyreward.model.StudyBuddyResultItem

class StudyBuddyResultItemAdapter :
    ListAdapter<StudyBuddyResultItem, RecyclerView.ViewHolder>(ItemDiffCallBack()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val binding = StudyBuddyResultItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ItemViewHolder(binding)
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val item = getItem(position)
        (holder as ItemViewHolder).bind(item)
    }

    private class ItemViewHolder(
        private val binding: StudyBuddyResultItemBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: StudyBuddyResultItem) {
            binding.textView.text = item.text
        }
    }

    private class ItemDiffCallBack : DiffUtil.ItemCallback<StudyBuddyResultItem>() {
        override fun areItemsTheSame(oldItem: StudyBuddyResultItem, newItem: StudyBuddyResultItem): Boolean {
            return oldItem.text == newItem.text
        }

        override fun areContentsTheSame(oldItem: StudyBuddyResultItem, newItem: StudyBuddyResultItem): Boolean {
            return oldItem == newItem
        }
    }
}
