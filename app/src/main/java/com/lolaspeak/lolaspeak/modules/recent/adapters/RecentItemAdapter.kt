package com.lolaspeak.lolaspeak.modules.recent.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.databinding.ResentActivityItemViewBinding
import com.lolaspeak.lolaspeak.databinding.ResentGroupItemViewBinding
import com.lolaspeak.lolaspeak.modules.recent.model.RecentActivityItem
import com.lolaspeak.lolaspeak.modules.recent.model.RecentPeriodKind
import com.lolaspeak.lolaspeak.networking.DownloadImageTask

class RecentItemAdapter(
    private val onItemClicked: (RecentActivityItem) -> Unit
) : ListAdapter<RecentActivityItem, RecyclerView.ViewHolder>(RecentActivityItemDiffCallBack()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        if (viewType == TYPE_ACTIVITY_ITEM) {
            val binding = ResentActivityItemViewBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
            return RecentActivityItemViewHolder(binding)
        }
        val binding = ResentGroupItemViewBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return RecentGroupItemViewHolder(binding)
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val item = getItem(position)
        if (holder is RecentActivityItemViewHolder) {
            holder.bind(item)
            return
        }
        if (holder is RecentGroupItemViewHolder) {
            holder.bind(item.dateGroup)
        }
    }

    override fun getItemViewType(position: Int): Int {
        return if (currentList[position].isDateItem) TYPE_GROUP_ITEM else TYPE_ACTIVITY_ITEM
    }

    private inner class RecentGroupItemViewHolder(
        private val binding: ResentGroupItemViewBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: RecentPeriodKind?) {
            if (item != null && item.labelResId != 0) {
                binding.nameTextView.setText(item.labelResId)
                return
            }
            binding.nameTextView.text = ""
        }
    }

    private inner class RecentActivityItemViewHolder(
        private val binding: ResentActivityItemViewBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: RecentActivityItem) {
            itemView.setOnClickListener {
                onItemClicked(item)
            }
            DownloadImageTask(binding.itemImageView).execute(item.imageUrl)
            binding.itemLock.visibility = if (!item.available) View.VISIBLE else View.GONE
            if (item.kind != null && item.kind.labelResId != 0) {
                binding.contentTypeView.setText(item.kind.labelResId)
            }
            if (item.name.length > 0) {
                binding.nameTextView.text = item.name
            } else if (item.nameResId != 0) {
                binding.nameTextView.setText(item.nameResId)
            } else {
                binding.nameTextView.text = ""
            }
            if (item.header.length > 0) {
                binding.headerTextView.text = item.header
            } else if (item.headerResId != 0) {
                binding.headerTextView.setText(item.headerResId)
            } else {
                binding.headerTextView.text = ""
            }
        }
    }

    private class RecentActivityItemDiffCallBack : DiffUtil.ItemCallback<RecentActivityItem>() {

        override fun areItemsTheSame(oldItem: RecentActivityItem, newItem: RecentActivityItem): Boolean {
            return oldItem.id == newItem.id && oldItem.name == newItem.name
        }

        override fun areContentsTheSame(oldItem: RecentActivityItem, newItem: RecentActivityItem): Boolean {
            return oldItem == newItem
        }
    }

    companion object {
        private const val TYPE_ACTIVITY_ITEM = 0
        private const val TYPE_GROUP_ITEM = 1
    }
}
