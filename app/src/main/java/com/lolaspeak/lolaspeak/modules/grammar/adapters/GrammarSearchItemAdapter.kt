package com.lolaspeak.lolaspeak.modules.grammar.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.GrammarSearchLevelItemBinding
import com.lolaspeak.lolaspeak.databinding.GrammarSearchTopicItemBinding
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.grammar.model.GrammarSearchItem

class GrammarSearchItemAdapter(
    private val onItemSelected: (item: GrammarSearchItem) -> Unit
) : ListAdapter<GrammarSearchItem, RecyclerView.ViewHolder>(ItemDiffCallBack()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return if (viewType == TYPE_LEVEL) {
            GrammarSearchLevelItemViewHolder(
                GrammarSearchLevelItemBinding.inflate(inflater, parent, false)
            )
        } else {
            GrammarSearchTopicItemViewHolder(
                GrammarSearchTopicItemBinding.inflate(inflater, parent, false)
            )
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val item = getItem(position)
        when (holder) {
            is GrammarSearchLevelItemViewHolder -> holder.bind(item)
            is GrammarSearchTopicItemViewHolder -> holder.bind(item)
        }
    }

    override fun getItemViewType(position: Int): Int {
        return if (currentList[position].topic == null) TYPE_LEVEL else TYPE_ITEM
    }

    private inner class GrammarSearchLevelItemViewHolder(
        private val binding: GrammarSearchLevelItemBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: GrammarSearchItem) {
            binding.levelTitle.text = item.levelName
        }
    }

    private inner class GrammarSearchTopicItemViewHolder(
        private val binding: GrammarSearchTopicItemBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        init {
            val context = itemView.context
            if (context != null) {
                itemView.background = BackgroundFactory.cardViewNormal(context)
            }
        }

        fun bind(item: GrammarSearchItem) {
            itemView.setOnClickListener {
                onItemSelected(item)
            }
            val topic = item.topic ?: return

            binding.topicDescriptionCollapsed.text = topic.name
            binding.topicDescriptionExpanded.text = topic.name

            if (topic.available) {
                binding.lockIcon.visibility = View.GONE
                binding.topicDescriptionCollapsed.alpha = 1f
                binding.topicProgress.visibility = View.VISIBLE
                binding.topicTick.visibility = View.VISIBLE
                binding.topicProgress.setDashCount(topic.total)
                binding.topicProgress.setProgress(topic.completed)
                binding.topicTick.setImageResource(
                    if (topic.completed >= topic.total) {
                        R.drawable.grammar_tick_yellow
                    } else {
                        R.drawable.grammar_tick_grey
                    }
                )
            } else {
                binding.lockIcon.visibility = View.VISIBLE
                binding.topicDescriptionCollapsed.alpha = 0.3f
                binding.topicProgress.visibility = View.GONE
                binding.topicTick.visibility = View.GONE
            }
        }
    }

    private class ItemDiffCallBack : DiffUtil.ItemCallback<GrammarSearchItem>() {
        override fun areItemsTheSame(
            oldItem: GrammarSearchItem,
            newItem: GrammarSearchItem
        ): Boolean {
            return oldItem.levelId == newItem.levelId &&
                oldItem.topic?.id == newItem.topic?.id
        }

        override fun areContentsTheSame(
            oldItem: GrammarSearchItem,
            newItem: GrammarSearchItem
        ): Boolean {
            return oldItem == newItem
        }
    }

    companion object {
        private const val TYPE_LEVEL = 0
        private const val TYPE_ITEM = 1
    }
}
