package com.lolaspeak.lolaspeak.modules.custompractice.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.SearchHistoryItemViewBinding
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.custompractice.model.AiContentType
import com.lolaspeak.lolaspeak.modules.custompractice.model.SearchHistoryItem
import com.lolaspeak.lolaspeak.networking.DownloadImageTask

class SearchHistoryItemAdapter(
    private val onItemClicked: (SearchHistoryItem) -> Unit
) : ListAdapter<SearchHistoryItem, RecyclerView.ViewHolder>(ItemDiffCallBack()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val binding = SearchHistoryItemViewBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return SearchHistoryItemViewHolder(binding)
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        (holder as SearchHistoryItemViewHolder).bind(getItem(position))
    }

    private inner class SearchHistoryItemViewHolder(
        private val binding: SearchHistoryItemViewBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        init {
            itemView.background = BackgroundFactory.secondaryButton(itemView.context)
        }

        fun bind(item: SearchHistoryItem) {
            val context = itemView.context ?: return
            val smallSize = UIHelper.dip2px(context, 80f)
            val largeSize = UIHelper.dip2px(context, 120f)
            itemView.setOnClickListener { onItemClicked(item) }
            if (item.type == AiContentType.AI_CHAT) {
                binding.generatedAiContentLogo.layoutParams =
                    binding.generatedAiContentLogo.layoutParams.apply {
                        height = largeSize
                        width = largeSize
                    }
                DownloadImageTask(binding.generatedAiContentLogo).execute(item.image)
            } else {
                binding.generatedAiContentLogo.layoutParams =
                    binding.generatedAiContentLogo.layoutParams.apply {
                        height = smallSize
                        width = smallSize
                    }
                binding.generatedAiContentLogo.setImageResource(item.type.coverImage)
            }
            binding.generatedAiContentTypeIcon.setImageResource(item.type.inactiveIcon)
            binding.generatedAiContentTypeText.setText(item.type.titleRes)
            binding.generatedAiContentTitle.text = item.title
            binding.generatedAiContentProgress.setDashCount(item.total)
            if (item.available) {
                binding.generatedAiContentLockIcon.visibility = View.GONE
                if (item.started) {
                    binding.generatedAiContentProgress.visibility = View.VISIBLE
                    binding.generatedAiContentGoalsStar.visibility = View.VISIBLE
                    binding.generatedAiContentProgress.setProgress(item.completed)
                    binding.generatedAiContentGoalsStar.setImageResource(
                        if (item.completed > 0) {
                            R.drawable.ic_star_24_yellow
                        } else {
                            R.drawable.ic_star_24_label03_70
                        }
                    )
                } else {
                    binding.generatedAiContentProgress.visibility = View.GONE
                    binding.generatedAiContentGoalsStar.visibility = View.GONE
                }
            } else {
                binding.generatedAiContentLockIcon.visibility = View.VISIBLE
                binding.generatedAiContentProgress.visibility = View.GONE
                binding.generatedAiContentGoalsStar.visibility = View.GONE
            }
        }
    }

    private class ItemDiffCallBack : DiffUtil.ItemCallback<SearchHistoryItem>() {
        override fun areItemsTheSame(oldItem: SearchHistoryItem, newItem: SearchHistoryItem): Boolean {
            return oldItem.position == newItem.position
        }

        override fun areContentsTheSame(oldItem: SearchHistoryItem, newItem: SearchHistoryItem): Boolean {
            return oldItem == newItem
        }
    }
}
