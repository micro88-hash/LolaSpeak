package com.lolaspeak.lolaspeak.modules.grammarspeaking.adapters

import android.graphics.drawable.Drawable
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.databinding.GrammarSpeakingTaskItemBinding
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.grammarspeaking.model.GrammarSpeakingTaskItem

class GrammarSpeakingTaskItemAdapter(
    private val onFavoritesClicked: (GrammarSpeakingTaskItem) -> Unit
) : ListAdapter<GrammarSpeakingTaskItem, RecyclerView.ViewHolder>(ItemDiffCallBack()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val binding = GrammarSpeakingTaskItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return GrammarSpeakingTaskItemViewHolder(binding)
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val item = getItem(position)
        (holder as GrammarSpeakingTaskItemViewHolder).bind(item)
    }

    private inner class GrammarSpeakingTaskItemViewHolder(
        private val binding: GrammarSpeakingTaskItemBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        private val taskBackground: Drawable
        private val correctBackground: Drawable
        private val incorrectBackground: Drawable

        init {
            taskBackground = BackgroundFactory.grammarSpeakingChatTask(itemView.context)
            correctBackground = BackgroundFactory.grammarSpeakingChatCorrect(itemView.context)
            incorrectBackground = BackgroundFactory.grammarSpeakingChatIncorrect(itemView.context)
        }

        fun bind(item: GrammarSpeakingTaskItem) {
            binding.taskContainer.background = taskBackground
            binding.favoritesButton.setOnClickListener {
                onFavoritesClicked(item)
            }
            binding.taskTextView.text = item.textLocalized
            binding.taskPhraseTextView.text = item.textToShow
            binding.favoritesButton.visibility = View.VISIBLE
            binding.answerTextView.visibility = View.VISIBLE
            binding.answerTextView.text = item.recognizedText
            binding.answerTextView.background =
                if (item.correct) correctBackground else incorrectBackground
        }
    }

    private class ItemDiffCallBack : DiffUtil.ItemCallback<GrammarSpeakingTaskItem>() {
        override fun areItemsTheSame(
            oldItem: GrammarSpeakingTaskItem,
            newItem: GrammarSpeakingTaskItem
        ): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(
            oldItem: GrammarSpeakingTaskItem,
            newItem: GrammarSpeakingTaskItem
        ): Boolean {
            return oldItem == newItem
        }
    }
}
