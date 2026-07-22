package com.lolaspeak.lolaspeak.modules.freespeaking.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.databinding.FreeSpeakingCategoryItemBinding
import com.lolaspeak.lolaspeak.databinding.FreeSpeakingMyTopicsItemBinding
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingCategoryItem
import com.lolaspeak.lolaspeak.networking.DownloadImageTask

class FreeSpeakingCategoryItemAdapter(
    private val onItemClicked: (FreeSpeakingCategoryItem) -> Unit
) : ListAdapter<FreeSpeakingCategoryItem, RecyclerView.ViewHolder>(ItemDiffCallBack()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return if (viewType == ITEM_TYPE_MY_TOPICS) {
            FreeSpeakingMyTopicsItemViewHolder(
                FreeSpeakingMyTopicsItemBinding.inflate(inflater, parent, false)
            )
        } else {
            FreeSpeakingCategoryItemViewHolder(
                FreeSpeakingCategoryItemBinding.inflate(inflater, parent, false)
            )
        }
    }

    override fun getItemViewType(position: Int): Int {
        return if (!currentList[position].isMyTopicsItem) ITEM_TYPE_CATEGORY else ITEM_TYPE_MY_TOPICS
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val item = getItem(position)
        if (holder is FreeSpeakingMyTopicsItemViewHolder) {
            holder.bind(item)
        } else if (holder is FreeSpeakingCategoryItemViewHolder) {
            holder.bind(item)
        }
    }

    private inner class FreeSpeakingMyTopicsItemViewHolder(
        private val binding: FreeSpeakingMyTopicsItemBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        init {
            if (itemView.context != null) {
                itemView.background = BackgroundFactory.highlightedButton(itemView.context)
            }
        }

        fun bind(item: FreeSpeakingCategoryItem) {
            itemView.setOnClickListener { onItemClicked(item) }
            alignItemAccordingToPosition(itemView, bindingAdapterPosition)
        }
    }

    private inner class FreeSpeakingCategoryItemViewHolder(
        private val binding: FreeSpeakingCategoryItemBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        init {
            if (itemView.context != null) {
                itemView.background = BackgroundFactory.secondaryButton(itemView.context)
                binding.progressBackgroundView.background =
                    BackgroundFactory.normalTextInput(itemView.context, 6f, 1f)
            }
        }

        fun bind(item: FreeSpeakingCategoryItem) {
            itemView.setOnClickListener { onItemClicked(item) }
            DownloadImageTask(binding.categoryImage).execute(item.image, null)
            alignItemAccordingToPosition(itemView, bindingAdapterPosition)
            binding.categoryName.text = item.name
            binding.categoryProgress.setProgress(
                (item.completedTopics.toFloat() / item.totalTopics) * 100f,
                0L,
                null
            )
        }
    }

    private class ItemDiffCallBack : DiffUtil.ItemCallback<FreeSpeakingCategoryItem>() {
        override fun areItemsTheSame(
            oldItem: FreeSpeakingCategoryItem,
            newItem: FreeSpeakingCategoryItem
        ): Boolean = oldItem.id == newItem.id

        override fun areContentsTheSame(
            oldItem: FreeSpeakingCategoryItem,
            newItem: FreeSpeakingCategoryItem
        ): Boolean = oldItem == newItem
    }

    companion object {
        const val ITEM_TYPE_MY_TOPICS = 0
        const val ITEM_TYPE_CATEGORY = 1

        private fun alignItemAccordingToPosition(itemView: View, position: Int) {
            if (itemView.context == null) return
            val outerMargin = UIHelper.dip2px(itemView.context, 24f)
            val innerMargin = UIHelper.dip2px(itemView.context, 8f)
            val params = itemView.layoutParams as ViewGroup.MarginLayoutParams
            if (position % 2 == 0) {
                params.marginStart = outerMargin
                params.marginEnd = innerMargin
            } else {
                params.marginEnd = outerMargin
                params.marginStart = innerMargin
            }
            itemView.layoutParams = params
        }
    }
}
