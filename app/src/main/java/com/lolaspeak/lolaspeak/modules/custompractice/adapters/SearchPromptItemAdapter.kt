package com.lolaspeak.lolaspeak.modules.custompractice.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.SpeakSearchPromptImageItemBinding
import com.lolaspeak.lolaspeak.databinding.SpeakSearchPromptTextItemBinding
import com.lolaspeak.lolaspeak.extensions.splitInTwoLines
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.custompractice.model.AiContentType
import com.lolaspeak.lolaspeak.modules.custompractice.model.SearchPromptItem
import com.lolaspeak.lolaspeak.networking.DownloadImageTask

class SearchPromptItemAdapter(
    private val onItemClicked: (SearchPromptItem) -> Unit
) : ListAdapter<SearchPromptItem, RecyclerView.ViewHolder>(ItemDiffCallBack()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return if (viewType == TYPE_CHAT_ITEM) {
            SpeakSearchPromptImageItemViewHolder(
                SpeakSearchPromptImageItemBinding.inflate(inflater, parent, false)
            )
        } else {
            SpeakSearchPromptTextItemViewHolder(
                SpeakSearchPromptTextItemBinding.inflate(inflater, parent, false)
            )
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val item = getItem(position)
        when (holder) {
            is SpeakSearchPromptImageItemViewHolder -> holder.bind(item)
            is SpeakSearchPromptTextItemViewHolder -> holder.bind(item)
        }
    }

    override fun getItemViewType(position: Int): Int {
        return if (getItem(position).isContentItem) TYPE_CHAT_ITEM else TYPE_PROMPT_ITEM
    }

    private inner class SpeakSearchPromptImageItemViewHolder(
        private val binding: SpeakSearchPromptImageItemBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: SearchPromptItem) {
            itemView.setOnClickListener { onItemClicked(item) }
            val context = itemView.context ?: return
            val smallSize = UIHelper.dip2px(context, 64f)
            val largeSize = UIHelper.dip2px(context, 96f)
            val type = item.contentDisplayData?.type
            if (type != null) {
                if (type == AiContentType.AI_CHAT) {
                    binding.generatedChatLogo.layoutParams =
                        binding.generatedChatLogo.layoutParams.apply {
                            height = largeSize
                            width = largeSize
                        }
                    DownloadImageTask(binding.generatedChatLogo).execute(item.contentDisplayData?.image)
                } else {
                    binding.generatedChatLogo.layoutParams =
                        binding.generatedChatLogo.layoutParams.apply {
                            height = smallSize
                            width = smallSize
                        }
                    binding.generatedChatLogo.setImageResource(type.coverImage)
                }
            } else {
                binding.generatedChatLogo.setImageResource(R.color.transparent)
            }
        }
    }

    private inner class SpeakSearchPromptTextItemViewHolder(
        private val binding: SpeakSearchPromptTextItemBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: SearchPromptItem) {
            itemView.setOnClickListener { onItemClicked(item) }
            binding.promptTextView.text = item.promptText.splitInTwoLines
        }
    }

    private class ItemDiffCallBack : DiffUtil.ItemCallback<SearchPromptItem>() {
        override fun areItemsTheSame(oldItem: SearchPromptItem, newItem: SearchPromptItem): Boolean {
            return oldItem.promptText == newItem.promptText
        }

        override fun areContentsTheSame(oldItem: SearchPromptItem, newItem: SearchPromptItem): Boolean {
            return oldItem == newItem
        }
    }

    companion object {
        private const val TYPE_CHAT_ITEM = 0
        private const val TYPE_PROMPT_ITEM = 1
    }
}
