package com.lolaspeak.lolaspeak.modules.watch.adapters

import android.graphics.drawable.Drawable
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.WatchRecyclerVideoItemBinding
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItemCoverShape
import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItemType
import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItemVideo
import com.lolaspeak.lolaspeak.networking.DownloadImageTask

class WatchPackItemVideoAdapter(
    private val onSeeMoreClicked: (Int, String) -> Unit,
    private val onItemClicked: (WatchPackItemVideo) -> Unit
) : ListAdapter<WatchPackItemVideo, RecyclerView.ViewHolder>(WatchPackItemVideoDiffCallBack()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val binding = WatchRecyclerVideoItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return WatchPackItemVideoViewHolder(binding)
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val item = getItem(position)
        (holder as WatchPackItemVideoViewHolder).bind(item)
    }

    private inner class WatchPackItemVideoViewHolder(
        private val binding: WatchRecyclerVideoItemBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        private val isViewedBackground: Drawable =
            BackgroundFactory.listItemNormal(itemView.context)
        private val newItemBackground: Drawable =
            BackgroundFactory.listItemGradientBorder(itemView.context)

        fun bind(item: WatchPackItemVideo) {
            val name: String
            if (item.isSeeMoreItem) {
                binding.itemImageView.setImageResource(R.color.transparent)
                binding.itemImageView.visibility = View.GONE
                binding.arrowView.visibility = View.VISIBLE
                itemView.setOnClickListener {
                    onSeeMoreClicked(item.packId, item.name)
                }
                name = itemView.resources.getString(R.string.screen_watch_lists_see_more_button)
            } else {
                DownloadImageTask(binding.itemImageView).execute(item.coverImage)
                binding.itemImageView.visibility = View.VISIBLE
                binding.arrowView.visibility = View.GONE
                itemView.setOnClickListener {
                    onItemClicked(item)
                }
                name = item.name
            }
            binding.itemTitleView.text = name
            binding.itemTitleView.visibility =
                if (item.coverShape == WatchPackItemCoverShape.ROUND) View.VISIBLE else View.GONE
            if (item.isViewed || item.isSeeMoreItem) {
                binding.logoBorder.background = isViewedBackground
            } else {
                binding.logoBorder.background = newItemBackground
            }
            binding.itemCompletedTick.visibility =
                if (item.isCompleted) View.VISIBLE else View.GONE
            binding.itemLock.visibility =
                if (item.isAvailable) View.GONE else View.VISIBLE
            binding.itemLock.setBackgroundResource(
                if (item.type == WatchPackItemType.GIFTS) {
                    R.drawable.list_item_gift_glassy
                } else {
                    R.drawable.list_item_lock_glassy
                }
            )
        }
    }

    private class WatchPackItemVideoDiffCallBack : DiffUtil.ItemCallback<WatchPackItemVideo>() {
        override fun areItemsTheSame(
            oldItem: WatchPackItemVideo,
            newItem: WatchPackItemVideo
        ): Boolean {
            return oldItem.tipId == newItem.tipId
        }

        override fun areContentsTheSame(
            oldItem: WatchPackItemVideo,
            newItem: WatchPackItemVideo
        ): Boolean {
            return oldItem == newItem
        }
    }
}
