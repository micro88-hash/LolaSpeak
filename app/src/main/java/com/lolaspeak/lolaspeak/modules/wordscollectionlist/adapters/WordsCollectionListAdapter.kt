package com.lolaspeak.lolaspeak.modules.wordscollectionlist.adapters

import android.graphics.drawable.Drawable
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.WordsCollectionListItemBinding
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.model.WordsCollectionListItem

class WordsCollectionListAdapter(
    private val onItemClicked: (WordsCollectionListItem) -> Unit
) : ListAdapter<WordsCollectionListItem, RecyclerView.ViewHolder>(ItemDiffCallBack()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val binding = WordsCollectionListItemBinding.inflate(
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
        private val binding: WordsCollectionListItemBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        private val normalBackground: Drawable =
            BackgroundFactory.secondaryButton(itemView.context)
        private val newItemBackground: Drawable =
            BackgroundFactory.highlightedButton(itemView.context)

        fun bind(item: WordsCollectionListItem) {
            itemView.setOnClickListener {
                onItemClicked(item)
            }

            if (itemView.context != null) {
                val margin = UIHelper.dip2px(itemView.context, 16f)
                if (bindingAdapterPosition % 2 == 0) {
                    val params = itemView.layoutParams as ViewGroup.MarginLayoutParams
                    params.marginStart = margin
                    params.marginEnd = 0
                    itemView.layoutParams = params
                } else {
                    val params = itemView.layoutParams as ViewGroup.MarginLayoutParams
                    params.marginEnd = margin
                    params.marginStart = 0
                    itemView.layoutParams = params
                }
            }

            when (item.type) {
                WordsCollectionListItem.Type.NEW_ITEM -> {
                    binding.backgroundView.background = newItemBackground
                    binding.iconView.setImageResource(R.drawable.ic_plus_gradient_24)
                    binding.emojiView.text = ""
                    binding.nameView.setText(R.string.words_collections_selector_add_new)
                }
                WordsCollectionListItem.Type.FAVORITES -> {
                    binding.backgroundView.background = normalBackground
                    binding.iconView.setImageResource(R.drawable.ic_favorites_gradient_24)
                    binding.emojiView.text = ""
                    binding.nameView.setText(R.string.screen_favorites_title)
                }
                WordsCollectionListItem.Type.USER_PACK -> {
                    binding.backgroundView.background = normalBackground
                    binding.iconView.setImageResource(R.color.transparent)
                    binding.emojiView.text = item.emoji
                    binding.nameView.text = item.title
                }
            }
        }
    }

    private class ItemDiffCallBack : DiffUtil.ItemCallback<WordsCollectionListItem>() {
        override fun areItemsTheSame(
            oldItem: WordsCollectionListItem,
            newItem: WordsCollectionListItem
        ): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(
            oldItem: WordsCollectionListItem,
            newItem: WordsCollectionListItem
        ): Boolean {
            return oldItem == newItem
        }
    }
}
