package com.lolaspeak.lolaspeak.modules.words.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.WordsPackViewBinding
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.modules.words.model.WordsPack
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import kotlin.math.roundToInt

class WordsPackAdapter(
    private val onPackClicked: (WordsPack) -> Unit
) : ListAdapter<WordsPack, RecyclerView.ViewHolder>(ItemDiffCallBack()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val binding = WordsPackViewBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return WordsPackViewHolder(binding)
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        (holder as WordsPackViewHolder).bind(getItem(position))
    }

    private inner class WordsPackViewHolder(
        private val binding: WordsPackViewBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        init {
            val context = itemView.context
            if (context != null) {
                itemView.background = BackgroundFactory.secondaryButton(context)
                binding.progressBackgroundView.background =
                    BackgroundFactory.normalTextInput(context, 6f, 1f)
            }
        }

        fun bind(item: WordsPack) {
            val context = itemView.context ?: return
            itemView.setOnClickListener { view ->
                view.performHapticFeedback()
                onPackClicked(item)
            }

            when (item.wordsCollectionKind) {
                WordsCollectionKind.FAVORITES -> {
                    binding.iconView.setImageResource(R.drawable.ic_favorites_gradient_24)
                    binding.emojiView.text = ""
                }
                WordsCollectionKind.USER_PACKS -> {
                    binding.iconView.setImageResource(R.color.transparent)
                    binding.emojiView.text = item.emoji
                }
                else -> {
                    DownloadImageTask(binding.iconView).execute(item.cover, null)
                    binding.emojiView.text = ""
                }
            }

            if (item.wordsCollectionKind == WordsCollectionKind.FAVORITES) {
                binding.titleText.setText(R.string.screen_favorites_title)
            } else {
                binding.titleText.text = item.title
            }
            binding.englishLevelText.text = item.englishLevel

            if (item.isAvailable) {
                binding.lockIcon.visibility = View.GONE
                binding.englishLevelText.visibility = View.VISIBLE
            } else {
                binding.lockIcon.visibility = View.VISIBLE
                binding.englishLevelText.visibility = View.GONE
            }

            val completedLevel = if (item.wordsTotal > 0) {
                ((item.wordsCompleted.toFloat() / item.wordsTotal) * 10000).roundToInt()
            } else {
                0
            }
            val inProgressLevel = if (item.wordsTotal > 0) {
                ((item.wordsInProgress.toFloat() / item.wordsTotal) * 10000).roundToInt()
            } else {
                0
            }
            binding.inProgressImage.setImageLevel(inProgressLevel + completedLevel)
            binding.completedImage.setImageLevel(completedLevel)

            if (item.wordsCollectionKind == WordsCollectionKind.FAVORITES ||
                item.wordsCollectionKind == WordsCollectionKind.USER_PACKS
            ) {
                val margin = UIHelper.dip2px(context, 16f)
                (binding.progressBackgroundView.layoutParams as ViewGroup.MarginLayoutParams)
                    .marginStart = margin
                binding.slash.visibility = View.VISIBLE
                binding.wordsCountCurrent.visibility = View.VISIBLE
                binding.wordsCountCurrent.text = item.wordsCompleted.toString()
                binding.wordsCountTotal.visibility = View.VISIBLE
                binding.wordsCountTotal.text = item.wordsTotal.toString()
                return
            }

            val margin = UIHelper.dip2px(context, 52f)
            (binding.progressBackgroundView.layoutParams as ViewGroup.MarginLayoutParams)
                .marginStart = margin

            when {
                item.wordsCompleted >= item.wordsTotal -> {
                    binding.slash.visibility = View.GONE
                    binding.wordsCountTotal.visibility = View.GONE
                    binding.wordsCountCurrent.visibility = View.VISIBLE
                    binding.wordsCountCurrent.text = item.wordsTotal.toString()
                }
                item.isAvailable -> {
                    binding.slash.visibility = View.VISIBLE
                    binding.wordsCountCurrent.visibility = View.VISIBLE
                    binding.wordsCountCurrent.text = item.wordsCompleted.toString()
                    binding.wordsCountTotal.visibility = View.VISIBLE
                    binding.wordsCountTotal.text = item.wordsTotal.toString()
                }
                else -> {
                    binding.slash.visibility = View.GONE
                    binding.wordsCountCurrent.visibility = View.GONE
                    binding.wordsCountTotal.visibility = View.VISIBLE
                    binding.wordsCountTotal.text = item.wordsTotal.toString()
                }
            }
        }
    }

    private class ItemDiffCallBack : DiffUtil.ItemCallback<WordsPack>() {
        override fun areItemsTheSame(oldItem: WordsPack, newItem: WordsPack): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: WordsPack, newItem: WordsPack): Boolean {
            return oldItem == newItem
        }
    }
}
