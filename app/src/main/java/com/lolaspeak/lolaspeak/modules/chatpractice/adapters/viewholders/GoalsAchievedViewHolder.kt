package com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders

import com.lolaspeak.lolaspeak.databinding.ChatGoalsAchievedItemBinding
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.chatpractice.adapters.ChatMessageAdapter
import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatMessageItem

class GoalsAchievedViewHolder(
    private val binding: ChatGoalsAchievedItemBinding,
    private val adapter: ChatMessageAdapter,
) : ChatMessageAdapter.ChatItemViewHolder(binding.root) {

    private var item: ChatMessageItem? = null

    init {
        if (itemView.context != null) {
            binding.itemDataContainer.background =
                BackgroundFactory.chatInfoItem(itemView.context)
        }
    }

    override fun bind(item: ChatMessageItem) {
        this.item = item
        binding.starsTextView.text =
            "⭐ ".repeat(maxOf(item.freeSpeakingCompletedTasksCount, 1)).trim()
        if (this.item?.autoplay == true) {
            binding.root.postDelayed({
                adapter.onMessagePlaybackCompleted(bindingAdapterPosition)
            }, 500L)
        }
    }
}
