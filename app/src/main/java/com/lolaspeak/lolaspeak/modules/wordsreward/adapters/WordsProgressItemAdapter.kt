package com.lolaspeak.lolaspeak.modules.wordsreward.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.WordsRewardProgressItemBinding
import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsProgressPackItem

class WordsProgressItemAdapter :
    ListAdapter<WordsProgressPackItem, RecyclerView.ViewHolder>(WordsProgressItemDiffCallBack()) {

    var showTranslations: Boolean = true

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val binding = WordsRewardProgressItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return WordsProgressItemViewHolder(binding)
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val item = getItem(position)
        (holder as WordsProgressItemViewHolder).bind(item)
    }

    private inner class WordsProgressItemViewHolder(
        private val binding: WordsRewardProgressItemBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: WordsProgressPackItem) {
            binding.topLineView.visibility =
                if (bindingAdapterPosition == 0) View.INVISIBLE else View.VISIBLE
            binding.textView.text = item.word
            binding.translationView.text = item.translation
            binding.translationView.visibility =
                if (showTranslations) View.VISIBLE else View.GONE

            val progress = item.trainTotal - item.mistakeTotal
            if (item.completed) {
                binding.progressIcon.setImageResource(R.drawable.list_icon_selected_24)
                return
            }
            if (progress >= 8) {
                binding.progressIcon.setImageResource(R.drawable.ic_in_progress_8_glassy)
                return
            }
            if (progress == 7) {
                binding.progressIcon.setImageResource(R.drawable.ic_in_progress_7_glassy)
                return
            }
            if (progress == 6) {
                binding.progressIcon.setImageResource(R.drawable.ic_in_progress_6_glassy)
                return
            }
            if (progress == 5) {
                binding.progressIcon.setImageResource(R.drawable.ic_in_progress_5_glassy)
                return
            }
            if (progress == 4) {
                binding.progressIcon.setImageResource(R.drawable.ic_in_progress_4_glassy)
                return
            }
            if (progress == 3) {
                binding.progressIcon.setImageResource(R.drawable.ic_in_progress_3_glassy)
                return
            }
            if (progress == 2) {
                binding.progressIcon.setImageResource(R.drawable.ic_in_progress_2_glassy)
                return
            }
            if (progress == 1) {
                binding.progressIcon.setImageResource(R.drawable.ic_in_progress_1_glassy)
                return
            }
            binding.progressIcon.setImageResource(R.color.transparent)
        }
    }

    private class WordsProgressItemDiffCallBack : DiffUtil.ItemCallback<WordsProgressPackItem>() {
        override fun areItemsTheSame(
            oldItem: WordsProgressPackItem,
            newItem: WordsProgressPackItem
        ): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(
            oldItem: WordsProgressPackItem,
            newItem: WordsProgressPackItem
        ): Boolean {
            return oldItem == newItem
        }
    }
}
