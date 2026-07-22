package com.lolaspeak.lolaspeak.modules.wordslist.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.WordsListRecyclerItemBinding
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.modules.wordslist.model.WordListItem

class WordsListItemAdapter(
    private val onPlayClicked: (Int) -> Unit,
    private val onStopClicked: () -> Unit,
    private val onDeleteClicked: (Int) -> Unit,
    private val onItemClicked: (WordListItem) -> Unit
) : ListAdapter<WordListItem, RecyclerView.ViewHolder>(WordsItemDiffCallBack()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val binding = WordsListRecyclerItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return WordListItemViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: RecyclerView.ViewHolder,
        position: Int,
        payloads: MutableList<Any>
    ) {
        val payload = payloads.lastOrNull()
        if (payload is IsPlayingPayload) {
            (holder as WordListItemViewHolder).bindIsPlaying(payload.isPLaying)
        } else {
            onBindViewHolder(holder, position)
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val item = getItem(position)
        (holder as WordListItemViewHolder).bind(item)
    }

    private inner class WordListItemViewHolder(
        private val binding: WordsListRecyclerItemBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: WordListItem) {
            val context = itemView.context ?: return

            binding.itemContainer.setOnClickListener {
                onItemClicked(item)
            }
            binding.buttonDelete.setOnClickListener {
                onDeleteClicked(bindingAdapterPosition)
            }

            if (item.wordsCollectionKind == WordsCollectionKind.FAVORITES ||
                item.wordsCollectionKind == WordsCollectionKind.USER_PACKS
            ) {
                binding.buttonDelete.visibility = View.VISIBLE
            } else {
                binding.buttonDelete.visibility = View.GONE
            }

            binding.topLineView.visibility = if (item.showTopLine) View.VISIBLE else View.GONE
            binding.textView.text = item.text
            binding.progressIcon.visibility = View.VISIBLE
            binding.newIcon.visibility = View.GONE

            if (item.isAvailableForPractice) {
                binding.textView.setTextColor(context.getColor(R.color.text_label01))
                itemView.setBackgroundResource(R.color.transparent)
                binding.buttonPlay.setImageResource(R.drawable.ic_sound_glassy)
                binding.buttonPlay.setOnClickListener {
                    onPlayClicked(bindingAdapterPosition)
                }
                binding.buttonStop.setOnClickListener {
                    onStopClicked()
                }
                binding.translationView.text = if (item.translationsEnabled) {
                    item.translation
                } else {
                    item.description
                }

                val trainTotal = item.trainTotal - item.mistakeTotal
                if (item.completed) {
                    binding.progressIcon.setImageResource(R.drawable.list_icon_selected_32)
                } else if (item.trainTotal == 0) {
                    binding.progressIcon.visibility = View.INVISIBLE
                    binding.newIcon.visibility = View.VISIBLE
                } else if (trainTotal >= 8) {
                    binding.progressIcon.setImageResource(R.drawable.ic_in_progress_8_glassy)
                } else if (trainTotal == 7) {
                    binding.progressIcon.setImageResource(R.drawable.ic_in_progress_7_glassy)
                } else if (trainTotal == 6) {
                    binding.progressIcon.setImageResource(R.drawable.ic_in_progress_6_glassy)
                } else if (trainTotal == 5) {
                    binding.progressIcon.setImageResource(R.drawable.ic_in_progress_5_glassy)
                } else if (trainTotal == 4) {
                    binding.progressIcon.setImageResource(R.drawable.ic_in_progress_4_glassy)
                } else if (trainTotal == 3) {
                    binding.progressIcon.setImageResource(R.drawable.ic_in_progress_3_glassy)
                } else if (trainTotal == 2) {
                    binding.progressIcon.setImageResource(R.drawable.ic_in_progress_2_glassy)
                } else if (trainTotal == 1) {
                    binding.progressIcon.setImageResource(R.drawable.ic_in_progress_1_glassy)
                } else {
                    binding.progressIcon.setImageResource(R.color.transparent)
                }
            } else {
                binding.textView.setTextColor(context.getColor(R.color.text_label03))
                itemView.setBackgroundResource(R.drawable.words_list_disabled_bg)
                binding.buttonPlay.setImageResource(R.drawable.ic_sound_disabled_glassy)
                binding.buttonPlay.setOnClickListener { }
                binding.buttonStop.setOnClickListener { }
                binding.translationView.text = ". . ."
                binding.progressIcon.setImageResource(R.drawable.ic_question_glassy)
            }

            bindIsPlaying(item.isPlaying)
        }

        fun bindIsPlaying(isPlaying: Boolean) {
            if (isPlaying) {
                binding.buttonPlay.visibility = View.GONE
                binding.buttonStop.visibility = View.VISIBLE
            } else {
                binding.buttonPlay.visibility = View.VISIBLE
                binding.buttonStop.visibility = View.GONE
            }
        }
    }

    private class WordsItemDiffCallBack : DiffUtil.ItemCallback<WordListItem>() {
        override fun areItemsTheSame(oldItem: WordListItem, newItem: WordListItem): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: WordListItem, newItem: WordListItem): Boolean {
            return oldItem == newItem
        }

        override fun getChangePayload(oldItem: WordListItem, newItem: WordListItem): Any? {
            return if (oldItem.isPlaying != newItem.isPlaying) {
                IsPlayingPayload(newItem.isPlaying)
            } else {
                super.getChangePayload(oldItem, newItem)
            }
        }
    }

    private data class IsPlayingPayload(val isPLaying: Boolean)
}
