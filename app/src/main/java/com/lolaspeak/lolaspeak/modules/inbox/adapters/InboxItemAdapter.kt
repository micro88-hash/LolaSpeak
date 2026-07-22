package com.lolaspeak.lolaspeak.modules.inbox.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.databinding.InboxItemViewBinding
import com.lolaspeak.lolaspeak.modules.inbox.model.InboxItem
import com.lolaspeak.lolaspeak.networking.DownloadImageTask

class InboxItemAdapter(
    private val onItemClicked: (InboxItem) -> Unit
) : ListAdapter<InboxItem, RecyclerView.ViewHolder>(InboxItemDiffCallBack()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val binding = InboxItemViewBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return InboxActivityItemViewHolder(binding)
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val item = getItem(position)
        (holder as InboxActivityItemViewHolder).bind(item)
    }

    private inner class InboxActivityItemViewHolder(
        private val binding: InboxItemViewBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: InboxItem) {
            itemView.setOnClickListener {
                onItemClicked(item)
            }
            DownloadImageTask(binding.itemImageView).execute(item.imageUrl)
            binding.topLine.visibility =
                if (bindingAdapterPosition == 0) View.VISIBLE else View.GONE
            binding.redDotIcon.visibility =
                if (item.isViewed) View.GONE else View.VISIBLE
            if (item.title.isNotEmpty()) {
                binding.titleView.text = item.title
                binding.titleView.visibility = View.VISIBLE
            } else {
                binding.titleView.visibility = View.GONE
            }
            if (item.description.isNotEmpty()) {
                binding.descriptionView.text = item.description
                binding.descriptionView.visibility = View.VISIBLE
            } else {
                binding.descriptionView.visibility = View.GONE
            }
        }
    }

    private class InboxItemDiffCallBack : DiffUtil.ItemCallback<InboxItem>() {
        override fun areItemsTheSame(oldItem: InboxItem, newItem: InboxItem): Boolean {
            return oldItem.tipId == newItem.tipId
        }

        override fun areContentsTheSame(oldItem: InboxItem, newItem: InboxItem): Boolean {
            return oldItem == newItem
        }
    }
}
