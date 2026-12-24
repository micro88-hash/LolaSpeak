package com.lolaspeak.lolaspeak.modules.favoritesadd.adapters

import com.lolaspeak.lolaspeak.services.jsonassets.setDbAnimation
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.FavoritesAddItemCardBinding
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.SentenceToWordsItem

class FavoritesAddWordsAdapter(
    private val items: List<SentenceToWordsItem>,
    private val showTranslation: Boolean,
    private val onPlayClicked: () -> Unit,
    private val onStopClicked: () -> Unit
) : RecyclerView.Adapter<FavoritesAddWordsAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = FavoritesAddItemCardBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size

    inner class ViewHolder(
        private val binding: FavoritesAddItemCardBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        init {
            binding.bookmarkAnimation.setDbAnimation("AnimationBookmark.json")
        }

        fun bind(item: SentenceToWordsItem) {
            if (item.lemmaBase.isNotEmpty()) {
                binding.wordTextView.text = item.lemmaBase
                binding.clarificationTextView.visibility = View.VISIBLE
                val lemmaSuffix = if (item.lemmaType.isNotEmpty()) {
                    " - ${item.lemmaType}"
                } else {
                    ""
                }
                binding.clarificationTextView.text = "(${item.word}$lemmaSuffix)"
            } else {
                binding.wordTextView.text = item.word
                binding.clarificationTextView.visibility = View.GONE
            }
            binding.buttonPlay.setOnClickListener { onPlayClicked() }
            binding.buttonStop.setOnClickListener { onStopClicked() }
            if (showTranslation) {
                binding.translationTextView.text = item.translation
            } else {
                binding.translationTextView.text = item.description
            }
            showPlayButton()
            setViewState(item.isAdded)
        }

        fun showPlayButton() {
            binding.buttonPlay.visibility = View.VISIBLE
            binding.buttonStop.visibility = View.GONE
        }

        fun showStopButton() {
            binding.buttonStop.visibility = View.VISIBLE
            binding.buttonPlay.visibility = View.GONE
        }

        fun setViewState(isAdded: Boolean) {
            if (isAdded) {
                itemView.setBackgroundResource(R.drawable.bg_card_yellow_border)
                binding.bookmarkAnimation.visibility = View.VISIBLE
                binding.bookmarkAnimation.playAnimation()
            } else {
                itemView.setBackgroundResource(R.drawable.bg_pronunciation_card)
                binding.bookmarkAnimation.visibility = View.GONE
                binding.bookmarkAnimation.cancelAnimation()
            }
        }
    }
}
