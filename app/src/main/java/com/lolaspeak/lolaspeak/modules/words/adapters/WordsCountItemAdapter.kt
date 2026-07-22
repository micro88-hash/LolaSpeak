package com.lolaspeak.lolaspeak.modules.words.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.WordsCountItemBinding
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.modules.words.model.WordsCountItem

class WordsCountItemAdapter(
    private val onWordsCountSelected: (WordsCountItem) -> Unit
) : ListAdapter<WordsCountItem, RecyclerView.ViewHolder>(WordsCountItemDiffCallBack()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val binding = WordsCountItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return WordsCountItemViewHolder(binding)
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        (holder as WordsCountItemViewHolder).bind(getItem(position))
    }

    private inner class WordsCountItemViewHolder(
        private val binding: WordsCountItemBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: WordsCountItem) {
            itemView.setOnClickListener { view ->
                view.performHapticFeedback()
                onWordsCountSelected(item)
            }
            binding.bottomLineView.visibility =
                if (bindingAdapterPosition == itemCount - 1) View.GONE else View.VISIBLE
            binding.wordsCountTextView.text = itemView.resources.getQuantityString(
                R.plurals.common_plural_words,
                item.count,
                item.count
            )
            val iconRes = if (item.available) {
                if (item.selected) R.drawable.list_icon_selected_24 else 0
            } else {
                R.drawable.ic_lock_glassy_24
            }
            binding.wordsCountStateIcon.setImageResource(iconRes)
        }
    }

    private class WordsCountItemDiffCallBack : DiffUtil.ItemCallback<WordsCountItem>() {
        override fun areItemsTheSame(oldItem: WordsCountItem, newItem: WordsCountItem): Boolean {
            return oldItem.count == newItem.count
        }

        override fun areContentsTheSame(oldItem: WordsCountItem, newItem: WordsCountItem): Boolean {
            return oldItem == newItem
        }
    }
}
