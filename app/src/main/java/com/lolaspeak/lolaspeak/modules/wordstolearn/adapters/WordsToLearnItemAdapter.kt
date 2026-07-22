package com.lolaspeak.lolaspeak.modules.wordstolearn.adapters

import android.graphics.Paint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.WordToLearnItemCardBinding
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.wordstolearn.model.WordsToLearnItem

class WordsToLearnItemAdapter(
    private val onPlayClicked: () -> Unit,
    private val onStopClicked: () -> Unit
) : ListAdapter<WordsToLearnItem, RecyclerView.ViewHolder>(WordsToLearnDiffCallBack()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): WordsToLearnItemViewHolder {
        val binding = WordToLearnItemCardBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return WordsToLearnItemViewHolder(binding)
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        (holder as WordsToLearnItemViewHolder).bind(getItem(position))
    }

    inner class WordsToLearnItemViewHolder(
        private val binding: WordToLearnItemCardBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        init {
            binding.root.background =
                BackgroundFactory.cardViewNormal(itemView.context)
        }

        fun bind(item: WordsToLearnItem) {
            binding.wordTextView.text = item.word
            binding.translationTextView.text = item.translation
            binding.translationImageView.setOnClickListener {
                binding.translationImageView.performHapticFeedback()
                binding.translationImageView.visibility = View.INVISIBLE
                binding.translationTextView.visibility = View.VISIBLE
            }
            binding.translationTextView.visibility = View.GONE
            binding.translationImageView.visibility = View.VISIBLE

            if (itemView.context != null) {
                val length = item.translation.length
                when {
                    length <= 3 -> {
                        binding.translationImageView.setImageResource(R.drawable.words_mask_3)
                    }
                    length <= 5 -> {
                        binding.translationImageView.setImageResource(R.drawable.words_mask_5)
                    }
                    length <= 7 -> {
                        binding.translationImageView.setImageResource(R.drawable.words_mask_7)
                    }
                    length <= 9 -> {
                        binding.translationImageView.setImageResource(R.drawable.words_mask_9)
                    }
                    length <= 12 -> {
                        binding.translationImageView.setImageResource(R.drawable.words_mask_12)
                    }
                    else -> {
                        val lineWidth = UIHelper.dip2px(itemView.context, 295f).toFloat()
                        val paint: Paint = binding.translationTextView.paint
                        val lineCount = countTextLines(item.translation, paint, lineWidth)
                        binding.translationImageView.setImageResource(
                            when (lineCount) {
                                1 -> R.drawable.words_mask_full_1
                                2 -> R.drawable.words_mask_full_2
                                3 -> R.drawable.words_mask_full_3
                                4 -> R.drawable.words_mask_full_4
                                else -> R.drawable.words_mask_full_5
                            }
                        )
                    }
                }
            }

            binding.wordButtonPlay.setOnClickListener { onPlayClicked() }
            binding.wordButtonStop.setOnClickListener { onStopClicked() }
        }

        private fun countTextLines(text: String, paint: Paint, lineWidth: Float): Int {
            if (text.isEmpty()) {
                return 0
            }
            var lines = 1
            var currentWidth = 0f
            for (word in text.split(" ")) {
                val wordWidth = paint.measureText(word)
                if (currentWidth + wordWidth > lineWidth) {
                    lines++
                    currentWidth = paint.measureText(" ") + wordWidth
                } else {
                    currentWidth += wordWidth + paint.measureText(" ")
                }
            }
            return lines
        }

        fun showPlayButton() {
            binding.wordButtonPlay.visibility = View.VISIBLE
            binding.wordButtonStop.visibility = View.GONE
        }

        fun showStopButton() {
            binding.wordButtonStop.visibility = View.VISIBLE
            binding.wordButtonPlay.visibility = View.GONE
        }

        fun getTranslationImageView(): ImageView {
            return binding.translationImageView
        }
    }

    private class WordsToLearnDiffCallBack : DiffUtil.ItemCallback<WordsToLearnItem>() {
        override fun areItemsTheSame(oldItem: WordsToLearnItem, newItem: WordsToLearnItem): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: WordsToLearnItem, newItem: WordsToLearnItem): Boolean {
            return oldItem == newItem
        }
    }
}
