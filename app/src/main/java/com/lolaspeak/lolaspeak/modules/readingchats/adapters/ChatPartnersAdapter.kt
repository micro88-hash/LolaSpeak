package com.lolaspeak.lolaspeak.modules.readingchats.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.databinding.ChatPartnerItemBinding
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatPartnerItem
import com.lolaspeak.lolaspeak.networking.DownloadImageTask

class ChatPartnersAdapter(
    private val onItemClicked: (ChatPartnerItem) -> Unit = {}
) : ListAdapter<ChatPartnerItem, RecyclerView.ViewHolder>(ChatPartnerDiffCallBack()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val binding = ChatPartnerItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val item = getItem(position)
        (holder as ViewHolder).bind(item)
    }

    private inner class ViewHolder(
        private val binding: ChatPartnerItemBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        init {
            if (itemView.context != null) {
                binding.bottomLine.background =
                    BackgroundFactory.segmentedProgressCurrent(itemView.context, 3f, 1f)
            }
        }

        fun bind(item: ChatPartnerItem) {
            itemView.setOnClickListener {
                onItemClicked(item)
            }

            if (item.selected) {
                binding.partnerLogoGradient.visibility = View.VISIBLE
                binding.bottomLine.visibility = View.VISIBLE
            } else {
                binding.partnerLogoGradient.visibility = View.INVISIBLE
                binding.bottomLine.visibility = View.GONE
            }

            DownloadImageTask(binding.logoView).execute(item.cover, false, null)
            binding.partnerNameView.text = item.name
            binding.partnerDescriptionView.text = item.description
            binding.progressView.visibility = if (item.started) View.VISIBLE else View.GONE
            binding.progressView.setDashCount(item.chats.size)
            binding.progressView.setProgress(item.completedChatsCount)
        }
    }

    private class ChatPartnerDiffCallBack : DiffUtil.ItemCallback<ChatPartnerItem>() {
        override fun areItemsTheSame(oldItem: ChatPartnerItem, newItem: ChatPartnerItem): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: ChatPartnerItem, newItem: ChatPartnerItem): Boolean {
            return oldItem == newItem
        }
    }
}
