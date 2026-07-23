package com.lolaspeak.lolaspeak.modules.watchlist.adapters

import android.graphics.drawable.Drawable
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.view.GravityCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.WatchListRecyclerVideoItemRoundBinding
import com.lolaspeak.lolaspeak.databinding.WatchListRecyclerVideoItemSquareBinding
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItemCoverShape
import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItemType
import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItemVideo
import com.lolaspeak.lolaspeak.networking.DownloadImageTask

class WatchListVideoAdapter(
    private val onItemClicked: (WatchPackItemVideo) -> Unit
) : ListAdapter<WatchPackItemVideo, RecyclerView.ViewHolder>(WatchPackItemVideoDiffCallBack()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        return if (viewType == TYPE_ITEM_ROUND) {
            WatchListVideoRoundViewHolder(
                WatchListRecyclerVideoItemRoundBinding.inflate(
                    LayoutInflater.from(parent.context),
                    parent,
                    false
                )
            )
        } else {
            WatchListVideoSquareViewHolder(
                WatchListRecyclerVideoItemSquareBinding.inflate(
                    LayoutInflater.from(parent.context),
                    parent,
                    false
                )
            )
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val item = getItem(position)
        if (holder is WatchListVideoRoundViewHolder) {
            holder.bind(item)
            return
        }
        if (holder is WatchListVideoSquareViewHolder) {
            holder.bind(item)
        }
    }

    override fun getItemViewType(position: Int): Int {
        return if (currentList[position].coverShape == WatchPackItemCoverShape.ROUND) {
            TYPE_ITEM_ROUND
        } else {
            TYPE_ITEM_SQUARE
        }
    }

    private inner class WatchListVideoSquareViewHolder(
        private val binding: WatchListRecyclerVideoItemSquareBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        private val isViewedBackground: Drawable =
            BackgroundFactory.listItemNormal(itemView.context)
        private val newItemBackground: Drawable =
            BackgroundFactory.listItemGradientBorder(itemView.context)

        fun bind(item: WatchPackItemVideo) {
            val context = itemView.context ?: return
            val margin = UIHelper.dip2px(context, 24f)

            binding.itemContainer.setOnClickListener {
                onItemClicked(item)
            }

            when (bindingAdapterPosition % 3) {
                0 -> {
                    binding.root.gravity = GravityCompat.START
                    binding.root.setPaddingRelative(margin, 0, 0, 0)
                }
                1 -> {
                    binding.root.gravity = Gravity.CENTER
                    binding.root.setPaddingRelative(0, 0, 0, 0)
                }
                2 -> {
                    binding.root.gravity = GravityCompat.END
                    binding.root.setPaddingRelative(0, 0, margin, 0)
                }
            }

            DownloadImageTask(binding.itemImageView).execute(item.coverImage)
            if (item.isViewed) {
                binding.logoBorder.background = isViewedBackground
            } else {
                binding.logoBorder.background = newItemBackground
            }
            binding.itemCompletedTick.visibility =
                if (item.isCompleted) View.VISIBLE else View.GONE
            binding.itemLock.visibility =
                if (!item.isAvailable) View.VISIBLE else View.GONE
            binding.itemLock.setBackgroundResource(
                if (item.type == WatchPackItemType.GIFTS) {
                    R.drawable.list_item_gift_glassy
                } else {
                    R.drawable.list_item_lock_glassy
                }
            )
        }
    }

    private inner class WatchListVideoRoundViewHolder(
        private val binding: WatchListRecyclerVideoItemRoundBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        private val isViewedBackground: Drawable =
            BackgroundFactory.listItemNormal(itemView.context)
        private val newItemBackground: Drawable =
            BackgroundFactory.listItemGradientBorder(itemView.context)

        fun bind(item: WatchPackItemVideo) {
            binding.topLineView.visibility =
                if (bindingAdapterPosition == 0) View.VISIBLE else View.GONE
            DownloadImageTask(binding.itemImageView).execute(item.coverImage)
            itemView.setOnClickListener {
                onItemClicked(item)
            }
            binding.itemTitleView.text = item.name
            binding.itemDurationView.text = item.duration
            if (item.isViewed) {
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

    companion object {
        private const val TYPE_ITEM_SQUARE = 0
        private const val TYPE_ITEM_ROUND = 1
    }
}
