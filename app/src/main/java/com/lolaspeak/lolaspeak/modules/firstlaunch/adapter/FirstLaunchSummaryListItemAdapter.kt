package com.lolaspeak.lolaspeak.modules.firstlaunch.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.databinding.FirstLaunchSummaryListItemMatchParentBinding
import com.lolaspeak.lolaspeak.databinding.FirstLaunchSummaryListItemWrapContentBinding
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchSummaryListItem
import com.lolaspeak.lolaspeak.networking.DownloadImageTask

class FirstLaunchSummaryListItemAdapter(
    private val itemsMatchParentWidth: Boolean,
) : ListAdapter<FirstLaunchSummaryListItem, RecyclerView.ViewHolder>(ItemDiffCallBack()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return if (viewType == ITEM_TYPE_MATCH_PARENT) {
            SummaryItemMatchParentViewHolder(
                FirstLaunchSummaryListItemMatchParentBinding.inflate(inflater, parent, false),
            )
        } else {
            SummaryItemWrapContentViewHolder(
                FirstLaunchSummaryListItemWrapContentBinding.inflate(inflater, parent, false),
            )
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val item = getItem(position)
        when (holder) {
            is SummaryItemMatchParentViewHolder -> holder.bind(item)
            is SummaryItemWrapContentViewHolder -> holder.bind(item)
        }
    }

    override fun getItemViewType(position: Int): Int {
        return if (itemsMatchParentWidth) ITEM_TYPE_MATCH_PARENT else ITEM_TYPE_WRAP_CONTENT
    }

    private inner class SummaryItemMatchParentViewHolder(
        private val binding: FirstLaunchSummaryListItemMatchParentBinding,
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: FirstLaunchSummaryListItem) {
            DownloadImageTask(binding.itemIcon).execute(item.icon)
            binding.itemTitle.text = item.title
            binding.bottomLine.visibility =
                if (bindingAdapterPosition != itemCount - 1) View.VISIBLE else View.GONE
        }
    }

    private class SummaryItemWrapContentViewHolder(
        private val binding: FirstLaunchSummaryListItemWrapContentBinding,
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: FirstLaunchSummaryListItem) {
            DownloadImageTask(binding.itemIcon).execute(item.icon)
            binding.itemTitle.text = item.title
        }
    }

    private class ItemDiffCallBack : DiffUtil.ItemCallback<FirstLaunchSummaryListItem>() {
        override fun areItemsTheSame(
            oldItem: FirstLaunchSummaryListItem,
            newItem: FirstLaunchSummaryListItem,
        ): Boolean {
            return oldItem.title == newItem.title && oldItem.icon == newItem.icon
        }

        override fun areContentsTheSame(
            oldItem: FirstLaunchSummaryListItem,
            newItem: FirstLaunchSummaryListItem,
        ): Boolean {
            return oldItem == newItem
        }
    }

    private companion object {
        private const val ITEM_TYPE_MATCH_PARENT = 0
        private const val ITEM_TYPE_WRAP_CONTENT = 1
    }
}
